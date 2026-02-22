package ecommerce;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Database {
    private static Map<String, String> users = new HashMap<>();
    private static List<String> categories = new ArrayList<>();
    private static Map<String, List<DashboardPage.Product>> productsByCategory = new HashMap<>();
    private static Map<String, List<DashboardPage.Order>> ordersByUser = new HashMap<>();
    private static Map<String, List<DashboardPage.Review>> reviewsByProduct = new HashMap<>();

    static {
        initialize();
    }

    public static void initialize() {
        // Admin account
        users.put("admin", "admin123");
    }

    // Authenticate user method
    public static boolean authenticateUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    // User methods
    public static boolean isValidUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public static boolean userExists(String username) {
        return users.containsKey(username);
    }

    public static void addUser(String username, String password) {
        users.put(username, password);
        ordersByUser.put(username, new ArrayList<>());
    }

    public static List<String> getAllUsers() {
        return new ArrayList<>(users.keySet());
    }

    // Category methods
    public static List<String> getCategories() {
        return new ArrayList<>(categories);
    }

    public static void addCategory(String category) {
        if (!categories.contains(category)) {
            categories.add(category);
            productsByCategory.put(category, new ArrayList<>());
        }
    }

    public static void removeCategory(String category) {
        categories.remove(category);
        productsByCategory.remove(category);
    }

    // Product methods
// Product methods
// Product methods
    public static List<DashboardPage.Product> getProducts(String category) {
        List<DashboardPage.Product> originalProducts =
                productsByCategory.getOrDefault(category, new ArrayList<>());

        List<DashboardPage.Product> productsWithReviews = new ArrayList<>();
        DashboardPage dashboardPage = DashboardPage.getInstance();

        for (DashboardPage.Product originalProduct : originalProducts) {
            DashboardPage.Product productCopy = dashboardPage.new Product(
                    originalProduct.getName(),
                    originalProduct.getPrice(),
                    originalProduct.getImageURL()
            );
            productCopy.setQuantity(originalProduct.getQuantity());

            String productKey = getProductKey(productCopy);
            if (reviewsByProduct.containsKey(productKey)) {
                for (DashboardPage.Review review : reviewsByProduct.get(productKey)) {
                    productCopy.addReview(review);
                }
            }

            productsWithReviews.add(productCopy);
        }

        return productsWithReviews;
    }

    public static void addProduct(String category, DashboardPage.Product product) {
        if (productsByCategory.containsKey(category)) {
            productsByCategory.get(category).add(product);
        }
    }

    public static void removeProduct(String category, DashboardPage.Product product) {
        if (productsByCategory.containsKey(category)) {
            productsByCategory.get(category).remove(product);
            reviewsByProduct.remove(getProductKey(product));
        }
    }

    // Review methods
    public static void addReview(DashboardPage.Product product, DashboardPage.Review review) {
        String productKey = getProductKey(product);
        if (!reviewsByProduct.containsKey(productKey)) {
            reviewsByProduct.put(productKey, new ArrayList<>());
        }
        reviewsByProduct.get(productKey).add(review);
    }

    public static List<DashboardPage.Review> getReviews(DashboardPage.Product product) {
        String productKey = getProductKey(product);
        return new ArrayList<>(reviewsByProduct.getOrDefault(productKey, new ArrayList<>()));
    }

    private static String getProductKey(DashboardPage.Product product) {
        return product.getName() + "|" + product.getPrice() + "|" + product.getImageURL();
    }

    public static void saveProductReview(DashboardPage.Product product) {
        String productKey = product.getName() + "|" + product.getPrice() + "|" + product.getImageURL();
        reviewsByProduct.put(productKey, product.getReviews());
    }

    public static List<DashboardPage.Review> getReviewsForProduct(DashboardPage.Product product) {
        String productKey = product.getName() + "|" + product.getPrice() + "|" + product.getImageURL();
        return reviewsByProduct.getOrDefault(productKey, new ArrayList<>());
    }
    
    // Order methods
    public static void addOrder(String username, DashboardPage.Order order) {
        if (ordersByUser.containsKey(username)) {
            ordersByUser.get(username).add(order);
        }
    }

    public static List<DashboardPage.Order> getOrders(String username) {
        return new ArrayList<>(ordersByUser.getOrDefault(username, new ArrayList<>()));
    }
}