package br.com.restaurante.infraestrutura;

import br.com.restaurante.aplicacao.PortaCredenciais;
import br.com.restaurante.aplicacao.UsuarioAutenticado;
import br.com.restaurante.dominio.PapelUsuario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Map;
import java.util.Optional;

public class CredenciaisExternas implements PortaCredenciais {
    private final Map<String, RegistroCredencial> usuarios;

    private record RegistroCredencial(String senha, PapelUsuario papel) {}

    public CredenciaisExternas(String senhaAdmin, String senhaGarcom) {
        this.usuarios = Map.of(
                "admin", new RegistroCredencial(senhaAdmin, PapelUsuario.ADMIN),
                "garcom", new RegistroCredencial(senhaGarcom, PapelUsuario.GARCOM)
        );
    }

    public static CredenciaisExternas carregarDoAmbiente() {
        String adminPass = envOuPadrao("RESTAURANTE_ADMIN_PASS", "admin1234567");
        String garcomPass = envOuPadrao("RESTAURANTE_GARCOM_PASS", "garcom123456");
        return new CredenciaisExternas(adminPass, garcomPass);
    }

    @Override
    public Optional<UsuarioAutenticado> autenticar(String usuario, String senha) {
        if (usuario == null || senha == null) {
            return Optional.empty();
        }
        RegistroCredencial reg = usuarios.get(usuario.trim());
        if (reg == null) {
            return Optional.empty();
        }
        boolean igual = MessageDigest.isEqual(
                reg.senha().getBytes(StandardCharsets.UTF_8),
                senha.getBytes(StandardCharsets.UTF_8)
        );
        return igual ? Optional.of(new UsuarioAutenticado(usuario.trim(), reg.papel())) : Optional.empty();
    }

    private static String envOuPadrao(String chave, String padrao) {
        String v = System.getenv(chave);
        return (v == null || v.isBlank()) ? padrao : v.trim();
    }
}
