import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Item {

    // properties
    int id;
    String name;
    String rarity;
    int weight;

    public enum Type {
        WEAPON, FOOD, TOOL
    };

    Type type;

    static List<Item> items = new ArrayList<>();

    // methods

    public static void printItems(Item item) {
        System.out.println("Item Name: " + item.name);
        System.out.println("Item Weight: " + item.weight);
        System.out.println("Item Rarity: " + item.rarity);
        System.out.println("Item Id: " + item.id);
        System.out.println("Item Type: " + item.type);
    }

    public static String addItem(Item item) {
        // logic:
        Random rand = new Random();
        item.id = rand.nextInt(100) + 1;
        items.add(item);
        return "Item Added Successfully!";
    }

    public static String removeItem(int id) {
        // logic:
        int index = 0;

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).id == id) {
                index = i;
            } else {
                return "Item Not Found";
            }
        }
        items.remove(index);
        return "Item Removed Successfully!";
    }

    public static List<Item> showAllItems() {
        return items;
    }

    public static Item searchByName(String name) {
        // logic:

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).name.equals(name)) {
                return items.get(i);
            }
        }
        System.out.println("Item Not Found!");
        return null;
    }

    public static List<Item> filterByType(String option) {
        // filter by type -> weapon , tool, food

        // create a new list
        List<Item> filteredItems = new ArrayList<>();

        // then start comparing each element and if found add to the filtered list
        if ("weapon".equals(option)) {
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).type == Item.Type.WEAPON) {
                    filteredItems.add(items.get(i));
                }
            }
        }

        if ("tool".equals(option)) {
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).type == Item.Type.TOOL) {
                    filteredItems.add(items.get(i));
                }
            }
        }

        if ("food".equals(option)) {
            for (int i = 0; i < items.size(); i++) {
                if (Item.Type.FOOD == items.get(i).type) {
                    filteredItems.add(items.get(i));
                }
            }
        }

        return filteredItems;
    }

    public static List<Item> sort(String option) {
        // sort by weight , rarity , name
        if ("weight".equals(option)) {
            Collections.sort(items, (it1, it2) -> Integer.compare(it1.weight, it2.weight));
        }
        if ("name".equals(option)) {
            items.sort(Comparator.comparing(item -> item.name));
        }
        if ("rarity".equals(option)) {
            items.sort(Comparator.comparing(item -> item.rarity));
        }

        return items;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Program is running!");
                System.out.println("Please Enter a choice:");
                System.out.println("1- add item");
                System.out.println("2- remove item");
                System.out.println("3- search item by name");
                System.out.println("4- filter items by type");
                System.out.println("5- sort items");
                System.out.println("6- Show all items");
                
                String input = scanner.nextLine();
                if (input.equals("exit")) {
                    break;
                }
                if (input.equals("1")) {
                    // id name rarity weight type
                    Item newItem = new Item();
                    System.out.println("Please Enter Item Name:");
                    String nameInput = scanner.nextLine();
                    newItem.name = nameInput;
                    System.out.println("Please Enter Item Rarity:");
                    String rarityInput = scanner.nextLine();
                    newItem.rarity = rarityInput;
                    System.out.println("Please Enter Item Weight:");
                    String weightInput = scanner.nextLine();
                    newItem.weight = Integer.parseInt(weightInput);
                    System.out.println("Please Enter Item Type:");
                    String typeInput = scanner.nextLine();
                    newItem.type = Type.valueOf(typeInput.toUpperCase());
                    items.add(newItem);
                }
                if (input.equals("2")) {
                    System.out.println("Please Enter Item ID to remove: ");
                    String id = scanner.nextLine();
                    removeItem(Integer.parseInt(id));
                }
                if (input.equals("3")) {
                    System.out.println("Please Enter Item Name to Find: ");
                    String name = scanner.nextLine();
                    Item itemFound = searchByName(name);
                    printItems(itemFound);
                }
                if (input.equals("4")) {
                    System.out.println("Please Enter type to filter (tool/weapon/food): ");
                    String type = scanner.nextLine();
                    List<Item> filteredList = filterByType(type);
                    for (int i = 0; i < filteredList.size(); i++) {
                        printItems(filteredList.get(i));
                    }
                }
                if (input.equals("5")) {
                    System.out.println("Please Enter sort type: (weight, name, rarity)");
                    String type = scanner.nextLine();
                    List<Item> sortedList = sort(type);
                    for (int i = 0; i < sortedList.size(); i++) {
                        printItems(sortedList.get(i));
                    }
                }
                if (input.equals("6")) {
                    System.out.println("Available Items:");
                    for (int i = 0; i < items.size(); i++) {
                        Item itemToShow = items.get(i);
                        printItems(itemToShow);
                    }
                }
            }
            System.out.println("Program Terminated!");
        }

    }

}