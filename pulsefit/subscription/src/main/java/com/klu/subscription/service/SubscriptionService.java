package com.klu.subscription.service;

import com.klu.subscription.model.Plan;
import com.klu.subscription.model.Subscription;
import com.klu.subscription.model.SubscriptionStatus;
import com.klu.subscription.repo.SubscriptionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {
 
	private final SubscriptionRepository repo;
    private final PlanService planService;

    public SubscriptionService(SubscriptionRepository repo, PlanService planService) {
        this.repo = repo;
        this.planService = planService;
    }

    public Subscription subscribe(Long memberId, Long planId) {
        if (repo.findFirstByMemberIdAndStatusOrderByEndDateDesc(memberId, SubscriptionStatus.ACTIVE).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Member already has an active subscription");
        }
        Plan plan = planService.getById(planId);
        Subscription sub = new Subscription();
        sub.setMemberId(memberId);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusDays(plan.getDurationDays()));
        sub.setStatus(SubscriptionStatus.ACTIVE);
        return repo.save(sub);
    }

    public Subscription renew(Long subscriptionId) {
        Subscription sub = getById(subscriptionId);
        LocalDate today = LocalDate.now();
        // still running: extend from current end date; lapsed: restart from today
        LocalDate base = sub.getEndDate().isAfter(today) ? sub.getEndDate() : today;
        sub.setEndDate(base.plusDays(sub.getPlan().getDurationDays()));
        sub.setStatus(SubscriptionStatus.ACTIVE);
        return repo.save(sub);
    }

    public Subscription getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Subscription not found: " + id));
    }

    public List<Subscription> getByMember(Long memberId) {
        return repo.findByMemberId(memberId);
    }

    public Subscription getActiveByMember(Long memberId) {
        return repo.findFirstByMemberIdAndStatusOrderByEndDateDesc(memberId, SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No active subscription for member: " + memberId));
    }

    // runs daily at midnight; needs @EnableScheduling on the main class
    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void expireSubscriptions() {
        List<Subscription> lapsed = repo.findByStatusAndEndDateBefore(SubscriptionStatus.ACTIVE, LocalDate.now());
        lapsed.forEach(s -> s.setStatus(SubscriptionStatus.EXPIRED));
        repo.saveAll(lapsed);
    }
}
