package com.streamer.account.infrastructure.adapters.in.web;

import com.streamer.account.application.ports.in.CreateAccountUseCase;
import com.streamer.account.application.ports.in.SubscribeToPlanUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final SubscribeToPlanUseCase subscribeToPlanUseCase;
    private final CreateAccountUseCase createAccountUseCase;

    public AccountController(SubscribeToPlanUseCase subscribeToPlanUseCase, CreateAccountUseCase createAccountUseCase) {
        this.subscribeToPlanUseCase = subscribeToPlanUseCase;
        this.createAccountUseCase = createAccountUseCase;
    }

    @PostMapping
    public ResponseEntity<UUID> createAccount(@RequestBody CreateAccountRequest request) {
        try {
            CreateAccountUseCase.CreateAccountCommand command = CreateAccountUseCase.CreateAccountCommand.builder()
                    .name(request.getName())
                    .email(request.getEmail())
                    .build();
            UUID accountId = createAccountUseCase.createAccount(command);
            return ResponseEntity.ok(accountId);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribe(@RequestBody SubscribeRequest request) {
        try {
            SubscribeToPlanUseCase.SubscribeCommand command = SubscribeToPlanUseCase.SubscribeCommand.builder()
                    .accountId(request.getAccountId())
                    .planId(request.getPlanId())
                    .creditCardId(request.getCreditCardId())
                    .build();

            subscribeToPlanUseCase.subscribe(command);
            return ResponseEntity.ok("Assinatura realizada com sucesso.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao assinar plano: " + e.getMessage());
        }
    }

    public static class CreateAccountRequest {
        private String name;
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class SubscribeRequest {
        private UUID accountId;
        private UUID planId;
        private UUID creditCardId;

        public UUID getAccountId() { return accountId; }
        public void setAccountId(UUID accountId) { this.accountId = accountId; }
        public UUID getPlanId() { return planId; }
        public void setPlanId(UUID planId) { this.planId = planId; }
        public UUID getCreditCardId() { return creditCardId; }
        public void setCreditCardId(UUID creditCardId) { this.creditCardId = creditCardId; }
    }
}
