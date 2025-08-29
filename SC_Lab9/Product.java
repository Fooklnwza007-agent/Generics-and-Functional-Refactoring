import java.util.List;

public record Product(String id, String name, String category, double price, int stock) {

    public static List<Product> stream() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'stream'");
    }}
