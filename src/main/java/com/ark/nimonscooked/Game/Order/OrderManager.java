package com.ark.nimonscooked.Game.Order;

import com.ark.nimonscooked.Game.Manager;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.Dish;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Startable;
import com.ark.nimonscooked.Updatable;
import com.ark.nimonscooked.World.Maps.Map;
import com.ark.nimonscooked.World.WorldManager;

import java.util.*;

public class OrderManager implements Updatable, Manager, Startable {
    Round round;
    final double DELAY = 20;
    final int MAX_ORDER = 5;
    List<Order> activeOrders = new ArrayList<>();
    final int MAX_FAIL = 5;

    public OrderManager(Round round){
        this.round = round;
        NimonsCooked.registerUpdate(this);
        NimonsCooked.registerStart(this);
    }

    private Recipe getRandomRecipe(){
        if(RoundManager.getActiveRound().getWorldManager().getCurrentWorld() instanceof Map map){
            List<Recipe> recipes = Arrays.stream(map.getAllowedRecipes()).toList();
            return recipes.get(new Random().nextInt(recipes.size()));
        }else{
            System.out.println("Map is null");
        }
        return null;
    }

    double deltaTime;
    int count;
    final int DEFAULT_REWARD = 120;
    final int DEFAULT_PENALTY = 120;
    final int DEFAULT_TIME = 60;
    @Override
    public void update(double dt) {
        if(RoundManager.getActiveRound().getWorldManager().getCurrentWorld()!=null);
        deltaTime += dt;
        if(deltaTime > DELAY && activeOrders.size() < MAX_ORDER){
            deltaTime = 0;
            addRandomOrder();
            count++;
        }
    }

    private void addRandomOrder(){
        addOrder(new Order(this, getRandomRecipe(), count, DEFAULT_REWARD, DEFAULT_PENALTY, DEFAULT_TIME));
    }

    private void addOrder(Order order){
        NimonsCooked.registerUpdate(order);
        activeOrders.add(order);
        System.out.println("New Order! "+order);
    }

    public void removeOrder(Order order){
        NimonsCooked.unregisterUpdate(order);
        activeOrders.remove(order);
    }

    int failCount = 0;
    int failConsec = 0;
    int successCount = 0;
    public void onSuccess(){
        failConsec = 0;
        successCount++;
    }
    public void onFail(){
        failCount++;
        failConsec++;
        if(failConsec > MAX_FAIL){
            NimonsCooked.getInstance().finishGame(false);
        }
    }

    public void finishDish(Dish dish){
        List<Ingredient> ingredients = dish.getContents();
        for(Order order: activeOrders){
            if(order.getRecipe().hasSameIngredients(ingredients)){
                System.out.println("Order found! finishing");
                order.success();
                break;
            }
        }
    }

    @Override
    public void reset(){
        count = 0;
        failCount = 0;
    }

    @Override
    public void start() {
        addRandomOrder();
    }

    public int getFailCount() {
        return failCount;
    }

    public int getSuccessCount() {
        return successCount;
    }
}
