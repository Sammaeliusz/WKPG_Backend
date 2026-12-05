package com.wkgp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * Wkgp application
 *
 * @constructor Creates a new Wkgp Application
 */
@SpringBootApplication
class WkgpApplication

/**
 * Main
 *
 * @param args
 */
fun main(args: Array<String>) {
    runApplication<WkgpApplication>(*args)
}
