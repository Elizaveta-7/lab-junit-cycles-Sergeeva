import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WarehouseTest {

    private Warehouse warehouse;

    @BeforeEach
    void setUp() {
        warehouse = new Warehouse("Ноутбуки", 10);
        System.out.println("Создан новый склад. Количество товара: 10");
    }

    @Test
    @DisplayName("Проверка начального количества товара")
    void testInitialQuantity() {
        assertEquals(10, warehouse.getQuantity());
        System.out.println("Тест выполнен успешно");
    }
}