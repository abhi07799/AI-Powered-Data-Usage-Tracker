package com.abhishek.isp.controller;

import com.abhishek.isp.config.CommonApiResponse;
import com.abhishek.isp.dto.request.DataPlanRequestDTO;
import com.abhishek.isp.dto.response.DataPlanResponseDTO;
import com.abhishek.isp.service.DataPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/dataPlans")
@RequiredArgsConstructor
@Tag(name = "Data Plan Controller", description = "Internet Service Provider and Data Plans Management")
public class DataPlanController
{
    private final DataPlanService dataPlanService;

    @Operation(summary = "Add a new data plan")
    @CommonApiResponse
    @ApiResponse(responseCode = "201", description = "Data Plan Added Successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = DataPlanResponseDTO.class)))
    @PostMapping("/addDataPlan")
    public ResponseEntity<DataPlanResponseDTO> addDataPlan(DataPlanRequestDTO dataPlanRequestDTO)
    {
        return new ResponseEntity<>(dataPlanService.addDataPlan(dataPlanRequestDTO), HttpStatus.CREATED);
    }

    @Operation(summary = "Get data plan by ID")
    @CommonApiResponse
    @ApiResponse(responseCode = "200", description = "Data Plan Fetched Successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = DataPlanResponseDTO.class)))
    @GetMapping("/{dataPlanId}")
    public ResponseEntity<DataPlanResponseDTO> getDataPlan(@PathVariable Long dataPlanId)
    {
        return new ResponseEntity<>(dataPlanService.getDataPlan(dataPlanId), HttpStatus.OK);
    }

    @Operation(summary = "Get all data plans")
    @CommonApiResponse
    @ApiResponse(responseCode = "200", description = "Data Plan Fetched Successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class)))
    @GetMapping("/getAllDataPlans")
    public ResponseEntity<List<DataPlanResponseDTO>> getAllDataPlans()
    {
        return new ResponseEntity<>(dataPlanService.getAllDataPlans(), HttpStatus.OK);
    }

    @Operation(summary = "Delete a data plan")
    @CommonApiResponse
    @ApiResponse(responseCode = "200", description = "Data Plan Fetched Successfully",
            content = @Content(mediaType = "application/json"))
    @DeleteMapping("/deleteDataPlan/{dataPlanId}")
    public ResponseEntity<DataPlanResponseDTO> deleteDataPlan(@PathVariable Long dataPlanId)
    {
        return new ResponseEntity<>(dataPlanService.deleteDataPlan(dataPlanId), HttpStatus.OK);
    }
}
