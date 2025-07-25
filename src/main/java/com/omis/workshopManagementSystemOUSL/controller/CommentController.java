package com.omis.workshopManagementSystemOUSL.controller;

import com.omis.workshopManagementSystemOUSL.payload.request.CommentDTO;
import com.omis.workshopManagementSystemOUSL.payload.response.job_responce.JobStatusDTO;
import com.omis.workshopManagementSystemOUSL.service.job.impl.JobStatusService;
import com.omis.workshopManagementSystemOUSL.wrappers.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/jobs")
public class CommentController {

    @Autowired
    private JobStatusService jobStatusService;

    @GetMapping("/comments/{jobId}")
    public ResponseEntity<ApiResponse<List<JobStatusDTO>>> getCommentsByJobId(@PathVariable Long jobId) {
        try {
            List<JobStatusDTO> commentDTOs = jobStatusService.getCommentsByJobId(jobId);
            ApiResponse<List<JobStatusDTO>> response = new ApiResponse<>(
                    HttpStatus.OK.value(),
                    commentDTOs.isEmpty() ? "No comments found for job" : "Comments fetched successfully",
                    commentDTOs
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            ApiResponse<List<JobStatusDTO>> response = new ApiResponse<>(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error fetching comments: " + e.getMessage(),
                    null
            );
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/comments")
    public ResponseEntity<ApiResponse<JobStatusDTO>> addComment(@RequestBody CommentDTO commentDTO) {
        try {
            JobStatusDTO dto = jobStatusService.addComment(commentDTO);
            ApiResponse<JobStatusDTO> response = new ApiResponse<>(
                    HttpStatus.OK.value(),
                    "Comment added successfully",
                    dto
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            ApiResponse<JobStatusDTO> response = new ApiResponse<>(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Error adding comment: " + e.getMessage(),
                    null
            );
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}