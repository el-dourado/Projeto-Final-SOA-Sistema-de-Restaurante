
package br.com.restaurante.contratos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de anonymous complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="pedidoId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="produtoId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="quantidade" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "pedidoId",
    "produtoId",
    "quantidade"
})
@XmlRootElement(name = "AdicionarItemRequest")
public class AdicionarItemRequest {

    protected long pedidoId;
    protected long produtoId;
    protected int quantidade;

    /**
     * Obtém o valor da propriedade pedidoId.
     * 
     */
    public long getPedidoId() {
        return pedidoId;
    }

    /**
     * Define o valor da propriedade pedidoId.
     * 
     */
    public void setPedidoId(long value) {
        this.pedidoId = value;
    }

    /**
     * Obtém o valor da propriedade produtoId.
     * 
     */
    public long getProdutoId() {
        return produtoId;
    }

    /**
     * Define o valor da propriedade produtoId.
     * 
     */
    public void setProdutoId(long value) {
        this.produtoId = value;
    }

    /**
     * Obtém o valor da propriedade quantidade.
     * 
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Define o valor da propriedade quantidade.
     * 
     */
    public void setQuantidade(int value) {
        this.quantidade = value;
    }

}
