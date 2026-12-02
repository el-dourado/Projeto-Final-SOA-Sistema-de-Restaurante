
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
    "pedidoId"
})
@XmlRootElement(name = "CancelarPedidoRequest")
public class CancelarPedidoRequest {

    protected long pedidoId;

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

}
