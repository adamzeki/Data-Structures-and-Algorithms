import java.util.*;
public class Node {
    public String name;
    public int amountNeeded;
    public HashMap<String, Node> subingredients;
    public Node(String name){
        this.name = name;
        subingredients = new HashMap<>();
        amountNeeded = 0;
    }
    public void addIngredient(String ingName){
        if(!subingredients.containsKey(ingName)){
            subingredients.put(ingName, new Node(ingName));
        }
    }
    public void addIngredient(Node ingredient){
        if(!subingredients.containsKey(ingredient.name)){
            subingredients.put(ingredient.name, ingredient);
        }
    }
    public void addProduct(Node product){
        product.addIngredient(this);
    }
    public void calculate(int amount, HashMap<String, HashMap<String, Integer>> recipes){
        if(!recipes.containsKey(name)){
            amountNeeded += amount;
        }
        else{
            for(String ingredient : recipes.get(name).keySet()){
                subingredients.get(ingredient).calculate(amount * recipes.get(name).get(ingredient), recipes);
            }
        }
    }
}
