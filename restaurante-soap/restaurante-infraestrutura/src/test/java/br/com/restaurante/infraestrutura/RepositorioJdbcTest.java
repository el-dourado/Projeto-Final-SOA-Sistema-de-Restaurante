package br.com.restaurante.infraestrutura;

import br.com.restaurante.aplicacao.AplicacaoRestaurante;
import br.com.restaurante.dominio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioJdbcTest {
    private AplicacaoRestaurante app;

    @BeforeEach
    void setup() {
        String dbName = "restaurante_" + UUID.randomUUID().toString().replace("-", "");
        Banco banco = new Banco("jdbc:h2:mem:" + dbName + ";MODE=MySQL;DB_CLOSE_DELAY=-1", "sa", "");
        banco.migrar();
        app = new AplicacaoRestaurante(new RepositorioJdbc(banco));
    }

    @Test
    void devePersistirFluxoCompletoNoBancoViaFlywayEJdbc() {
        Mesa mesa = app.criarMesa(5, true);
        Categoria cat = app.criarCategoria("Massas", true);
        Produto prod = app.criarProduto(cat.id(), "Lasanha", "Bolonhesa", "assets/lasanha.jpg",
                new BigDecimal("42.00"), "400g", true);

        Pedido pedido = app.abrirPedido(mesa.id());
        pedido = app.adicionarItem(pedido.id(), prod.id(), 2);
        assertEquals(new BigDecimal("84.00"), pedido.total());

        Pedido fechado = app.fecharPedido(pedido.id());
        assertEquals(StatusPedido.FECHADO, fechado.status());
        assertEquals(1, app.listarPedidosPorMesa(mesa.id()).size());
    }
}
