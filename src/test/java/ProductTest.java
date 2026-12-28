import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductTest {

    @Test
    public void shouldGetProductData() {
        Product product = new Product(1, "Молоко", 100);

        Assertions.assertEquals(1, product.getId());
        Assertions.assertEquals("Молоко", product.getTitle());
        Assertions.assertEquals(100, product.getPrice());
    }

    @Test
    public void shouldChangeTitle() {
        Product product = new Product(1, "Молоко", 100);

        product.setTitle("Сыр");

        Assertions.assertEquals("Сыр", product.getTitle());
    }

    @Test
    public void shouldChangePrice() {
        Product product = new Product(1, "Молоко", 100);

        product.setPrice(150);

        Assertions.assertEquals(150, product.getPrice());
    }

    @Test
    public void shouldBeEqualToItself() {
        Product product = new Product(1, "Молоко", 100);

        Assertions.assertTrue(product.equals(product));
    }

    @Test
    public void shouldBeEqualWithSameData() {
        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(1, "Молоко", 100);

        Assertions.assertEquals(product1, product2);
    }

    @Test
    public void shouldNotBeEqualWithDifferentId() {
        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(2, "Молоко", 100);

        Assertions.assertNotEquals(product1, product2);
    }

    @Test
    public void shouldNotBeEqualWithDifferentTitle() {
        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(1, "Сыр", 100);

        Assertions.assertNotEquals(product1, product2);
    }

    @Test
    public void shouldNotBeEqualWithDifferentPrice() {
        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(1, "Молоко", 150);

        Assertions.assertNotEquals(product1, product2);
    }

    @Test
    public void shouldNotBeEqualToNull() {
        Product product = new Product(1, "Молоко", 100);

        Assertions.assertFalse(product.equals(null));
    }

    @Test
    public void shouldNotBeEqualToDifferentClass() {
        Product product = new Product(1, "Молоко", 100);

        Assertions.assertFalse(product.equals("Молоко"));
    }

    @Test
    public void shouldHaveSameHashCodeForEqualProducts() {
        Product product1 = new Product(1, "Молоко", 100);
        Product product2 = new Product(1, "Молоко", 100);

        Assertions.assertEquals(product1.hashCode(), product2.hashCode());
    }
}