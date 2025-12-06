package br.com.lfavero.estudos_api

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients

@EnableFeignClients
@SpringBootApplication
class EstudosApiApplication

fun main(args: Array<String>) {
	runApplication<EstudosApiApplication>(*args)
}
