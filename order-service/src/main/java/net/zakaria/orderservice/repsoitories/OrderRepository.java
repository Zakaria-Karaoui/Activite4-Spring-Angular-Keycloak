package net.zakaria.orderservice.repsoitories;


import net.zakaria.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
