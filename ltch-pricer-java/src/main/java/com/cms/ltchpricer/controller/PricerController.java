package com.cms.ltchpricer.controller;

import com.cms.ltchpricer.dto.PricingRequest;
import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.service.PricerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for LTCH PPS pricing calculations.
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "Pricer", description = "LTCH PPS pricing calculation endpoints")
public class PricerController {

    private final PricerService pricerService;

    public PricerController(PricerService pricerService) {
        this.pricerService = pricerService;
    }

    @PostMapping("/price")
    @Operation(
            summary = "Calculate LTCH PPS payment",
            description = "Accepts a bill record and calculates the LTCH PPS payment amount. "
                    + "Returns all PPS output fields including return code, payment amounts, "
                    + "wage index used, DRG data, and outlier calculations. "
                    + "Return codes 00-49 indicate how the bill was paid; 50-99 indicate why it was not paid."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pricing calculation completed successfully",
                    content = @Content(schema = @Schema(implementation = PricingResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error during pricing calculation",
                    content = @Content
            )
    })
    public ResponseEntity<PricingResponse> calculatePrice(@RequestBody PricingRequest request) {
        PricingResponse response = pricerService.calculatePrice(request);
        return ResponseEntity.ok(response);
    }
}
