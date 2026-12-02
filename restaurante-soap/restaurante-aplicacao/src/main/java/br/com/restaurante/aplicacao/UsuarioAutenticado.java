package br.com.restaurante.aplicacao;

import br.com.restaurante.dominio.PapelUsuario;

public record UsuarioAutenticado(String login, PapelUsuario papel) {
}
