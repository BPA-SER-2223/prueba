
package org.example.clases;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the org.example.clases package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _CalcularArea_QNAME = new QName("http://example.org/", "calcularArea");
    private static final QName _CalcularAreaResponse_QNAME = new QName("http://example.org/", "calcularAreaResponse");
    private static final QName _CalcularPerimetro_QNAME = new QName("http://example.org/", "calcularPerimetro");
    private static final QName _CalcularPerimetroResponse_QNAME = new QName("http://example.org/", "calcularPerimetroResponse");
    private static final QName _CalcularVolumen_QNAME = new QName("http://example.org/", "calcularVolumen");
    private static final QName _CalcularVolumenAreaPerimetro_QNAME = new QName("http://example.org/", "calcularVolumenAreaPerimetro");
    private static final QName _CalcularVolumenAreaPerimetroResponse_QNAME = new QName("http://example.org/", "calcularVolumenAreaPerimetroResponse");
    private static final QName _CalcularVolumenResponse_QNAME = new QName("http://example.org/", "calcularVolumenResponse");
    private static final QName _NumeroParametrosFigura_QNAME = new QName("http://example.org/", "numeroParametrosFigura");
    private static final QName _NumeroParametrosFiguraResponse_QNAME = new QName("http://example.org/", "numeroParametrosFiguraResponse");
    private static final QName _RresultadoFigura_QNAME = new QName("http://example.org/", "rresultadoFigura");
    private static final QName _RresultadoFiguraResponse_QNAME = new QName("http://example.org/", "rresultadoFiguraResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: org.example.clases
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CalcularArea }
     * 
     * @return
     *     the new instance of {@link CalcularArea }
     */
    public CalcularArea createCalcularArea() {
        return new CalcularArea();
    }

    /**
     * Create an instance of {@link CalcularAreaResponse }
     * 
     * @return
     *     the new instance of {@link CalcularAreaResponse }
     */
    public CalcularAreaResponse createCalcularAreaResponse() {
        return new CalcularAreaResponse();
    }

    /**
     * Create an instance of {@link CalcularPerimetro }
     * 
     * @return
     *     the new instance of {@link CalcularPerimetro }
     */
    public CalcularPerimetro createCalcularPerimetro() {
        return new CalcularPerimetro();
    }

    /**
     * Create an instance of {@link CalcularPerimetroResponse }
     * 
     * @return
     *     the new instance of {@link CalcularPerimetroResponse }
     */
    public CalcularPerimetroResponse createCalcularPerimetroResponse() {
        return new CalcularPerimetroResponse();
    }

    /**
     * Create an instance of {@link CalcularVolumen }
     * 
     * @return
     *     the new instance of {@link CalcularVolumen }
     */
    public CalcularVolumen createCalcularVolumen() {
        return new CalcularVolumen();
    }

    /**
     * Create an instance of {@link CalcularVolumenAreaPerimetro }
     * 
     * @return
     *     the new instance of {@link CalcularVolumenAreaPerimetro }
     */
    public CalcularVolumenAreaPerimetro createCalcularVolumenAreaPerimetro() {
        return new CalcularVolumenAreaPerimetro();
    }

    /**
     * Create an instance of {@link CalcularVolumenAreaPerimetroResponse }
     * 
     * @return
     *     the new instance of {@link CalcularVolumenAreaPerimetroResponse }
     */
    public CalcularVolumenAreaPerimetroResponse createCalcularVolumenAreaPerimetroResponse() {
        return new CalcularVolumenAreaPerimetroResponse();
    }

    /**
     * Create an instance of {@link CalcularVolumenResponse }
     * 
     * @return
     *     the new instance of {@link CalcularVolumenResponse }
     */
    public CalcularVolumenResponse createCalcularVolumenResponse() {
        return new CalcularVolumenResponse();
    }

    /**
     * Create an instance of {@link NumeroParametrosFigura }
     * 
     * @return
     *     the new instance of {@link NumeroParametrosFigura }
     */
    public NumeroParametrosFigura createNumeroParametrosFigura() {
        return new NumeroParametrosFigura();
    }

    /**
     * Create an instance of {@link NumeroParametrosFiguraResponse }
     * 
     * @return
     *     the new instance of {@link NumeroParametrosFiguraResponse }
     */
    public NumeroParametrosFiguraResponse createNumeroParametrosFiguraResponse() {
        return new NumeroParametrosFiguraResponse();
    }

    /**
     * Create an instance of {@link RresultadoFigura }
     * 
     * @return
     *     the new instance of {@link RresultadoFigura }
     */
    public RresultadoFigura createRresultadoFigura() {
        return new RresultadoFigura();
    }

    /**
     * Create an instance of {@link RresultadoFiguraResponse }
     * 
     * @return
     *     the new instance of {@link RresultadoFiguraResponse }
     */
    public RresultadoFiguraResponse createRresultadoFiguraResponse() {
        return new RresultadoFiguraResponse();
    }

    /**
     * Create an instance of {@link ResultadoFigura }
     * 
     * @return
     *     the new instance of {@link ResultadoFigura }
     */
    public ResultadoFigura createResultadoFigura() {
        return new ResultadoFigura();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularArea }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularArea }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularArea")
    public JAXBElement<CalcularArea> createCalcularArea(CalcularArea value) {
        return new JAXBElement<>(_CalcularArea_QNAME, CalcularArea.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularAreaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularAreaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularAreaResponse")
    public JAXBElement<CalcularAreaResponse> createCalcularAreaResponse(CalcularAreaResponse value) {
        return new JAXBElement<>(_CalcularAreaResponse_QNAME, CalcularAreaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularPerimetro }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularPerimetro }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularPerimetro")
    public JAXBElement<CalcularPerimetro> createCalcularPerimetro(CalcularPerimetro value) {
        return new JAXBElement<>(_CalcularPerimetro_QNAME, CalcularPerimetro.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularPerimetroResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularPerimetroResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularPerimetroResponse")
    public JAXBElement<CalcularPerimetroResponse> createCalcularPerimetroResponse(CalcularPerimetroResponse value) {
        return new JAXBElement<>(_CalcularPerimetroResponse_QNAME, CalcularPerimetroResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularVolumen }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularVolumen }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularVolumen")
    public JAXBElement<CalcularVolumen> createCalcularVolumen(CalcularVolumen value) {
        return new JAXBElement<>(_CalcularVolumen_QNAME, CalcularVolumen.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularVolumenAreaPerimetro }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularVolumenAreaPerimetro }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularVolumenAreaPerimetro")
    public JAXBElement<CalcularVolumenAreaPerimetro> createCalcularVolumenAreaPerimetro(CalcularVolumenAreaPerimetro value) {
        return new JAXBElement<>(_CalcularVolumenAreaPerimetro_QNAME, CalcularVolumenAreaPerimetro.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularVolumenAreaPerimetroResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularVolumenAreaPerimetroResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularVolumenAreaPerimetroResponse")
    public JAXBElement<CalcularVolumenAreaPerimetroResponse> createCalcularVolumenAreaPerimetroResponse(CalcularVolumenAreaPerimetroResponse value) {
        return new JAXBElement<>(_CalcularVolumenAreaPerimetroResponse_QNAME, CalcularVolumenAreaPerimetroResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CalcularVolumenResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CalcularVolumenResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "calcularVolumenResponse")
    public JAXBElement<CalcularVolumenResponse> createCalcularVolumenResponse(CalcularVolumenResponse value) {
        return new JAXBElement<>(_CalcularVolumenResponse_QNAME, CalcularVolumenResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NumeroParametrosFigura }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NumeroParametrosFigura }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "numeroParametrosFigura")
    public JAXBElement<NumeroParametrosFigura> createNumeroParametrosFigura(NumeroParametrosFigura value) {
        return new JAXBElement<>(_NumeroParametrosFigura_QNAME, NumeroParametrosFigura.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NumeroParametrosFiguraResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NumeroParametrosFiguraResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "numeroParametrosFiguraResponse")
    public JAXBElement<NumeroParametrosFiguraResponse> createNumeroParametrosFiguraResponse(NumeroParametrosFiguraResponse value) {
        return new JAXBElement<>(_NumeroParametrosFiguraResponse_QNAME, NumeroParametrosFiguraResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RresultadoFigura }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RresultadoFigura }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "rresultadoFigura")
    public JAXBElement<RresultadoFigura> createRresultadoFigura(RresultadoFigura value) {
        return new JAXBElement<>(_RresultadoFigura_QNAME, RresultadoFigura.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RresultadoFiguraResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RresultadoFiguraResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://example.org/", name = "rresultadoFiguraResponse")
    public JAXBElement<RresultadoFiguraResponse> createRresultadoFiguraResponse(RresultadoFiguraResponse value) {
        return new JAXBElement<>(_RresultadoFiguraResponse_QNAME, RresultadoFiguraResponse.class, null, value);
    }

}
