package com.example.CRUDDEMO.REPO;

import com.example.CRUDDEMO.MODEL.COURSE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface COURSEREPO extends JpaRepository<COURSE,String>
{

        }