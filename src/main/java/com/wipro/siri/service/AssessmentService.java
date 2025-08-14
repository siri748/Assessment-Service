package com.wipro.siri.service;

import com.wipro.siri.dto.AssessmentResponseDTO;
import com.wipro.siri.entities.Assessment;
import java.util.List;

public interface AssessmentService {
    Assessment addAssessment(Assessment assessment);
    List<Assessment> getAllAssessments();
    AssessmentResponseDTO getAssessmentDetails(Long id);
    void deleteAssessment(Long id);
}
