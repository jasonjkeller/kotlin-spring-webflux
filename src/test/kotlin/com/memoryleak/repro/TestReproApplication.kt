package com.memoryleak.repro

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<ReproApplication>().with(TestcontainersConfiguration::class).run(*args)
}
