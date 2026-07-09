package dev.sorokin.orderservice.api;

import dev.sorokin.orderservice.domain.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProcessor orderProcessor;
    private final OrderEntityMapper orderEntityMapper;

    @PostMapping
    public OrderDto create(
            @RequestBody OrderEntity orderItemEntity
    ) {
        log.info("Creating order with id {}", orderItemEntity.getId());
        var saved = orderProcessor.create(orderItemEntity);
        return orderEntityMapper.toOrderDto(saved);
    }

    @GetMapping("/{id}")
    public OrderDto getOne(@PathVariable Long id){
        log.info("Retrieving order with id {}", id);
        var saved = orderProcessor.getOrderOrThrow(id);
        return orderEntityMapper.toOrderDto(saved);
    }

}
