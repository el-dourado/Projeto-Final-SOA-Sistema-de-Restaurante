package br.com.restaurante.aplicacao;

import java.util.Optional;

public interface PortaCredenciais {
    Optional<UsuarioAutenticado> autenticar(String usuario, String senha);
}
