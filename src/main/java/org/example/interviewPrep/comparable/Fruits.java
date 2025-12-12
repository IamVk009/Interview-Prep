package org.example.interviewPrep.comparable;

public class Fruits implements Comparable<Fruits>{
    private String name;
    private int price;

    public Fruits() {
    }

    public Fruits(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Fruits{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int compareTo(Fruits fruit) {
//        return Integer.compare(this.price, fruit.price);
        return this.name.compareTo(fruit.name);
    }
}
