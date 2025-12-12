package com.ark.nimonscooked.Game.Order;

import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.UI.OrderUI;
import com.ark.nimonscooked.Updatable;

public class Order implements Updatable {
    Recipe recipe;
    final int orderNumber, reward, penalty;
    final long time;
    final OrderManager manager;
    final OrderUI orderUI;

    public Order(OrderManager manager, Recipe recipe, int orderNumber, int reward, int penalty, long time){
        this.manager = manager;
        this.recipe = recipe;
        this.orderNumber = orderNumber;
        this.reward = reward;
        this.penalty = penalty;
        this.time = time;
        orderUI = new OrderUI(this);
        manager.round.addUIElement(orderUI);
    }
    public Recipe getRecipe(){
        return recipe;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Order order){
            System.out.println(this.recipe+" : "+ order.recipe);
            System.out.println(this.orderNumber+" : "+ order.orderNumber);
            return order.recipe == this.recipe && order.orderNumber == this.orderNumber;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Order{" +
                "recipe=" + recipe +
                ", orderNumber=" + orderNumber +
                ", time=" + time +
                '}';
    }

    double currentTimer;
    @Override
    public void update(double dt) {
        currentTimer += dt;
        if(currentTimer >= time){
            fail();
        }
    }

    public void fail(){
        manager.removeOrder(this);
        manager.round.getScoreManager().addScore(-penalty);
        manager.round.removeUIElement(orderUI);
    }
    public void success(){
        manager.removeOrder(this);
        manager.round.getScoreManager().addScore(reward);
        manager.round.removeUIElement(orderUI);
        NimonsCooked.unregisterUpdate(this);
    }
}
