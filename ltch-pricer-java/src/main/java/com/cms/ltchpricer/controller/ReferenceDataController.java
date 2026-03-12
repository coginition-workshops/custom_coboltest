package com.cms.ltchpricer.controller;

import com.cms.ltchpricer.dto.DrgLookupResponse;
import com.cms.ltchpricer.dto.WageIndexLookupResponse;
import com.cms.ltchpricer.model.LtchDrg;
import com.cms.ltchpricer.repository.IppsDrgRepository;
import com.cms.ltchpricer.repository.LtchDrgRepository;
import com.cms.ltchpricer.service.WageIndexService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * REST controller for reference data lookups (DRG tables, wage indexes).
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "Reference Data", description = "DRG and wage index reference data lookup endpoints")
public class ReferenceDataController {

    private final IppsDrgRepository ippsDrgRepo;
    private final LtchDrgRepository ltchDrgRepo;
    private final WageIndexService wageIndexService;

    public ReferenceDataController(IppsDrgRepository ippsDrgRepo,
                                    LtchDrgRepository ltchDrgRepo,
                                    WageIndexService wageIndexService) {
        this.ippsDrgRepo = ippsDrgRepo;
        this.ltchDrgRepo = ltchDrgRepo;
        this.wageIndexService = wageIndexService;
    }

    @GetMapping("/drg/{fiscalYear}")
    @Operation(
            summary = "Look up DRG data by fiscal year",
            description = "Returns all IPPS and LTCH DRG data for the specified fiscal year. "
                    + "The fiscal year follows the CMS convention (October 1 - September 30), "
                    + "e.g., fiscal year 2014 runs from 10/01/2013 to 09/30/2014."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "DRG data retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = DrgLookupResponse.class)))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No DRG data found for the specified fiscal year",
                    content = @Content
            )
    })
    public ResponseEntity<List<DrgLookupResponse>> getDrgByFiscalYear(
            @Parameter(description = "CMS fiscal year (e.g., 2014)", example = "2014")
            @PathVariable Integer fiscalYear) {

        List<LtchDrg> ltchDrgs = ltchDrgRepo.findByFiscalYear(fiscalYear);

        if (ltchDrgs.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<DrgLookupResponse> responses = new ArrayList<>();
        for (LtchDrg ltchDrg : ltchDrgs) {
            DrgLookupResponse dto = new DrgLookupResponse();
            dto.setFiscalYear(fiscalYear);
            dto.setDrgCode(ltchDrg.getDrgCode());
            dto.setLtchRelativeWeight(ltchDrg.getRelativeWeight());
            dto.setLtchAverageLos(ltchDrg.getAverageLos());
            dto.setLtchIppsThreshold(ltchDrg.getIppsThreshold());

            // Optionally populate IPPS DRG data if available
            ippsDrgRepo.findByFiscalYearAndDrgCode(fiscalYear, ltchDrg.getDrgCode())
                    .ifPresent(ippsDrg -> {
                        dto.setIppsDrgWeight(ippsDrg.getWeight());
                        dto.setIppsGeometricMeanLos(ippsDrg.getGeometricMeanLos());
                        dto.setIppsArithmeticMeanLos(ippsDrg.getArithmeticMeanLos());
                        dto.setIppsDescription(ippsDrg.getDescription());
                        dto.setPostAcuteCare(ippsDrg.getPostAcuteCare());
                        dto.setSpecialPac(ippsDrg.getSpecialPac());
                        dto.setLowTrim(ippsDrg.getLowTrim());
                    });

            responses.add(dto);
        }

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/wage-index/{cbsa}")
    @Operation(
            summary = "Look up wage index by CBSA code",
            description = "Returns LTCH and IPPS wage index history for the specified CBSA code, "
                    + "along with any applicable blended wage index and rural floor factor."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Wage index data retrieved successfully",
                    content = @Content(schema = @Schema(implementation = WageIndexLookupResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No wage index data found for the specified CBSA",
                    content = @Content
            )
    })
    public ResponseEntity<WageIndexLookupResponse> getWageIndexByCbsa(
            @Parameter(description = "CBSA (Core Based Statistical Area) code", example = "33100")
            @PathVariable String cbsa) {

        WageIndexLookupResponse response = wageIndexService.lookupWageIndex(cbsa);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        boolean hasLtch = response.getLtchWageIndexes() != null && !response.getLtchWageIndexes().isEmpty();
        boolean hasIpps = response.getIppsWageIndexes() != null && !response.getIppsWageIndexes().isEmpty();
        if (!hasLtch && !hasIpps) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }
}
