package com.vijay.studentresult.controller;

import com.vijay.studentresult.dto.ResultDTO;
import com.vijay.studentresult.entity.Result;
import com.vijay.studentresult.response.ApiResponse;
import com.vijay.studentresult.service.ResultService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ResultController {

    @Autowired
    private ResultService resultService;

    // POST /api/students/{studentId}/results — Add result for a student
    @PostMapping("/students/{studentId}/results")
    public ResponseEntity<ApiResponse<Result>> addResult(
            @PathVariable Long studentId,
            @Valid @RequestBody ResultDTO resultDTO) {
        Result saved = resultService.addResult(studentId, resultDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Result added successfully", saved));
    }

    // GET /api/students/{studentId}/results — Get all results of a student
    @GetMapping("/students/{studentId}/results")
    public ResponseEntity<ApiResponse<List<Result>>> getResultsByStudent(@PathVariable Long studentId) {
        List<Result> results = resultService.getResultsByStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success("Results fetched successfully", results));
    }

    // GET /api/results/{resultId} — Get a specific result by ID
    @GetMapping("/results/{resultId}")
    public ResponseEntity<ApiResponse<Result>> getResultById(@PathVariable Long resultId) {
        Result result = resultService.getResultById(resultId);
        return ResponseEntity.ok(ApiResponse.success("Result fetched successfully", result));
    }

    // PUT /api/results/{resultId} — Update a result
    @PutMapping("/results/{resultId}")
    public ResponseEntity<ApiResponse<Result>> updateResult(
            @PathVariable Long resultId,
            @Valid @RequestBody ResultDTO resultDTO) {
        Result updated = resultService.updateResult(resultId, resultDTO);
        return ResponseEntity.ok(ApiResponse.success("Result updated successfully", updated));
    }

    // DELETE /api/results/{resultId} — Delete a result
    @DeleteMapping("/results/{resultId}")
    public ResponseEntity<ApiResponse<Object>> deleteResult(@PathVariable Long resultId) {
        resultService.deleteResult(resultId);
        return ResponseEntity.ok(ApiResponse.success("Result deleted successfully", null));
    }
}
