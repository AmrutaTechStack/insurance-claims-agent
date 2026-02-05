package com.synapx.controller;

import com.synapx.model.ClaimData;
import com.synapx.model.ClaimResponse;
import com.synapx.service.FieldExtractionService;
import com.synapx.service.RoutingService;
import com.synapx.service.TextExtractorService;
import com.synapx.service.ValidationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Tag(name = "Claims API", description = "Process insurance FNOL documents")
@RestController
@RequestMapping("/claim")
public class ClaimController {

    @Autowired
    private TextExtractorService textService;
    @Autowired
    private FieldExtractionService fieldService;
    @Autowired
    private RoutingService routingService;
    @Autowired
    private ValidationService validationService;

    @Operation(summary = "Process claim file and return routing decision")
    @PostMapping("/process")
    public ClaimResponse process(@RequestParam String path) throws Exception {

        // Step 1 → extract text
        String text = textService.extractText(new File(path));

        // Step 2 → parse fields
        ClaimData data = fieldService.extract(text);

        // Step 3 → validate
        List<String> missing = validationService.validate(data);

        // Step 4 → routing
        StringBuilder reason = new StringBuilder();
        String route = routingService.route(data, missing, reason);

        // Step 5 → response map
        Map<String, Object> extracted = new HashMap<>();
        extracted.put("policyNumber", data.getPolicyNumber());
        extracted.put("policyholderName", data.getPolicyholderName());
        extracted.put("claimType", data.getClaimType());
        extracted.put("estimatedDamage", data.getEstimatedDamage());

        return new ClaimResponse(
                extracted,
                missing,
                route,
                reason.toString()
        );
    }
}
