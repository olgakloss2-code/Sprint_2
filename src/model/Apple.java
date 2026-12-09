package model;

public class Apple extends Food { //Наследник  класса Food. Класс Apple — для яблок
    private String colour;//строковое поле colour — цвет яблок

public Apple(int amount, double price, String colour) { //Конструктор принимает три параметра: количество, цену и цвет яблок
    super(amount, price); // — количество и цену.
    this.colour = colour; //цвет яблок
    this.isVegetarian=true;// — и устанавливает флаг isVegetarian
}
    @Override
public double getDiscount() { //Для красных яблок (colour равно "red") скидка должна быть равна 60%:
    if (colour == model.constants.Colour.RED) {
        return model.constants.Discount.RED_APPLE; //соответствующий метод возвращает значение 60.
    }
    else return 0; // или значение по умолчанию
}
}