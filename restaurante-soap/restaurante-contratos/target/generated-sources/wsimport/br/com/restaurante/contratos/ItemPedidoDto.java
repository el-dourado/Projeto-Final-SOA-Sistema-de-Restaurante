
package br.com.restaurante.contratos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de ItemPedidoDto complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>{@code
 * <complexType name="ItemPedidoDto">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="produtoId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="nomeProduto" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="precoUnitario" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="quantidade" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="subtotal" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ItemPedidoDto", propOrder = {
    "id",
    "produtoId",
    "nomeProduto",
    "precoUnitario",
    "quantidade",
    "subtotal"
})
public class ItemPedidoDto {

    protected long id;
    protected long produtoId;
    @XmlElement(required = true)
    protected String nomeProduto;
    @XmlElement(required = true)
    protected String precoUnitario;
    protected int quantidade;
    @XmlElement(required = true)
    protected String subtotal;

    /**
     * Obtém o valor da propriedade id.
     * 
     */
    public long getId() {
        return id;
    }

    /**
     * Define o valor da propriedade id.
     * 
     */
    public void setId(long value) {
        this.id = value;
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
     * Obtém o valor da propriedade nomeProduto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNomeProduto() {
        return nomeProduto;
    }

    /**
     * Define o valor da propriedade nomeProduto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNomeProduto(String value) {
        this.nomeProduto = value;
    }

    /**
     * Obtém o valor da propriedade precoUnitario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrecoUnitario() {
        return precoUnitario;
    }

    /**
     * Define o valor da propriedade precoUnitario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrecoUnitario(String value) {
        this.precoUnitario = value;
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

    /**
     * Obtém o valor da propriedade subtotal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubtotal() {
        return subtotal;
    }

    /**
     * Define o valor da propriedade subtotal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubtotal(String value) {
        this.subtotal = value;
    }

}
