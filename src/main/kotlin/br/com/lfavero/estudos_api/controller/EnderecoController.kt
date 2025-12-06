package br.com.lfavero.estudos_api.controller

import br.com.lfavero.estudos_api.dto.EnderecoDto
import br.com.lfavero.estudos_api.facade.EnderecoFacade
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class EnderecoController(
    private val facade: EnderecoFacade
) {
    @GetMapping()
    fun buscaEndereco(@RequestParam(required = true) cep: String): ResponseEntity<EnderecoDto>{
        return ResponseEntity.status(HttpStatus.OK).body(facade.buscaEndereco(cep))
    }
}