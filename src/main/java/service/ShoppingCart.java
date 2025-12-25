package service;

import model.Food;

public class ShoppingCart {
    private Food[] foods;
    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    //выведи на экран общую сумму товаров без скидки
    public double getTotalPrice() {
        double sum = 0;
        for (Food food : foods) {
            sum += food.getAmount() * food.getPrice();
        }
        return sum;
    }

    //выведи на экран общую сумму товаров со скидкой
    public double getTotalPriceWithDiscount() {
        double sum = 0;
        for (Food food : foods) {
            double price = food.getAmount() * food.getPrice();
            double discount = food.getDiscount();
            price -= price * discount / 100;
            sum += price;
        }
        return sum;
    }

    //выведи на экран сумму всех вегетарианских продуктов без скидки
    public double getVegetarianTotalPrice() {
        double sum = 0;
        for (Food food : foods) {
            if (food.isVegetarian()) {
                sum += (food.getAmount() * food.getPrice());
            }
        }
        return sum;
    }
}
