package org.order.domain.port.outcoming.persistence;

import org.aspectj.weaver.ast.Or;
import org.order.adapter.outgoing.persistence.entity.OrderEntity;

import java.util.List;

public interface OrderReposistoryPort {

    OrderEntity save(OrderEntity orderEntity);

    OrderEntity findById(Integer id);

    List<OrderEntity> findAll();

    OrderEntity update(OrderEntity orderEntity);


}
