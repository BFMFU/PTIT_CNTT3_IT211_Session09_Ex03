package app.product.ex03.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(SpringExtension.class)
@SpringBootTest
public class InventoryServiceTests {

    @InjectMocks
    private InventoryService inventoryService;


    @Test
    public void testUpdateStock_Success() {
        assertDoesNotThrow(() -> {
            inventoryService.updateStock("PROD001", 100);
        });
    }
    @Test
    public void testUpdateStock_MultipleProducts() {
        String[] productIds = {"P001", "P002", "P003"};
        int[] quantities = {10, 20, 30};

        for (int i = 0; i < productIds.length; i++) {
            int finalI = i;
            assertDoesNotThrow(() -> {
                inventoryService.updateStock(productIds[finalI], quantities[finalI]);
            });
        }
    }

    @Test
    public void testDemonstrateLogging_Success() {
        assertDoesNotThrow(() -> {
            inventoryService.demonstrateLogging("USER123", "UPDATE_STOCK", 2500);
        });
    }


    @Test
    public void testDemonstrateLogging_SlowOperation() {
        assertDoesNotThrow(() -> {
            inventoryService.demonstrateLogging("USER456", "EXPORT_DATA", 6000);
        });
    }
}

