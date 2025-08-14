package com.wipro.siri.controller;

import com.wipro.siri.dto.AssessmentResponseDTO;
import com.wipro.siri.entities.Assessment;
import com.wipro.siri.service.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/assessments")
public class AssessmentController {

    @Autowired
    private AssessmentService assessmentService;

    @PostMapping("/add")
    public Assessment addAssessment(@RequestBody Assessment assessment) {
        return assessmentService.addAssessment(assessment);
    }

    @GetMapping("/getAll")
    public List<Assessment> getAllAssessments() {
        return assessmentService.getAllAssessments();
    }

    @GetMapping("/{id}")
    public AssessmentResponseDTO getAssessmentDetails(@PathVariable Long id) {
        return assessmentService.getAssessmentDetails(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAssessment(@PathVariable Long id) {
        assessmentService.deleteAssessment(id);
    }
}
