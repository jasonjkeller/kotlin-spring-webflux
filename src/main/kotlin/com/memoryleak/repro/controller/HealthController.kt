package com.memoryleak.repro.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import java.time.LocalDateTime

@RestController
@RequestMapping("/health")
class HealthController {

    @GetMapping
    fun health(): Map<String, Any> {
        return mapOf(
            "status" to "UP",
            "timestamp" to LocalDateTime.now(),
            "service" to "repro-application"
        )
    }

    @GetMapping("/reactive")
    fun reactiveHealth(): Mono<Map<String, Any>> {
        return Mono.just(
            mapOf(
                "status" to "UP",
                "timestamp" to LocalDateTime.now(),
                "service" to "repro-application",
                "type" to "reactive"
            )
        )
    }
}
