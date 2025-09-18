package com.example.CRUDDEMO.REPO;

import com.example.CRUDDEMO.MODEL.COURSEREGISTRY;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface COURSEREGISTRYREPO extends JpaRepository<COURSEREGISTRY,Integer>
{

}