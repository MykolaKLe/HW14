import supmarket.HW14;
import supmarket.HW14Product;
import supmarket.SortirenCriteria;

public class HW14Main {

    public static void main(String[] args) {

        HW14Product p1 = new HW14Product("Apple", 101, 2.50, "kg");
        HW14Product p2 = new HW14Product("Orange", 102, 3.20, "kg");
        HW14Product p3 = new HW14Product("Banana", 103, 1.90, "kg");
        HW14Product p4 = new HW14Product("Tomato", 104, 4.70, "kg");
        HW14Product p5 = new HW14Product("Cucumber", 105, 2.80, "kg");
        HW14Product p6 = new HW14Product("Chicken", 106, 8.50, "kg");
        HW14Product p7 = new HW14Product("Fish", 107, 12.00, "kg");
        HW14Product p8 = new HW14Product("Yogurt", 108, 1.40, "piece");
        HW14Product p9 = new HW14Product("Chocolate", 109, 2.90, "piece");
        HW14Product p10 = new HW14Product("Water", 110, 0.80, "liter");

        HW14 lidl = new HW14("WallMart", "Veit-Stoss-Strasse 20");

        lidl.addProduct(p10, 320);
        lidl.addProduct(p9, 100);
        lidl.addProduct(p8, 30);
        lidl.addProduct(p7, 70);
        lidl.addProduct(p6, 1000);
        lidl.addProduct(p5, 700);
        lidl.addProduct(p4, 100);
        lidl.addProduct(p3, 150);
        lidl.addProduct(p2, 100);
        lidl.addProduct(p1, 80);

        lidl.printProducts();

        HW14Product p11 = new HW14Product("Pizza", 111, 6.90, "piece");
        lidl.addProduct(p11, 20);
        lidl.printProducts();

        HW14Product p12 = new HW14Product("Pizza", 111, 6.90, "piece");
        lidl.addProduct(p12, 25);
        lidl.printProducts();

        System.out.println("Find product with code 111:");
        lidl.findProduct(111);

        System.out.println("Remove 5 pieces from product code 111:");
        lidl.removeProduct(111, 5);
        lidl.printProducts();

        System.out.println("Remove product from stock by code 111:");
        lidl.removeProductFromStock(111);
        lidl.printProducts();

        System.out.println("Reduce price for all products by 10%:");
        lidl.reducePriceForAll(10);
        lidl.printProducts();

        System.out.println("Sort by name reverse:");
        lidl.sortProductsBy(SortirenCriteria.SORT_BY_NAME_REVERSE);
        lidl.printProducts();

        System.out.println("Sort by price:");
        lidl.sortProductsBy(SortirenCriteria.SORT_BY_PRICE);
        lidl.printProducts();

        System.out.println("Sort by code reverse:");
        lidl.sortProductsBy(SortirenCriteria.SORT_BY_CODE_REVERSE);
        lidl.printProducts();

        double total = lidl.totalCost();
        System.out.printf("Total cost = %.2f euro", total);
    }
}