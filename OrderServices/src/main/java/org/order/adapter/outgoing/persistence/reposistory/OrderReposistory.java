package org.order.adapter.outgoing.persistence.reposistory;

import org.order.adapter.outgoing.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderReposistory extends JpaRepository<OrderEntity, Integer> {
}
