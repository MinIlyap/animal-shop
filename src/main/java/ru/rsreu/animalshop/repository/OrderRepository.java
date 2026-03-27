package ru.rsreu.animalshop.repository;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.rsreu.animalshop.entity.Order;
import ru.rsreu.animalshop.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<List<Order>> findByUser_Id(Long userId);

    Page<Order> findByUser(User currentUser, Pageable pageable);
}
