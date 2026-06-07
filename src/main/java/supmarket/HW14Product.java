package supmarket;

import java.util.Objects;

public class HW14Product implements Comparable<HW14Product> {

    private String name;
    private int code;
    private String unit;
    private double price;
    private double quantity;

    public HW14Product(String name, int code, double price, String unit) {
        this.name = name;
        this.code = code;
        this.price = price;
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "Name: " + name
                + " Code: " + code
                + " Price: " + price
                + " Unit: " + unit
                + "\nQuantity: " + quantity;
    }

    @Override
    public int compareTo(HW14Product other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        HW14Product other = (HW14Product) obj;
        return this.code == other.code;
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    public String getName() {
        return name;
    }

    public int getCode() {
        return code;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrice() {
        return price;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}