package br.com.lfavero.estudos_api.services

import br.com.lfavero.estudos_api.dto.EnderecoDto
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@FeignClient(name = "api-ceps", url = "\${base.url}")
interface CepService {

    @GetMapping("/{cep}")
    fun buscaEndereco(@PathVariable cep: String?) : EnderecoDto

}