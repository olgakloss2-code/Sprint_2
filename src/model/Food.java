package model;

public abstract class Food implements Discountable { //Класс Food — абстрактный класс с полями
    protected int amount; //amount — количество продукта в килограммах (целое число);
    protected double price; //price — цена за единицу (вещественное число);
    protected boolean isVegetarian; //isVegetarian — флаг, который показывает, вегетарианский ли продукт.

    public Food(int amount, double price) {
        this.amount = amount;
        this.price = price;
     }
public int getAmount() {
    return amount;
}
public double getPrice() {
      return  price;
}
public boolean isVegetarian() {
      return isVegetarian;
}
    @Override
    public abstract double getDiscount();
}
