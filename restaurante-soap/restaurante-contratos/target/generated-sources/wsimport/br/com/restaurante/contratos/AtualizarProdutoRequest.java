
package br.com.restaurante.contratos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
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
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="categoriaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="nome" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="descricao" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="imagemPath" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="preco" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="porcao" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="disponivel" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
    "id",
    "categoriaId",
    "nome",
    "descricao",
    "imagemPath",
    "preco",
    "porcao",
    "disponivel"
})
@XmlRootElement(name = "AtualizarProdutoRequest")
public class AtualizarProdutoRequest {

    protected long id;
    protected long categoriaId;
    @XmlElement(required = true)
    protected String nome;
    @XmlElement(required = true)
    protected String descricao;
    @XmlElement(required = true)
    protected String imagemPath;
    @XmlElement(required = true)
    protected String preco;
    @XmlElement(required = true)
    protected String porcao;
    protected boolean disponivel;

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
     * Obtém o valor da propriedade categoriaId.
     * 
     */
    public long getCategoriaId() {
        return categoriaId;
    }

    /**
     * Define o valor da propriedade categoriaId.
     * 
     */
    public void setCategoriaId(long value) {
        this.categoriaId = value;
    }

    /**
     * Obtém o valor da propriedade nome.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o valor da propriedade nome.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNome(String value) {
        this.nome = value;
    }

    /**
     * Obtém o valor da propriedade descricao.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Define o valor da propriedade descricao.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescricao(String value) {
        this.descricao = value;
    }

    /**
     * Obtém o valor da propriedade imagemPath.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImagemPath() {
        return imagemPath;
    }

    /**
     * Define o valor da propriedade imagemPath.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImagemPath(String value) {
        this.imagemPath = value;
    }

    /**
     * Obtém o valor da propriedade preco.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPreco() {
        return preco;
    }

    /**
     * Define o valor da propriedade preco.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPreco(String value) {
        this.preco = value;
    }

    /**
     * Obtém o valor da propriedade porcao.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPorcao() {
        return porcao;
    }

    /**
     * Define o valor da propriedade porcao.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPorcao(String value) {
        this.porcao = value;
    }

    /**
     * Obtém o valor da propriedade disponivel.
     * 
     */
    public boolean isDisponivel() {
        return disponivel;
    }

    /**
     * Define o valor da propriedade disponivel.
     * 
     */
    public void setDisponivel(boolean value) {
        this.disponivel = value;
    }

}
