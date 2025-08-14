package com.wipro.siri.feign;

import com.wipro.siri.dto.StudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "StudentService")
public interface StudentClient {
    @GetMapping("/api/v1/student/{id}")
    StudentDto getStudentById(@PathVariable Long id);
}
