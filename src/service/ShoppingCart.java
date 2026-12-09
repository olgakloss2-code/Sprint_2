package service;//Пакет service.
import model.Food;
public class ShoppingCart { // класс для корзины — ShoppingCart.

    private Food[] foods;   // поле — массив элементов из объектов типа Food

    public ShoppingCart(Food[] foods) { //конструктор с одним параметром — массивом элементов Food
        this.foods = foods;
    }

    //В классе ShoppingCart реализуй методы для работы с корзиной:
// получить общую сумму товаров в корзине без скидки,
    public double getTotalPrice() {
        double total = 0;
        for (int i = 0; i < foods.length; i++) {
            total += foods[i].getAmount() * foods[i].getPrice();
        }
        return total;
    }

    //получить общую сумму товаров в корзине со скидкой,
    public double getTotalPriceWithDiscount() {
        double totalWithDiscount = 0;
        for (int i = 0; i < foods.length; i++) {
            totalWithDiscount += foods[i].getAmount() * foods[i].getPrice() * (1 - foods[i].getDiscount() / 100);

        }
        return totalWithDiscount;
    }

    //получить общую сумму всех вегетарианских продуктов в корзине без скидки.
    public double getVegetarianTotalPrice() {
        double total = 0;
        for (int i = 0; i < foods.length; i++) {
            if (foods[i].isVegetarian()) {
                total += foods[i].getAmount() * foods[i].getPrice();
            }

        }
        return total;
    }
}
