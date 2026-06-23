package com.streamer.account.application.services;

import com.streamer.account.application.ports.in.SubscribeToPlanUseCase;
import com.streamer.account.application.ports.out.AccountRepository;
import com.streamer.account.application.ports.out.PaymentGateway;
import com.streamer.account.application.ports.out.PlanRepository;
import com.streamer.account.domain.models.Account;
import com.streamer.account.domain.models.Plan;
import com.streamer.account.domain.models.Subscription;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SubscribeToPlanService implements SubscribeToPlanUseCase {

    private final AccountRepository accountRepository;
    private final PlanRepository planRepository;
    private final PaymentGateway paymentGateway;

    public SubscribeToPlanService(AccountRepository accountRepository, PlanRepository planRepository, PaymentGateway paymentGateway) {
        this.accountRepository = accountRepository;
        this.planRepository = planRepository;
        this.paymentGateway = paymentGateway;
    }

    @Override
    public void subscribe(SubscribeCommand command) {
        Account account = accountRepository.findById(command.getAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));

        Plan plan = planRepository.findById(command.getPlanId())
                .orElseThrow(() -> new IllegalArgumentException("Plan not found"));

        // Simulate creating a subscription object to check the rules
        Subscription subscription = Subscription.builder()
                .id(UUID.randomUUID())
                .plan(plan)
                .startDate(LocalDateTime.now())
                .active(true)
                .build();

        // This will throw ActivePlanAlreadyExistsException if the rule is violated
        account.addSubscription(subscription);

        // If rule passed, authorize payment through gateway
        paymentGateway.authorizePayment(command.getCreditCardId(), plan.getPrice(), "Streamer " + plan.getName());

        // Payment authorized successfully, save account
        accountRepository.save(account);
    }
}
