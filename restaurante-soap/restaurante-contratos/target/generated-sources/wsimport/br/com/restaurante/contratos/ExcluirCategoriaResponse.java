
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
 *         <element name="excluida" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
    "excluida"
})
@XmlRootElement(name = "ExcluirCategoriaResponse")
public class ExcluirCategoriaResponse {

    protected boolean excluida;

    /**
     * Obtém o valor da propriedade excluida.
     * 
     */
    public boolean isExcluida() {
        return excluida;
    }

    /**
     * Define o valor da propriedade excluida.
     * 
     */
    public void setExcluida(boolean value) {
        this.excluida = value;
    }

}
