package com.klu.subscription.controller;

import com.klu.subscription.model.Subscription;
import com.klu.subscription.model.Plan;
import com.klu.subscription.model.SubscriptionStatus;
import com.klu.subscription.service.SubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

	 private final SubscriptionService service;

	    public SubscriptionController(SubscriptionService service) {
	        this.service = service;
	    }

	    @PostMapping
	    @ResponseStatus(HttpStatus.CREATED)
	    public Subscription subscribe(@RequestParam Long memberId, @RequestParam Long planId) {
	        return service.subscribe(memberId, planId);
	    }

	    @PutMapping("/{id}/renew")
	    public Subscription renew(@PathVariable Long id) {
	        return service.renew(id);
	    }

	    @GetMapping("/{id}")
	    public Subscription getById(@PathVariable Long id) {
	        return service.getById(id);
	    }

	    @GetMapping("/member/{memberId}")
	    public List<Subscription> getByMember(@PathVariable Long memberId) {
	        return service.getByMember(memberId);
	    }

	    @GetMapping("/member/{memberId}/active")
	    public Subscription getActiveByMember(@PathVariable Long memberId) {
	        return service.getActiveByMember(memberId);
	    }
}