package org.example.ss10_01.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ss10_01.dto.CartItemDTO;
import org.example.ss10_01.entity.CartItem;
import org.example.ss10_01.service.CartItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
@RequiredArgsConstructor
public class CartItemController {

    private final CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartItemDTO dto) {
        log.info("Nhan request them san pham vao gio hang - userId: {}, productId: {}, quantity: {}", dto.getUserId(), dto.getProductId(), dto.getQuantity());
        CartItem result = cartItemService.addToCart(dto);
        log.info("Them san pham vao gio hang thanh cong");
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUserId(@PathVariable String userId) {
        log.info("Nhan request lay gio hang cua userId: {}", userId);
        List<CartItem> items = cartItemService.getCartByUserId(userId);
        return ResponseEntity.ok(items);
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getAll() {
        log.info("Nhan request lay toan bo cart items");
        return ResponseEntity.ok(cartItemService.getAll());
    }

    @GetMapping("/item/{id}")
    public ResponseEntity<CartItem> getById(@PathVariable Long id) {
        log.info("Nhan request lay cart item theo id: {}", id);
        return cartItemService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/item/{id}")
    public ResponseEntity<CartItem> update(@PathVariable Long id, @Valid @RequestBody CartItemDTO dto) {
        log.info("Nhan request cap nhat cart item id: {}", id);
        CartItem result = cartItemService.update(id, dto);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/item/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Nhan request xoa cart item id: {}", id);
        cartItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
