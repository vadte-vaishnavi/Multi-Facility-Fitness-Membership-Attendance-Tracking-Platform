package com.klu.subscription.service;

import com.klu.subscription.model.Plan;
import com.klu.subscription.repo.PlanRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlanService {

	private final PlanRepository repo;

    public PlanService(PlanRepository repo) {
        this.repo = repo;
    }

    public Plan create(Plan plan) {
        if (repo.existsByName(plan.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Plan name already exists");
        }
        plan.setId(null);
        return repo.save(plan);
    }

    public List<Plan> getAll() {
        return repo.findAll();
    }

    public Plan getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plan not found: " + id));
    }

    public Plan update(Long id, Plan updated) {
        Plan existing = getById(id);
        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        existing.setDurationDays(updated.getDurationDays());
        existing.setMultiCenter(updated.isMultiCenter());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(getById(id));
    }
}