package br.com.teste.produtos.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Dados recebidos no POST e no PUT. O codigo e gerado pelo banco. */
public record ProdutoRequest(
        @NotBlank @Size(max = 255) String nome,
        @NotNull @Positive @Digits(integer = 10, fraction = 2) BigDecimal preco,
        @NotBlank @Size(max = 255) String marca) {
}
