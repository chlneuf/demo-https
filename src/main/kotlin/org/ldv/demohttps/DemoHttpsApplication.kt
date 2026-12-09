package org.ldv.demohttps

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DemoHttpsApplication

fun main(args: Array<String>) {
    runApplication<DemoHttpsApplication>(*args)
}
