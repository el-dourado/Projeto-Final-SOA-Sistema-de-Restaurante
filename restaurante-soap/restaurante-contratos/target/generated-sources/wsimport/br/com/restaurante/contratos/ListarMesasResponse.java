
package br.com.restaurante.contratos;

import java.util.ArrayList;
import java.util.List;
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
 *         <element name="mesas" type="{http://restaurante.com.br/soap/v1}MesaDto" maxOccurs="unbounded" minOccurs="0"/>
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
    "mesas"
})
@XmlRootElement(name = "ListarMesasResponse")
public class ListarMesasResponse {

    protected List<MesaDto> mesas;

    /**
     * Gets the value of the mesas property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the mesas property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMesas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MesaDto }
     * 
     * 
     * @return
     *     The value of the mesas property.
     */
    public List<MesaDto> getMesas() {
        if (mesas == null) {
            mesas = new ArrayList<>();
        }
        return this.mesas;
    }

}
