package com.example.CRUDDEMO.CONTROLLER;
import com.example.CRUDDEMO.MODEL.COURSE;
import com.example.CRUDDEMO.MODEL.COURSEREGISTRY;
import com.example.CRUDDEMO.SERVICE.COURSESERVICE;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class COURSECONTROLLER {

    @Autowired
    COURSESERVICE courseService;

    @GetMapping("courses")
    public List<COURSE> availableCourses()
    {
        return courseService.availableCourses();
    }

    @GetMapping("courses/enrolled")
    public List<COURSEREGISTRY> enrolledStudents()
    {
        return courseService.enrolledStudents();
    }

    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam("courseName") String courseName)
    {
        courseService.enrollCourse(name,emailId,courseName);
        return "Congratulations! "+ name +" Enrollment Successful for "+ courseName;
    }


    }

