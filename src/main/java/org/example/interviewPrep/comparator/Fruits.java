package org.example.interviewPrep.comparator;

public class Fruits implements Comparable<Fruits>{
    private String fruitName;
    private int price;

    public Fruits(String fruitName, int price) {
        this.fruitName = fruitName;
        this.price = price;
    }

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Fruits{" +
                "fruitName='" + fruitName + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public int compareTo(Fruits o) {
        return Integer.compare(this.price, o.price);
    }
}
