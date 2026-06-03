import java.util.Scanner;

class Order {
    String name;
    String item;
    int price;
    int qty;

    Order(String n, String i, int p, int q) {
        name = n;
        item = i;
        price = p;
        qty = q;
    }

    String getName() {
        return name;
    }
    String getItem() {
        return item;
    }

    int getPrice() {
        return price;
    }

    int getQty() {
        return qty;
    }
}

class Node {
    Order order;
    Node next;

    Node(Order order) {
        this.order = order;
        this.next = null;
    }
}

class Queue {
    Node front, rear;
    int count, total;

    Queue() {
        front = null;
        rear = null;
        count = 0;
        total = 0;
    }

    void enqueue(Order order) {
        Node OrderNode = new Node(order);
        if (rear == null) {
            front = rear = OrderNode;
        } else {
            rear.next = OrderNode;
            rear = OrderNode;
        }
        count++;
        total = total + (OrderNode.order.price * OrderNode.order.qty);
    }

    void dequeue() {
        Node t = front;
        if (t == null) {
            System.out.println("Queue is empty!");
        } else if (t.next == null) {
            total = total - (t.order.price * t.order.qty);
            front = rear = null;
            count--;
            System.out.println(t.order.item + " out..");
        } else {
            total = total - (t.order.price * t.order.qty);
            front = front.next;
            t.next = null;
            count--;
            System.out.println(t.order.item + " out..");
        }
    }

    void view() {
        System.out.println("\n=== Order Queue ===");
        System.out.println("-".repeat(60));
        int no = 1;
        for (Node t = front; t != null; t = t.next) {
            int itemTotal = t.order.price * t.order.qty;
            System.out.printf("%2d | %-12s | %-10s | %5d | %3d | %6d%n", 
                no, t.order.name, t.order.item, t.order.price, t.order.qty, itemTotal);
            no++;
        }
        System.out.println("-".repeat(60));
        System.out.printf("Total Order: %d | Grand Total: Rp %,d%n", count, total);
    }
}

public class MainQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue queue = new Queue();
        int choice = 0;
        do {
            System.out.println("\nApp Antrian");
            System.out.println("1.Order\n2.Proses\n3.View");
            System.out.println("4.Exit");
            System.out.print("Choice = ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
                case 1:
                    System.out.print("Buyer name: ");
                    String BuyerName = sc.nextLine();
                    String lanjut = "ya";
                    
                    while (lanjut.equalsIgnoreCase("ya")) {
                        System.out.println("List of Items:");
                        System.out.println("1. sepatu\n2. sandal\n3. jaket");
                        System.out.print("Pilih item (1-3): ");
                        String item = sc.nextLine();
                        System.out.print("Masukkan harga: ");
                        int price = sc.nextInt();
                        System.out.print("Masukkan quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();
                        Order order = new Order(BuyerName, item, price, qty);
                        queue.enqueue(order);
                        System.out.println("Order ditambahkan!");
                        
                        System.out.print("\nTambah item lagi? (ya/tidak): ");
                        lanjut = sc.nextLine();
                    }
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.view();
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 4);
        sc.close();
    }
}