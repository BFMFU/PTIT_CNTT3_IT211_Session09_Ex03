package app.product.ex03.controller;

import app.product.ex03.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;


    @PutMapping("/{productId}")
    public ResponseEntity<String> updateStock(
            @PathVariable String productId,
            @RequestParam int qty) {

        log.info("Nhận yêu cầu cập nhật kho: productId={}, qty={}", productId, qty);

        try {
            inventoryService.updateStock(productId, qty);
            log.info("Cập nhật kho thành công cho SP: {}", productId);
            return ResponseEntity.ok("Cập nhật kho thành công");
        } catch (Exception ex) {
            log.error("Lỗi khi cập nhật kho cho SP: {}, nguyên nhân: {}", productId, ex.getMessage(), ex);
            return ResponseEntity.badRequest().body("Cập nhật kho thất bại");
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        log.debug("Health check được gọi");
        return ResponseEntity.ok("OK");
    }
}

