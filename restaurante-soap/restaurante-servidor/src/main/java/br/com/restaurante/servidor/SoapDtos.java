package br.com.restaurante.servidor;

import br.com.restaurante.contratos.*;
import br.com.restaurante.dominio.*;

public final class SoapDtos {
    private SoapDtos() {}

    public static MesaDto mesa(Mesa m) {
        MesaDto dto = new MesaDto();
        dto.setId(m.id());
        dto.setNumero(m.numero());
        dto.setAtiva(m.ativa());
        return dto;
    }

    public static CategoriaDto categoria(Categoria c) {
        CategoriaDto dto = new CategoriaDto();
        dto.setId(c.id());
        dto.setNome(c.nome());
        dto.setAtiva(c.ativa());
        return dto;
    }

    public static ProdutoDto produto(Produto p) {
        ProdutoDto dto = new ProdutoDto();
        dto.setId(p.id());
        dto.setCategoriaId(p.categoriaId());
        dto.setNome(p.nome());
        dto.setDescricao(p.descricao());
        dto.setImagemPath(p.imagemPath());
        dto.setPreco(p.preco().toPlainString());
        dto.setPorcao(p.porcao());
        dto.setDisponivel(p.disponivel());
        return dto;
    }

    public static ItemPedidoDto item(ItemPedido i) {
        ItemPedidoDto dto = new ItemPedidoDto();
        dto.setId(i.id());
        dto.setProdutoId(i.produtoId());
        dto.setNomeProduto(i.nomeProduto());
        dto.setPrecoUnitario(i.precoUnitario().toPlainString());
        dto.setQuantidade(i.quantidade());
        dto.setSubtotal(i.subtotal().toPlainString());
        return dto;
    }

    public static PedidoDto pedido(Pedido p) {
        PedidoDto dto = new PedidoDto();
        dto.setId(p.id());
        dto.setMesaId(p.mesaId());
        dto.setStatus(p.status().name());
        dto.setAbertoEm(p.abertoEm().toString());
        if (p.fechadoEm() != null) {
            dto.setFechadoEm(p.fechadoEm().toString());
        }
        dto.setTotal(p.total().toPlainString());
        for (ItemPedido item : p.itens()) {
            dto.getItens().add(item(item));
        }
        return dto;
    }
}
