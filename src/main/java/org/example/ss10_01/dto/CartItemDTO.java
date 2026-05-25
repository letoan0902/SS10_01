package org.example.ss10_01.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {
    @NotBlank(message = "userId khong duoc de trong")
    private String userId;

    @NotBlank(message = "productId khong duoc de trong")
    private String productId;

    @NotNull(message = "quantity khong duoc null")
    @Min(value = 1, message = "quantity phai lon hon hoac bang 1")
    private Integer quantity;
}
