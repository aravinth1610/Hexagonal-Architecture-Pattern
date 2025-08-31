package org.order.adapter.outgoing.persistence.reposistory.adapter;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.order.adapter.outgoing.persistence.entity.OrderEntity;
import org.order.adapter.outgoing.persistence.reposistory.OrderReposistory;
import org.order.domain.port.outcoming.persistence.OrderReposistoryPort;

import java.util.List;

@AllArgsConstructor
public class OrderReposistoryAdapter implements OrderReposistoryPort {

    private final OrderReposistory orderReposistory;

    @Override
    public OrderEntity save(OrderEntity orderEntity) {
        return null;
    }

    @Override
    public OrderEntity findById(Integer id) {
        return null;
    }

    @Override
    public List<OrderEntity> findAll() {
        return List.of();
    }

    @Override
    public OrderEntity update(OrderEntity orderEntity) {
        return null;
    }
}
