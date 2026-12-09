//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import model.Meat;
import model.Apple;
import model.Food;
import service.ShoppingCart;
import model.constants.Colour;

public class Main {
    public static void main(String[] args) {
        Meat beef = new Meat(5, 100); // создаём объект мяса: 5кг по 100руб./кг
        Apple redApple = new Apple(10, 50, Colour.RED); //Яблоки красные в количестве 10 кг по цене 50 рублей;
        Apple greenApple = new Apple(8, 60, Colour.GREEN);//Яблоки зелёные в количестве 8 кг по цене 60 рублей.

        Food[] products = { beef, redApple, greenApple }; //Создай массив продуктов из этих элементов
        //проинициализируй корзину с помощью созданного массива.
        ShoppingCart cart = new ShoppingCart(products);

        //Посчитай и выведи на экран значения для созданной корзины:
        //общую сумму товаров без скидки,
        //общую сумму товаров со скидкой,
        //сумму всех вегетарианских продуктов без скидки.
        System.out.println("Сумма без скидки: " + cart.getTotalPrice());
        System.out.println("Сумма со скидкой: " + cart.getTotalPriceWithDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " + cart.getVegetarianTotalPrice());
    }
}