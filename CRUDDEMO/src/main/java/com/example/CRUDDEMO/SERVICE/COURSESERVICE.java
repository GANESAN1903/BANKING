package com.example.CRUDDEMO.SERVICE;

import com.example.CRUDDEMO.MODEL.COURSE;
import com.example.CRUDDEMO.REPO.COURSEREPO;
import com.example.CRUDDEMO.REPO.COURSEREGISTRYREPO;
import com.example.CRUDDEMO.MODEL.COURSEREGISTRY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class COURSESERVICE {

    @Autowired
    COURSEREPO courseRepo;

    @Autowired
    COURSEREGISTRYREPO courseRegistryRepo;

    public List<COURSE> availableCourses() {
        return courseRepo.findAll();
    }

    public List<COURSEREGISTRY> enrolledStudents() {
        return courseRegistryRepo.findAll();
    }

    public void enrollCourse(String name, String emailId, String courseName)
    {
        COURSEREGISTRY courseRegistry = new COURSEREGISTRY(name,emailId,courseName);
        courseRegistryRepo.save(courseRegistry);
    }



}