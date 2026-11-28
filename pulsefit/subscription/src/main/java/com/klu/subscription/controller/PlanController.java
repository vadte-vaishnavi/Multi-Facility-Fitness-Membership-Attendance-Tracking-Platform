package com.klu.subscription.controller;

import com.klu.subscription.model.Plan;
import com.klu.subscription.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

	  private final PlanService service;

	    public PlanController(PlanService service) {
	        this.service = service;
	    }

	    @PostMapping
	    @ResponseStatus(HttpStatus.CREATED)
	    public Plan create(@Valid @RequestBody Plan plan) {
	        return service.create(plan);
	    }

	    @GetMapping
	    public List<Plan> getAll() {
	        return service.getAll();
	    }

	    @GetMapping("/{id}")
	    public Plan getById(@PathVariable Long id) {
	        return service.getById(id);
	    }

	    @PutMapping("/{id}")
	    public Plan update(@PathVariable Long id, @Valid @RequestBody Plan plan) {
	        return service.update(id, plan);
	    }

	    @DeleteMapping("/{id}")
	    @ResponseStatus(HttpStatus.NO_CONTENT)
	    public void delete(@PathVariable Long id) {
	        service.delete(id);
	    }
}
