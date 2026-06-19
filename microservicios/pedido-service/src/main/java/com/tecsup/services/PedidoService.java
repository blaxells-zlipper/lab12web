package com.tecsup.services;

import com.tecsup.client.ClienteClient;
import com.tecsup.client.ProductoClient;
import com.tecsup.dto.PedidoResponseDTO;
import com.tecsup.model.EstadoPedido;
import com.tecsup.model.Pedido;
import com.tecsup.repository.PedidoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final ClienteClient clienteClient;
    private final ProductoClient productoClient;

    public PedidoService(PedidoRepository repo, ClienteClient clienteClient, ProductoClient productoClient) {
        this.repo = repo;
        this.clienteClient = clienteClient;
        this.productoClient = productoClient;
    }

    public List<Pedido> listar() {
        return repo.findAll();
    }

    public Pedido guardar(Pedido pedido) {
        if (pedido.getEstado() == null) {
            pedido.setEstado(EstadoPedido.PENDIENTE);
        }
        return repo.save(pedido);
    }

    public Pedido obtenerSimple(Long id) {
        return repo.findById(id).orElse(null);
    }

    public PedidoResponseDTO obtenerCompleto(Long id) {
        Pedido pedido = obtenerSimple(id);
        if (pedido == null) {
            return null;
        }

        PedidoResponseDTO response = new PedidoResponseDTO();
        response.setId(pedido.getId());
        response.setCantidad(pedido.getCantidad());
        response.setEstado(pedido.getEstado());
        response.setCliente(clienteClient.obtenerCliente(pedido.getClienteId()));
        response.setProducto(productoClient.obtenerProducto(pedido.getProductoId()));
        return response;
    }

    public Pedido actualizarEstado(Long id, EstadoPedido estado) {
        Pedido pedido = obtenerSimple(id);
        if (pedido == null) {
            return null;
        }
        pedido.setEstado(estado);
        return repo.save(pedido);
    }
}
