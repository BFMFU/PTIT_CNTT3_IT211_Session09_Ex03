package app.product.ex03.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service class for inventory management.
 * Uses @Slf4j annotation for automatic Logger injection (DRY principle).
 * All logging uses parameterized format to optimize performance.
 */
@Slf4j
@Service
public class InventoryService {

    /**
     * Updates the stock for a product.
     * Uses parameterized logging instead of string concatenation
     * to avoid unnecessary string building when log level is not enabled.
     *
     * @param productId the product identifier
     * @param qty       the quantity to update
     */
    public void updateStock(String productId, int qty) {
        // ✅ CORRECT: Parameterized logging - efficient and follows DRY principle
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);

        // TODO: Add actual inventory update logic here
    }

    /**
     * Example method showing various logging levels with parameterized format.
     */
    public void demonstrateLogging(String userId, String action, long duration) {
        // DEBUG level: Detailed information, only shown in debug mode
        log.debug("Thực hiện hành động: {} bởi user: {} trong {}ms", action, userId, duration);

        // INFO level: General information
        log.info("Hành động {} hoàn tất cho user: {}", action, userId);

        // WARN level: Warning with parameters
        if (duration > 5000) {
            log.warn("Hành động {} tốn quá lâu: {}ms cho user: {}", action, duration, userId);
        }
    }
}

