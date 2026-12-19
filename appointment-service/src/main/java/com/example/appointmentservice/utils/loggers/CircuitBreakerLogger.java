package com.example.appointmentservice.utils.loggers;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CircuitBreakerLogger {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    @PostConstruct
    public void registerEvent() {

        circuitBreakerRegistry.getAllCircuitBreakers()
                .forEach(this::registerStateTransition);

        circuitBreakerRegistry.getEventPublisher()
                .onEntryAdded(event ->
                        registerStateTransition(event.getAddedEntry())
                );
    }

    private void registerStateTransition(CircuitBreaker circuitBreaker) {

        circuitBreaker.getEventPublisher()
                .onStateTransition(event -> {

                    log.info(
                            "CircuitBreaker '{}' changed state from {} to {}",
                            event.getCircuitBreakerName(),
                            event.getStateTransition().getFromState(),
                            event.getStateTransition().getToState()
                    );
                });

        circuitBreaker.getEventPublisher()
                .onError(event ->
                        log.error(
                                "CircuitBreaker [{}] recorded error: {}",
                                event.getCircuitBreakerName(),
                                event.getThrowable().getMessage()
                        ));

        circuitBreaker.getEventPublisher()
                .onSuccess(event ->
                        log.info(
                                "CircuitBreaker [{}] recorded success",
                                event.getCircuitBreakerName()
                        ));

        circuitBreaker.getEventPublisher()
                .onCallNotPermitted(event ->
                        log.warn(
                                "CircuitBreaker [{}] rejected call",
                                event.getCircuitBreakerName()
                        ));
    }
}
