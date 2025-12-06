package br.com.lfavero.estudos_api.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class EnderecoDto(

    @JsonProperty("cep")
    val cep: String?,

    @JsonProperty("street")
    val logradouro: String?,

    @JsonProperty("city")
    val cidade: String?,

    @JsonProperty("state")
    val estado: String?,

    @JsonProperty("neighborhood")
    val bairro: String?,

    @JsonProperty("service")
    val fonteInfo: String?
)

/*
cep	"87307320"
state	"PR"
city	"Campo Mourão"
neighborhood	"Residencial Parque Arnaldo Walter Bronzel"
street	"Rua Lurdes Sambati"
service	"open-cep"
*/