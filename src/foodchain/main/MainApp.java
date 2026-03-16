package foodchain.main;

import java.util.Scanner;

import foodchain.model.MenuItem;
import foodchain.model.Order;
import foodchain.service.KitchenService;
import foodchain.service.MenuService;
import foodchain.service.OrderService;
import foodchain.service.TableService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();
        KitchenService kitchenService = new KitchenService();
        TableService tableService = new TableService(5);

        int choice;
        Order currentOrder = null;
        int assignedTable = -1;  

        do {

            System.out.println("\n===== FOODCHAIN SYSTEM =====");
            System.out.println("1 Show Menu");
            System.out.println("2 Assign Table");
            System.out.println("3 Create Order");
            System.out.println("4 Add Item");
            System.out.println("5 Send Order To Kitchen");
            System.out.println("6 View Kitchen Queue");
            System.out.println("7 Prepare Next Order");
            System.out.println("8 Undo Last Item");
            System.out.println("9 View Current Order");
            System.out.println("10 Free Table");
            System.out.println("11 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    menuService.displayMenu();
                    break;

                case 2:

                    assignedTable = tableService.assignTable();

                    if(assignedTable != -1) {
                        System.out.println("Table " + assignedTable + " assigned successfully");
                    }

                    break;

                case 3:

                    if(assignedTable == -1) {
                        System.out.println("Assign a table first");
                        break;
                    }

                    System.out.print("Enter Order ID (0 to cancel): ");
                    int orderId = sc.nextInt();

                    if(orderId == 0) {
                        System.out.println("Order creation cancelled");
                        break;
                    }

                    currentOrder = orderService.createOrder(orderId, assignedTable);

                    System.out.println("Order created for Table " + assignedTable);

                    break;

                case 4:

                    if(currentOrder == null) {
                        System.out.println("Create order first");
                        break;
                    }

                    menuService.displayMenu();

                    System.out.print("Enter item number (0 to cancel): ");
                    int itemNo = sc.nextInt();

                    if(itemNo == 0) {
                        System.out.println("Item selection cancelled");
                        break;
                    }

                    MenuItem item = menuService.getMenuItem(itemNo);

                    orderService.addItem(currentOrder, item);

                    break;

                case 5:

                    if(currentOrder != null) {

                        kitchenService.addOrder(currentOrder);

                        System.out.println("Order sent to kitchen");

                        currentOrder = null;
                        assignedTable = -1;   // reset table
                    }
                    else {

                        System.out.println("No active order");
                    }

                    break;

                case 6:
                    kitchenService.showKitchenQueue();
                    break;

                case 7:
                    kitchenService.prepareNextOrder();
                    break;

                case 8:

                    if(currentOrder != null)
                        orderService.undoLastItem(currentOrder);
                    else
                        System.out.println("No active order");

                    break;

                case 9:

                    if(currentOrder == null) {

                        System.out.println("No active order");
                    }
                    else {

                        System.out.println("\nCurrent Order Details:");
                        System.out.println(currentOrder);

                        System.out.println("Items:");
                        currentOrder.displayItems();

                        System.out.println("Total Bill: ₹" + currentOrder.calculateTotalBill());
                    }

                    break;

                case 10:

                    System.out.print("Enter table number to free (0 to cancel): ");
                    int freeTable = sc.nextInt();

                    if(freeTable == 0) {
                        System.out.println("Operation cancelled");
                        break;
                    }

                    tableService.freeTable(freeTable);

                    break;

                case 11:
                    System.out.println("Exiting FoodChain System...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 11);

        sc.close();
    }
}