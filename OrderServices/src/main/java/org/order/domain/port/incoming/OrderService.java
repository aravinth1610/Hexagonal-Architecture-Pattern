package org.order.domain.port.incoming;

import org.order.adapter.incoming.web.dto.OrderRequest;
import org.order.adapter.outgoing.persistence.reposistory.OrderReposistory;

import java.util.Set;

public interface OrderService {

    public OrderReposistory createOrder(OrderRequest orderRequest);

    public OrderReposistory updateOrder(OrderRequest orderRequest);

    public Set<OrderReposistory> findAll();

    public OrderReposistory findById(Long id);

    public void delete(Long id);

}
