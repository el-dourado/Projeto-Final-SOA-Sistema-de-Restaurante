
package br.com.restaurante.contratos;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the br.com.restaurante.contratos package. 
 * <p>An ObjectFactory allows you to programatically 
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

    private static final QName _RestauranteFault_QNAME = new QName("http://restaurante.com.br/soap/v1", "RestauranteFault");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: br.com.restaurante.contratos
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RestauranteFaultType }
     * 
     * @return
     *     the new instance of {@link RestauranteFaultType }
     */
    public RestauranteFaultType createRestauranteFaultType() {
        return new RestauranteFaultType();
    }

    /**
     * Create an instance of {@link CriarMesaRequest }
     * 
     * @return
     *     the new instance of {@link CriarMesaRequest }
     */
    public CriarMesaRequest createCriarMesaRequest() {
        return new CriarMesaRequest();
    }

    /**
     * Create an instance of {@link CriarMesaResponse }
     * 
     * @return
     *     the new instance of {@link CriarMesaResponse }
     */
    public CriarMesaResponse createCriarMesaResponse() {
        return new CriarMesaResponse();
    }

    /**
     * Create an instance of {@link MesaDto }
     * 
     * @return
     *     the new instance of {@link MesaDto }
     */
    public MesaDto createMesaDto() {
        return new MesaDto();
    }

    /**
     * Create an instance of {@link ConsultarMesaRequest }
     * 
     * @return
     *     the new instance of {@link ConsultarMesaRequest }
     */
    public ConsultarMesaRequest createConsultarMesaRequest() {
        return new ConsultarMesaRequest();
    }

    /**
     * Create an instance of {@link ConsultarMesaResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarMesaResponse }
     */
    public ConsultarMesaResponse createConsultarMesaResponse() {
        return new ConsultarMesaResponse();
    }

    /**
     * Create an instance of {@link ListarMesasRequest }
     * 
     * @return
     *     the new instance of {@link ListarMesasRequest }
     */
    public ListarMesasRequest createListarMesasRequest() {
        return new ListarMesasRequest();
    }

    /**
     * Create an instance of {@link ListarMesasResponse }
     * 
     * @return
     *     the new instance of {@link ListarMesasResponse }
     */
    public ListarMesasResponse createListarMesasResponse() {
        return new ListarMesasResponse();
    }

    /**
     * Create an instance of {@link AtualizarMesaRequest }
     * 
     * @return
     *     the new instance of {@link AtualizarMesaRequest }
     */
    public AtualizarMesaRequest createAtualizarMesaRequest() {
        return new AtualizarMesaRequest();
    }

    /**
     * Create an instance of {@link AtualizarMesaResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarMesaResponse }
     */
    public AtualizarMesaResponse createAtualizarMesaResponse() {
        return new AtualizarMesaResponse();
    }

    /**
     * Create an instance of {@link ExcluirMesaRequest }
     * 
     * @return
     *     the new instance of {@link ExcluirMesaRequest }
     */
    public ExcluirMesaRequest createExcluirMesaRequest() {
        return new ExcluirMesaRequest();
    }

    /**
     * Create an instance of {@link ExcluirMesaResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirMesaResponse }
     */
    public ExcluirMesaResponse createExcluirMesaResponse() {
        return new ExcluirMesaResponse();
    }

    /**
     * Create an instance of {@link CriarCategoriaRequest }
     * 
     * @return
     *     the new instance of {@link CriarCategoriaRequest }
     */
    public CriarCategoriaRequest createCriarCategoriaRequest() {
        return new CriarCategoriaRequest();
    }

    /**
     * Create an instance of {@link CriarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link CriarCategoriaResponse }
     */
    public CriarCategoriaResponse createCriarCategoriaResponse() {
        return new CriarCategoriaResponse();
    }

    /**
     * Create an instance of {@link CategoriaDto }
     * 
     * @return
     *     the new instance of {@link CategoriaDto }
     */
    public CategoriaDto createCategoriaDto() {
        return new CategoriaDto();
    }

    /**
     * Create an instance of {@link ConsultarCategoriaRequest }
     * 
     * @return
     *     the new instance of {@link ConsultarCategoriaRequest }
     */
    public ConsultarCategoriaRequest createConsultarCategoriaRequest() {
        return new ConsultarCategoriaRequest();
    }

    /**
     * Create an instance of {@link ConsultarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarCategoriaResponse }
     */
    public ConsultarCategoriaResponse createConsultarCategoriaResponse() {
        return new ConsultarCategoriaResponse();
    }

    /**
     * Create an instance of {@link ListarCategoriasRequest }
     * 
     * @return
     *     the new instance of {@link ListarCategoriasRequest }
     */
    public ListarCategoriasRequest createListarCategoriasRequest() {
        return new ListarCategoriasRequest();
    }

    /**
     * Create an instance of {@link ListarCategoriasResponse }
     * 
     * @return
     *     the new instance of {@link ListarCategoriasResponse }
     */
    public ListarCategoriasResponse createListarCategoriasResponse() {
        return new ListarCategoriasResponse();
    }

    /**
     * Create an instance of {@link AtualizarCategoriaRequest }
     * 
     * @return
     *     the new instance of {@link AtualizarCategoriaRequest }
     */
    public AtualizarCategoriaRequest createAtualizarCategoriaRequest() {
        return new AtualizarCategoriaRequest();
    }

    /**
     * Create an instance of {@link AtualizarCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarCategoriaResponse }
     */
    public AtualizarCategoriaResponse createAtualizarCategoriaResponse() {
        return new AtualizarCategoriaResponse();
    }

    /**
     * Create an instance of {@link ExcluirCategoriaRequest }
     * 
     * @return
     *     the new instance of {@link ExcluirCategoriaRequest }
     */
    public ExcluirCategoriaRequest createExcluirCategoriaRequest() {
        return new ExcluirCategoriaRequest();
    }

    /**
     * Create an instance of {@link ExcluirCategoriaResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirCategoriaResponse }
     */
    public ExcluirCategoriaResponse createExcluirCategoriaResponse() {
        return new ExcluirCategoriaResponse();
    }

    /**
     * Create an instance of {@link CriarProdutoRequest }
     * 
     * @return
     *     the new instance of {@link CriarProdutoRequest }
     */
    public CriarProdutoRequest createCriarProdutoRequest() {
        return new CriarProdutoRequest();
    }

    /**
     * Create an instance of {@link CriarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link CriarProdutoResponse }
     */
    public CriarProdutoResponse createCriarProdutoResponse() {
        return new CriarProdutoResponse();
    }

    /**
     * Create an instance of {@link ProdutoDto }
     * 
     * @return
     *     the new instance of {@link ProdutoDto }
     */
    public ProdutoDto createProdutoDto() {
        return new ProdutoDto();
    }

    /**
     * Create an instance of {@link ConsultarProdutoRequest }
     * 
     * @return
     *     the new instance of {@link ConsultarProdutoRequest }
     */
    public ConsultarProdutoRequest createConsultarProdutoRequest() {
        return new ConsultarProdutoRequest();
    }

    /**
     * Create an instance of {@link ConsultarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarProdutoResponse }
     */
    public ConsultarProdutoResponse createConsultarProdutoResponse() {
        return new ConsultarProdutoResponse();
    }

    /**
     * Create an instance of {@link ListarProdutosRequest }
     * 
     * @return
     *     the new instance of {@link ListarProdutosRequest }
     */
    public ListarProdutosRequest createListarProdutosRequest() {
        return new ListarProdutosRequest();
    }

    /**
     * Create an instance of {@link ListarProdutosResponse }
     * 
     * @return
     *     the new instance of {@link ListarProdutosResponse }
     */
    public ListarProdutosResponse createListarProdutosResponse() {
        return new ListarProdutosResponse();
    }

    /**
     * Create an instance of {@link AtualizarProdutoRequest }
     * 
     * @return
     *     the new instance of {@link AtualizarProdutoRequest }
     */
    public AtualizarProdutoRequest createAtualizarProdutoRequest() {
        return new AtualizarProdutoRequest();
    }

    /**
     * Create an instance of {@link AtualizarProdutoResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarProdutoResponse }
     */
    public AtualizarProdutoResponse createAtualizarProdutoResponse() {
        return new AtualizarProdutoResponse();
    }

    /**
     * Create an instance of {@link ExcluirProdutoRequest }
     * 
     * @return
     *     the new instance of {@link ExcluirProdutoRequest }
     */
    public ExcluirProdutoRequest createExcluirProdutoRequest() {
        return new ExcluirProdutoRequest();
    }

    /**
     * Create an instance of {@link ExcluirProdutoResponse }
     * 
     * @return
     *     the new instance of {@link ExcluirProdutoResponse }
     */
    public ExcluirProdutoResponse createExcluirProdutoResponse() {
        return new ExcluirProdutoResponse();
    }

    /**
     * Create an instance of {@link AbrirPedidoRequest }
     * 
     * @return
     *     the new instance of {@link AbrirPedidoRequest }
     */
    public AbrirPedidoRequest createAbrirPedidoRequest() {
        return new AbrirPedidoRequest();
    }

    /**
     * Create an instance of {@link AbrirPedidoResponse }
     * 
     * @return
     *     the new instance of {@link AbrirPedidoResponse }
     */
    public AbrirPedidoResponse createAbrirPedidoResponse() {
        return new AbrirPedidoResponse();
    }

    /**
     * Create an instance of {@link PedidoDto }
     * 
     * @return
     *     the new instance of {@link PedidoDto }
     */
    public PedidoDto createPedidoDto() {
        return new PedidoDto();
    }

    /**
     * Create an instance of {@link ConsultarPedidoRequest }
     * 
     * @return
     *     the new instance of {@link ConsultarPedidoRequest }
     */
    public ConsultarPedidoRequest createConsultarPedidoRequest() {
        return new ConsultarPedidoRequest();
    }

    /**
     * Create an instance of {@link ConsultarPedidoResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarPedidoResponse }
     */
    public ConsultarPedidoResponse createConsultarPedidoResponse() {
        return new ConsultarPedidoResponse();
    }

    /**
     * Create an instance of {@link ListarPedidosRequest }
     * 
     * @return
     *     the new instance of {@link ListarPedidosRequest }
     */
    public ListarPedidosRequest createListarPedidosRequest() {
        return new ListarPedidosRequest();
    }

    /**
     * Create an instance of {@link ListarPedidosResponse }
     * 
     * @return
     *     the new instance of {@link ListarPedidosResponse }
     */
    public ListarPedidosResponse createListarPedidosResponse() {
        return new ListarPedidosResponse();
    }

    /**
     * Create an instance of {@link ListarPedidosPorMesaRequest }
     * 
     * @return
     *     the new instance of {@link ListarPedidosPorMesaRequest }
     */
    public ListarPedidosPorMesaRequest createListarPedidosPorMesaRequest() {
        return new ListarPedidosPorMesaRequest();
    }

    /**
     * Create an instance of {@link ListarPedidosPorMesaResponse }
     * 
     * @return
     *     the new instance of {@link ListarPedidosPorMesaResponse }
     */
    public ListarPedidosPorMesaResponse createListarPedidosPorMesaResponse() {
        return new ListarPedidosPorMesaResponse();
    }

    /**
     * Create an instance of {@link AdicionarItemRequest }
     * 
     * @return
     *     the new instance of {@link AdicionarItemRequest }
     */
    public AdicionarItemRequest createAdicionarItemRequest() {
        return new AdicionarItemRequest();
    }

    /**
     * Create an instance of {@link AdicionarItemResponse }
     * 
     * @return
     *     the new instance of {@link AdicionarItemResponse }
     */
    public AdicionarItemResponse createAdicionarItemResponse() {
        return new AdicionarItemResponse();
    }

    /**
     * Create an instance of {@link AtualizarQuantidadeItemRequest }
     * 
     * @return
     *     the new instance of {@link AtualizarQuantidadeItemRequest }
     */
    public AtualizarQuantidadeItemRequest createAtualizarQuantidadeItemRequest() {
        return new AtualizarQuantidadeItemRequest();
    }

    /**
     * Create an instance of {@link AtualizarQuantidadeItemResponse }
     * 
     * @return
     *     the new instance of {@link AtualizarQuantidadeItemResponse }
     */
    public AtualizarQuantidadeItemResponse createAtualizarQuantidadeItemResponse() {
        return new AtualizarQuantidadeItemResponse();
    }

    /**
     * Create an instance of {@link RemoverItemRequest }
     * 
     * @return
     *     the new instance of {@link RemoverItemRequest }
     */
    public RemoverItemRequest createRemoverItemRequest() {
        return new RemoverItemRequest();
    }

    /**
     * Create an instance of {@link RemoverItemResponse }
     * 
     * @return
     *     the new instance of {@link RemoverItemResponse }
     */
    public RemoverItemResponse createRemoverItemResponse() {
        return new RemoverItemResponse();
    }

    /**
     * Create an instance of {@link FecharPedidoRequest }
     * 
     * @return
     *     the new instance of {@link FecharPedidoRequest }
     */
    public FecharPedidoRequest createFecharPedidoRequest() {
        return new FecharPedidoRequest();
    }

    /**
     * Create an instance of {@link FecharPedidoResponse }
     * 
     * @return
     *     the new instance of {@link FecharPedidoResponse }
     */
    public FecharPedidoResponse createFecharPedidoResponse() {
        return new FecharPedidoResponse();
    }

    /**
     * Create an instance of {@link CancelarPedidoRequest }
     * 
     * @return
     *     the new instance of {@link CancelarPedidoRequest }
     */
    public CancelarPedidoRequest createCancelarPedidoRequest() {
        return new CancelarPedidoRequest();
    }

    /**
     * Create an instance of {@link CancelarPedidoResponse }
     * 
     * @return
     *     the new instance of {@link CancelarPedidoResponse }
     */
    public CancelarPedidoResponse createCancelarPedidoResponse() {
        return new CancelarPedidoResponse();
    }

    /**
     * Create an instance of {@link ItemPedidoDto }
     * 
     * @return
     *     the new instance of {@link ItemPedidoDto }
     */
    public ItemPedidoDto createItemPedidoDto() {
        return new ItemPedidoDto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RestauranteFaultType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RestauranteFaultType }{@code >}
     */
    @XmlElementDecl(namespace = "http://restaurante.com.br/soap/v1", name = "RestauranteFault")
    public JAXBElement<RestauranteFaultType> createRestauranteFault(RestauranteFaultType value) {
        return new JAXBElement<>(_RestauranteFault_QNAME, RestauranteFaultType.class, null, value);
    }

}
