package br.com.lfavero.estudos_api.facade

import br.com.lfavero.estudos_api.dto.EnderecoDto
import br.com.lfavero.estudos_api.services.CepService
import org.springframework.stereotype.Component

@Component
class EnderecoFacade(
    private val service: CepService
) {
    fun buscaEndereco(cep: String): EnderecoDto {
        return service.buscaEndereco(cep)
    }
}