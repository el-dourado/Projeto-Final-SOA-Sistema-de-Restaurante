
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
 *         <element name="mesa" type="{http://restaurante.com.br/soap/v1}MesaDto"/>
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
    "mesa"
})
@XmlRootElement(name = "AtualizarMesaResponse")
public class AtualizarMesaResponse {

    @XmlElement(required = true)
    protected MesaDto mesa;

    /**
     * Obtém o valor da propriedade mesa.
     * 
     * @return
     *     possible object is
     *     {@link MesaDto }
     *     
     */
    public MesaDto getMesa() {
        return mesa;
    }

    /**
     * Define o valor da propriedade mesa.
     * 
     * @param value
     *     allowed object is
     *     {@link MesaDto }
     *     
     */
    public void setMesa(MesaDto value) {
        this.mesa = value;
    }

}
