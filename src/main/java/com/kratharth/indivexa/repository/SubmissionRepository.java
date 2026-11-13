package com.kratharth.indivexa.repository;

import com.kratharth.indivexa.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

   List<Submission> findByUserIdOrderByIdDesc(Long userId);

    long countByUserId(Long userId);

    long countByUserIdAndStatus(Long userId, String status);

    @Query("""
        SELECT COUNT(DISTINCT s.problem.id)
        FROM Submission s
        WHERE s.user.id = :userId
        AND s.status = 'ACCEPTED'
    """)
    long countDistinctSolvedProblems(@Param("userId") Long userId);

    @Query("""
        SELECT COUNT(DISTINCT s.problem.id)
        FROM Submission s
        WHERE s.user.id = :userId
        AND s.status = 'ACCEPTED'
        AND s.problem.difficulty = :difficulty
    """)
    long countSolvedByDifficulty(
            @Param("userId") Long userId,
            @Param("difficulty") String difficulty
    );
}