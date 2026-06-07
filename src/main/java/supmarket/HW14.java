package supmarket;

import java.util.ArrayList;
import java.util.Comparator;

public class HW14 {

    private String name;
    private String address;
    private ArrayList<HW14Product> stock = new ArrayList<>();

    public HW14(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addProduct(HW14Product p, double quantity) {
        if (!stock.contains(p)) {
            p.setQuantity(quantity);
            stock.add(p);
            stock.sort(null);
        } else {
            for (HW14Product pr : stock) {
                if (pr.getCode() == p.getCode()) {
                    pr.setQuantity(pr.getQuantity() + quantity);
                    return;
                }
            }
        }
    }

    public void printProducts() {
        System.out.println("**************************");
        System.out.println("Supermarket: " + name);
        System.out.println("Address: " + address);
        System.out.println("\t\t\tStock:");

        for (HW14Product pr : stock) {
            System.out.println(pr);
        }

        System.out.println("***************************");
    }

    public void findProduct(int code) {
        for (HW14Product pr : stock) {
            if (pr.getCode() == code) {
                System.out.println(pr);
                return;
            }
        }

        System.out.println("Product with code " + code + " not found");
    }

    public void removeProductFromStock(int code) {
        for (int i = 0; i < stock.size(); i++) {
            if (stock.get(i).getCode() == code) {
                stock.remove(i);
                return;
            }
        }

        System.out.println("Product with code " + code + " not found");
    }

    public void reducePriceForAll(double percent) {
        for (HW14Product pr : stock) {
            double price = pr.getPrice();
            double discount = price * percent / 100;
            pr.setPrice(price - discount);
        }
    }

    public double totalCost() {
        double total = 0;

        for (HW14Product pr : stock) {
            total += pr.getPrice() * pr.getQuantity();
        }

        return total;
    }

    public void removeProduct(int code, double quantity) {
        for (HW14Product pr : stock) {
            if (pr.getCode() == code) {
                double q = pr.getQuantity() - quantity;

                if (q < 0) {
                    q = 0;
                }

                pr.setQuantity(q);
                return;
            }
        }

        System.out.println("Product with code " + code + " not found");
    }

    public void sortProductsBy(int criteria) {
        switch (criteria) {
            case SortirenCriteria.SORT_BY_PRICE:
                stock.sort(Comparator.comparingDouble(HW14Product::getPrice));
                break;

            case SortirenCriteria.SORT_BY_PRICE_REVERSE:
                stock.sort(Comparator.comparingDouble(HW14Product::getPrice).reversed());
                break;

            case SortirenCriteria.SORT_BY_NAME:
                stock.sort(Comparator.comparing(HW14Product::getName));
                break;

            case SortirenCriteria.SORT_BY_NAME_REVERSE:
                stock.sort(Comparator.comparing(HW14Product::getName).reversed());
                break;

            case SortirenCriteria.SORT_BY_CODE:
                stock.sort(Comparator.comparingInt(HW14Product::getCode));
                break;

            case SortirenCriteria.SORT_BY_CODE_REVERSE:
                stock.sort(Comparator.comparingInt(HW14Product::getCode).reversed());
                break;

            case SortirenCriteria.SORT_BY_QUANTITY:
                stock.sort(Comparator.comparingDouble(HW14Product::getQuantity));
                break;

            case SortirenCriteria.SORT_BY_QUANTITY_REVERSE:
                stock.sort(Comparator.comparingDouble(HW14Product::getQuantity).reversed());
                break;

            default:
                System.out.println("Wrong sorting criteria: " + criteria);
        }
    }
}