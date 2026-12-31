
package com.codereview.aicodereview.repository;

import com.codereview.aicodereview.entity.CodeReview;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface CodeReviewRepository extends JpaRepository<CodeReview, Long> {

    List<CodeReview> findAllByOrderByCreatedAtDesc();
}
