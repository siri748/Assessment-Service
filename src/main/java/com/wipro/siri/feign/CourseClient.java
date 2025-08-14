package com.wipro.siri.feign;

import com.wipro.siri.dto.CourseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CourseService")
public interface CourseClient {
    @GetMapping("/api/v1/course/{id}")
    CourseDto getCourseById(@PathVariable Long id);
}

