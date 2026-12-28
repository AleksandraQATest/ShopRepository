import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {

    @Test
    public void shouldRemoveExistingProduct() {
        ShopRepository repository = new ShopRepository();

        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(2, "Хлеб", 50);
        Product product3 = new Product(3, "Яйца", 120);

        repository.add(product1);
        repository.add(product2);
        repository.add(product3);

        repository.removeById(2);

        Product[] expected = {product1, product3};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenProductNotFound() {
        ShopRepository repository = new ShopRepository();

        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(2, "Хлеб", 50);

        repository.add(product1);
        repository.add(product2);

        Assertions.assertThrows(NotFoundException.class, () -> {
            repository.removeById(5);
        });
    }

    @Test
    public void shouldAddProductWithUniqueId() {
        ShopRepository repository = new ShopRepository();

        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(2, "Хлеб", 50);

        repository.add(product1);

        repository.add(product2);

        Product[] expected = {product1, product2};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionWhenProductAlreadyExists() {
        ShopRepository repository = new ShopRepository();

        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(1, "Сыр", 300);

        repository.add(product1);

        Assertions.assertThrows(AlreadyExistsException.class, () -> {
            repository.add(product2);
        });

        Product[] expected = {product1};
        Product[] actual = repository.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
}