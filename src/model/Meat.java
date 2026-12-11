package model;

public class Meat extends Food { //Наследник  класса Food

public Meat(int amount, double price) { //Конструктор принимает два входных параметра
    super(amount, price); // — количество и цену продуктов.
    this.isVegetarian = false; //  И устанавливает для флага isVegetarian правильное значение.
  }
    @Override
    public double getDiscount() {
        return 0;
    }
}
