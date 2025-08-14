package com.wipro.siri.service;

import com.wipro.siri.dto.AssessmentResponseDTO;
import com.wipro.siri.dto.CourseDto;
import com.wipro.siri.dto.StudentDto;
import com.wipro.siri.entities.Assessment;
import com.wipro.siri.feign.CourseClient;
import com.wipro.siri.feign.StudentClient;
import com.wipro.siri.repo.AssessmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssessmentServiceImp implements AssessmentService {

    @Autowired
    private AssessmentRepo assessmentRepo;

    @Autowired
    private StudentClient studentClient;

    @Autowired
    private CourseClient courseClient;

    @Override
    public Assessment addAssessment(Assessment assessment) {
        // Optional: validate student and course exist
        studentClient.getStudentById(assessment.getStudentId());
        courseClient.getCourseById(assessment.getCourseId());

        return assessmentRepo.save(assessment);
    }

    @Override
    public List<Assessment> getAllAssessments() {
        return assessmentRepo.findAll();
    }

    @Override
    public AssessmentResponseDTO getAssessmentDetails(Long id) {
        Assessment assessment = assessmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Assessment not found"));

        StudentDto student = studentClient.getStudentById(assessment.getStudentId());
        CourseDto course = courseClient.getCourseById(assessment.getCourseId());

        return new AssessmentResponseDTO(
                assessment.getId(),
                assessment.getTitle(),
                assessment.getDescription(),
                student,
                course
        );
    }

    @Override
    public void deleteAssessment(Long id) {
        assessmentRepo.deleteById(id);
    }
}
