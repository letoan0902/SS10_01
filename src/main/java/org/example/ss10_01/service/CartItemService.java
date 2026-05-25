package org.example.ss10_01.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ss10_01.dto.CartItemDTO;
import org.example.ss10_01.entity.CartItem;
import org.example.ss10_01.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    public CartItem addToCart(CartItemDTO dto) {
        log.info("Xu ly them san pham vao gio hang - userId: {}, productId: {}, quantity: {}", dto.getUserId(), dto.getProductId(), dto.getQuantity());

        Optional<CartItem> existingItem = cartItemRepository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId());

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + dto.getQuantity());
            CartItem saved = cartItemRepository.save(item);
            log.info("San pham da ton tai trong gio, cong don so luong. Tong quantity moi: {}", saved.getQuantity());
            return saved;
        }

        CartItem newItem = new CartItem();
        newItem.setUserId(dto.getUserId());
        newItem.setProductId(dto.getProductId());
        newItem.setQuantity(dto.getQuantity());
        CartItem saved = cartItemRepository.save(newItem);
        log.info("Them moi san pham vao gio hang thanh cong. CartItem id: {}", saved.getId());
        return saved;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lay danh sach gio hang cua userId: {}", userId);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        log.info("Tim thay {} san pham trong gio hang cua userId: {}", items.size(), userId);
        return items;
    }

    public List<CartItem> getAll() {
        log.info("Lay toan bo cart items");
        return cartItemRepository.findAll();
    }

    public Optional<CartItem> getById(Long id) {
        log.info("Lay cart item theo id: {}", id);
        return cartItemRepository.findById(id);
    }

    public CartItem update(Long id, CartItemDTO dto) {
        log.info("Cap nhat cart item id: {}", id);
        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Khong tim thay cart item voi id: {}", id);
                    return new RuntimeException("Khong tim thay cart item voi id: " + id);
                });
        item.setUserId(dto.getUserId());
        item.setProductId(dto.getProductId());
        item.setQuantity(dto.getQuantity());
        CartItem saved = cartItemRepository.save(item);
        log.info("Cap nhat cart item thanh cong. id: {}", saved.getId());
        return saved;
    }

    public void delete(Long id) {
        log.info("Xoa cart item id: {}", id);
        if (!cartItemRepository.existsById(id)) {
            log.warn("Khong tim thay cart item de xoa voi id: {}", id);
            throw new RuntimeException("Khong tim thay cart item voi id: " + id);
        }
        cartItemRepository.deleteById(id);
        log.info("Xoa cart item thanh cong. id: {}", id);
    }
}
