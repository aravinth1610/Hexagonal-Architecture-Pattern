package org.order.domain.service;

import org.order.adapter.incoming.web.dto.OrderRequest;
import org.order.adapter.outgoing.persistence.reposistory.OrderReposistory;
import org.order.domain.port.incoming.OrderService;

import java.util.Set;

public class OrderServiceImpl implements OrderService {
    @Override
    public OrderReposistory createOrder(OrderRequest orderRequest) {
        return null;
    }

    @Override
    public OrderReposistory updateOrder(OrderRequest orderRequest) {
        return null;
    }

    @Override
    public Set<OrderReposistory> findAll() {
        return Set.of();
    }

    @Override
    public OrderReposistory findById(Long id) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
