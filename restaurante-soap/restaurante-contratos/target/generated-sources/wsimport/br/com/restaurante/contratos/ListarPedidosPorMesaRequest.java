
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
 *         <element name="mesaId" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
    "mesaId"
})
@XmlRootElement(name = "ListarPedidosPorMesaRequest")
public class ListarPedidosPorMesaRequest {

    protected long mesaId;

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

}
