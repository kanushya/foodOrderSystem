import java.util.*;

public class FoodOrderSystem {
    public static void main(String[] args) {
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new Order(1001, "josh"));
        orders.add(new Order(1002, "indhu"));
        orders.add(new Order(1003, "juan"));

        HashSet<String> menu = new HashSet<>();
        menu.add("japan chicken");
        menu.add("Briyani");
        menu.add("cantanees panner");
        menu.add("japan chicken");

        HashMap<Integer , String> foodOrders= new HashMap<>();
        foodOrders.put(1001,"japan chicken");
        foodOrders.put(1002,"Briyani");
        foodOrders.put(1003,"cantanees panner");

        HashMap <Integer , Double> bills = new HashMap<>();
        bills.put(1001,200.0);
        bills.put(1003, 220.0);
        bills.put(1002,150.0);


        LinkedHashMap<Integer,String> status = new LinkedHashMap<>();
        status.put(1001,"Order is preparing");
        status.put(1002,"out for delivery");
        status.put(1003,"Delivered");

        TreeMap<Integer , Double> sortedBills =new TreeMap<>(bills);
        System.out.println("Available Menu");
        System.out.println(menu);
        System.out.println("orders & food items");
        for (Order o: orders){
            String foods = foodOrders.get(o.orderId);
            System.out.println(o.customerName + foods);
        }

        System.out.println("orderBills");
        System.out.println(bills);
        System.out.println("orderStatus");
        System.out.println(status);
        System.out.println("sortedBills");
        System.out.println(sortedBills);

    }
}
