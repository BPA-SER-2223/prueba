
package org.example.clases;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para resultadoFigura complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="resultadoFigura">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="area" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="perimetro" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="volumen" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "resultadoFigura", propOrder = {
    "area",
    "perimetro",
    "volumen"
})
public class ResultadoFigura {

    protected double area;
    protected double perimetro;
    protected double volumen;

    /**
     * Obtiene el valor de la propiedad area.
     * 
     */
    public double getArea() {
        return area;
    }

    /**
     * Define el valor de la propiedad area.
     * 
     */
    public void setArea(double value) {
        this.area = value;
    }

    /**
     * Obtiene el valor de la propiedad perimetro.
     * 
     */
    public double getPerimetro() {
        return perimetro;
    }

    /**
     * Define el valor de la propiedad perimetro.
     * 
     */
    public void setPerimetro(double value) {
        this.perimetro = value;
    }

    /**
     * Obtiene el valor de la propiedad volumen.
     * 
     */
    public double getVolumen() {
        return volumen;
    }

    /**
     * Define el valor de la propiedad volumen.
     * 
     */
    public void setVolumen(double value) {
        this.volumen = value;
    }

}
