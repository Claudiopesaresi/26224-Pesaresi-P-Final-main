package com.pf_cpesarei.cpesaresi.servicios;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pf_cpesarei.cpesaresi.dto.ProductoConCategoria;
import com.pf_cpesarei.cpesaresi.excepciones.ProductoDuplicadoException;
import com.pf_cpesarei.cpesaresi.excepciones.ProductoEnPedidoException;
import com.pf_cpesarei.cpesaresi.excepciones.ProductoNoEncontradoException;
import com.pf_cpesarei.cpesaresi.modelos.Categoria;
import com.pf_cpesarei.cpesaresi.modelos.Producto;
import com.pf_cpesarei.cpesaresi.repositorios.CategoriaRepository;
import com.pf_cpesarei.cpesaresi.repositorios.LineaPedidoRepository;
import com.pf_cpesarei.cpesaresi.repositorios.ProductoRepository;
import com.pf_cpesarei.cpesaresi.utilidades.Validador;

@Service
public class ProductoService {

    // Antes la "base de datos" era una List<Producto> en memoria con un contadorId.
    // Ahora los datos están en MySQL y se accede a ellos con los repositorios;
    // el id lo genera la base (AUTO_INCREMENT).
    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;
    private final LineaPedidoRepository lineaPedidoRepository;

    public ProductoService(ProductoRepository repository,
            CategoriaRepository categoriaRepository,
            LineaPedidoRepository lineaPedidoRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
        this.lineaPedidoRepository = lineaPedidoRepository;
    }

    // OPERACIONES ABM - CRUD ( create ,read , update , delete)

    // Agregar un nuevo producto  (POST /productos)
    public Producto guardar (Producto p) {

        // validamos antes de guardar.

        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());
        Validador.validarCategoria(p.getCategoria());

        // Regla de negocio: no puede haber dos productos con el mismo nombre (409)
        if (repository.existsByNombreIgnoreCase(p.getNombre())) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre " + p.getNombre());
        }

        // id 0 -> save() hace un INSERT y la base asigna el id
        p.setId(0);
        p.setCategoria(obtenerCategoria(p));

        return repository.save(p);

    }

    // Devuelve toda la lista de productos  (GET /productos)
    public List<Producto> listarTodos(){
        return repository.findAll();
    }

    // Busca un producto por id  (GET /productos/{id})
    public Producto obtenerPorId(int id) {
        Optional<Producto> resultado = repository.findById(id);
        if (resultado.isEmpty()) {
            throw new ProductoNoEncontradoException("No se encontro un producto con el id " + id);
        }
        return resultado.get();
    }

    // Actualiza los datos del producto existente  (PUT /productos/{id})
    public Producto actualizar(int id,Producto datos){

        // Si el id no existe, obtenerPorId lanza la excepción y no se modifica nada
        Producto p = obtenerPorId(id);

        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());
        Validador.validarCategoria(datos.getCategoria());

        // El nombre puede repetirse solo si es el del mismo producto
        if (repository.existsByNombreIgnoreCaseAndIdNot(datos.getNombre(), id)) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre " + datos.getNombre());
        }

        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(obtenerCategoria(datos));

        // Como p ya tiene un id existente, save() hace un UPDATE
        return repository.save(p);

    }

    // Elimina un producto por ID  (DELETE /productos/{id})
    public void eliminar(int id){
        // Primero se busca, así un id inexistente responde 404
        Producto p = obtenerPorId(id);

        // Un producto que figura en algún pedido no se puede borrar (409)
        if (lineaPedidoRepository.existsByProductoId(id)) {
            throw new ProductoEnPedidoException(
                    "No se puede eliminar el producto " + id + " porque figura en pedidos.");
        }

        repository.delete(p);
    }

    // GET /productos/categoria/{categoria}
    public List<Producto> listarPorCategoria(String categoria) {
        return repository.findByCategoriaNombre(categoria);
    }

    // Comprueba que la categoría enviada exista en la base y la devuelve completa
    private Categoria obtenerCategoria(Producto p) {
        Validador.validarCategoria(p.getCategoria());
        int idCategoria = p.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoría con id " + idCategoria);
        }
        return resultado.get();
    }

    // GET /productos?nombre=cafe
    public List<Producto> buscarPorNombre(String texto) {
        return repository.findByNombreContainingIgnoreCase(texto);
    }

    // GET /productos/valor-inventario
    public BigDecimal calcularValorInventario() {
        BigDecimal valor = repository.calcularValorInventario();
        if (valor == null) {
            return BigDecimal.ZERO;
        }
        return valor;
    }

    // GET /productos/con-categoria
    public List<ProductoConCategoria> listarConCategoria() {
        return repository.listarConCategoria();
    }

    // Lo usa PedidoService: resta las unidades vendidas y guarda el producto.
    // El stock ya se validó antes, por eso aquí no se vuelve a comprobar.
    public void descontarStock(Producto p, int cantidad) {
        p.setStock(p.getStock() - cantidad);
        repository.save(p);
    }

}
