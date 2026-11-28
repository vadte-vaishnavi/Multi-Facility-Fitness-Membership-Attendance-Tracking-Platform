package com.klu.subscription.repo;

import com.klu.subscription.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Long> {

	boolean existsByName(String name);
}
