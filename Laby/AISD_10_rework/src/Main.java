import java.util.*;
public class Main {
    public static void main(String[] args) {
        HashMap<String, HashMap<String, Integer>> recipes = new HashMap<>();
        HashMap<String, Node> nodes = new HashMap<>();

        HashMap<String, Integer> nalesniki = new HashMap<>();
        nalesniki.put("ciasto nalesnikowe", 5);
        nalesniki.put("jablka z cynamonem", 2);
        recipes.put("nalesniki", nalesniki);

        HashMap<String, Integer> ciastoNalesnikowe = new HashMap<>();
        ciastoNalesnikowe.put("jajka", 2);
        ciastoNalesnikowe.put("mleko", 1);
        recipes.put("ciasto nalesnikowe", ciastoNalesnikowe);

        HashMap<String, Integer> jablkaZCynamonem = new HashMap<>();
        jablkaZCynamonem.put("jablka", 1);
        jablkaZCynamonem.put("cynamon", 3);
        recipes.put("jablka z cynamonem", jablkaZCynamonem);

        for(String product : recipes.keySet()){
            if(!nodes.containsKey(product)){
                nodes.put(product, new Node(product));
            }
            Node currNode = nodes.get(product);
            for(String ing : recipes.get(product).keySet()){
                if(!nodes.containsKey(ing)){
                    nodes.put(ing, new Node(ing));
                }
                currNode.addIngredient(nodes.get(ing));
            }
        }
        HashMap<String, Integer> leftovers = new HashMap<>();
        leftovers.put("nalesniki", 10); leftovers.put("ciasto nalesnikowe", 130);
        leftovers.put("jablka z cynamonem", 15); leftovers.put("jajka", 1);
        leftovers.put("mleko", 15);
        for(String blub : leftovers.keySet()){
            nodes.get(blub).calculate(leftovers.get(blub), recipes);
        }
        for(String node : nodes.keySet()){
            if(nodes.get(node).subingredients.isEmpty()){
                System.out.println(nodes.get(node).name + " - " + nodes.get(node).amountNeeded);
            }
        }
    }
}