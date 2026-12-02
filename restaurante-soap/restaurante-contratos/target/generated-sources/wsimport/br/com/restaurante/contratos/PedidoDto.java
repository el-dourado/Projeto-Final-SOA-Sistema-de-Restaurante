
package br.com.restaurante.contratos;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de PedidoDto complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>{@code
 * <complexType name="PedidoDto">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="mesaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         <element name="status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="abertoEm" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="fechadoEm" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="total" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="itens" type="{http://restaurante.com.br/soap/v1}ItemPedidoDto" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PedidoDto", propOrder = {
    "id",
    "mesaId",
    "status",
    "abertoEm",
    "fechadoEm",
    "total",
    "itens"
})
public class PedidoDto {

    protected long id;
    protected long mesaId;
    @XmlElement(required = true)
    protected String status;
    @XmlElement(required = true)
    protected String abertoEm;
    protected String fechadoEm;
    @XmlElement(required = true)
    protected String total;
    protected List<ItemPedidoDto> itens;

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
     * Obtém o valor da propriedade mesaId.
     * 
     */
    public long getMesaId() {
        return mesaId;
    }

    /**
     * Define o valor da propriedade mesaId.
     * 
     */
    public void setMesaId(long value) {
        this.mesaId = value;
    }

    /**
     * Obtém o valor da propriedade status.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Define o valor da propriedade status.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Obtém o valor da propriedade abertoEm.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAbertoEm() {
        return abertoEm;
    }

    /**
     * Define o valor da propriedade abertoEm.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAbertoEm(String value) {
        this.abertoEm = value;
    }

    /**
     * Obtém o valor da propriedade fechadoEm.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechadoEm() {
        return fechadoEm;
    }

    /**
     * Define o valor da propriedade fechadoEm.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechadoEm(String value) {
        this.fechadoEm = value;
    }

    /**
     * Obtém o valor da propriedade total.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTotal() {
        return total;
    }

    /**
     * Define o valor da propriedade total.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTotal(String value) {
        this.total = value;
    }

    /**
     * Gets the value of the itens property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the itens property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getItens().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ItemPedidoDto }
     * 
     * 
     * @return
     *     The value of the itens property.
     */
    public List<ItemPedidoDto> getItens() {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        return this.itens;
    }

}
