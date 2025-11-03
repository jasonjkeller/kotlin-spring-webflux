package com.memoryleak.repro.controller

import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.time.Duration
import java.time.LocalDateTime
import java.util.function.Consumer
import java.util.function.Function

@RestController
@RequestMapping("/api")
class ReproController {
    private val client = WebClient.builder().build()

    @GetMapping("/hello")
    fun hello(@RequestParam(defaultValue = "World") name: String): Map<String, Any> {
        return mapOf(
            "message" to "Hello, $name!",
            "timestamp" to LocalDateTime.now(),
            "endpoint" to "traditional"
        )
    }

    @GetMapping("/reactive/hello")
    fun reactiveHello(@RequestParam(defaultValue = "World") name: String): Mono<Map<String, Any>> {
        return Mono.just(
            mapOf(
                "message" to "Hello, $name!",
                "timestamp" to LocalDateTime.now(),
                "endpoint" to "reactive"
            )
        ).delayElement(Duration.ofMillis(100)) as Mono<Map<String, Any>>
    }

    @GetMapping("/stream")
    fun stream(@RequestParam(defaultValue = "5") count: Int): Flux<Map<String, Any>> {
        return Flux.range(1, count)
            .delayElements(Duration.ofSeconds(1))
            .map { i ->
                mapOf(
                    "sequence" to i,
                    "timestamp" to LocalDateTime.now(),
                    "message" to "Stream item $i of $count"
                )
            }
    }

    @PostMapping("/echo")
    fun echo(@RequestBody payload: Map<String, Any>): Mono<Map<String, Any>> {
        return Mono.just(
            mapOf(
                "echo" to payload,
                "timestamp" to LocalDateTime.now(),
                "processed" to true
            )
        )
    }

    @GetMapping("/repro/success")
    fun success(): Mono<ResponseEntity<String?>?> {
        return client.get()
            .uri("https://example.com/")
            .retrieve()
            .bodyToMono(String::class.java)
            .map(Function { s: String? ->
                ResponseEntity.ok()
                    .contentType(MediaType.TEXT_HTML)
                    .body<String?>(s)
            })
            .doOnSuccess(Consumer { s: ResponseEntity<String?>? -> println(s.toString()) })
    }

    @GetMapping("/repro/hello")
    fun hello(): Mono<ResponseEntity<String?>?> {
        val response = ResponseEntity.ok()
            .contentType(MediaType.TEXT_HTML)
            .body<String?>("Hello World!!!")
        return Mono.just<ResponseEntity<String?>?>(response)
            .doOnSuccess(Consumer { s: ResponseEntity<String?>? -> println("in doOnSuccess hello world") })
    }

}
