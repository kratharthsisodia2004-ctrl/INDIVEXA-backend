package com.kratharth.indivexa.repository;

import com.kratharth.indivexa.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long> {

    List<Problem> findByCategoryIgnoreCase(String category);

    List<Problem> findByTagsContainingIgnoreCase(String tag);
}