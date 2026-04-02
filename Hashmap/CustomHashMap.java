import java.util.Scanner;

/*
 * Problem 4: Implement a Custom Hash Map
 * Design and implement a basic hash map class with operations for
 * insertion, deletion, and retrieval using separate chaining.
 * 
 * Approach: Use an array of linked lists. Each index in the array is a
 * "bucket". When a collision occurs (two keys hash to the same index),
 * the new entry is added to the linked list at that bucket.
 * 
 * Time Complexity:
 *   - Insert: O(1) average, O(n) worst case
 *   - Get:    O(1) average, O(n) worst case
 *   - Delete: O(1) average, O(n) worst case
 * Space Complexity: O(n)
 */
public class CustomHashMap {

    // Node for the linked list (separate chaining)
    static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    // The HashMap implementation
    static class MyHashMap {
        private Node[] buckets;
        private int capacity;
        private int size;

        public MyHashMap(int capacity) {
            this.capacity = capacity;
            this.buckets = new Node[capacity];
            this.size = 0;
        }

        // Hash function: maps key to a bucket index
        private int hash(int key) {
            return Math.abs(key) % capacity;
        }

        // Insert or update a key-value pair
        public void put(int key, int value) {
            int index = hash(key);
            Node head = buckets[index];

            // Check if key already exists — update it
            Node current = head;
            while (current != null) {
                if (current.key == key) {
                    current.value = value;
                    System.out.println("  Updated: key=" + key + ", value=" + value);
                    return;
                }
                current = current.next;
            }

            // Key doesn't exist — insert at the head of the linked list
            Node newNode = new Node(key, value);
            newNode.next = head;
            buckets[index] = newNode;
            size++;
            System.out.println("  Inserted: key=" + key + ", value=" + value
                    + " (bucket " + index + ")");
        }

        // Retrieve value by key
        public int get(int key) {
            int index = hash(key);
            Node current = buckets[index];

            while (current != null) {
                if (current.key == key) {
                    return current.value;
                }
                current = current.next;
            }

            return -1; // Key not found
        }

        // Delete a key-value pair
        public boolean remove(int key) {
            int index = hash(key);
            Node current = buckets[index];
            Node prev = null;

            while (current != null) {
                if (current.key == key) {
                    if (prev == null) {
                        buckets[index] = current.next;
                    } else {
                        prev.next = current.next;
                    }
                    size--;
                    return true;
                }
                prev = current;
                current = current.next;
            }

            return false; // Key not found
        }

        // Check if a key exists
        public boolean containsKey(int key) {
            return get(key) != -1;
        }

        // Get current size
        public int size() {
            return size;
        }

        // Display the entire hash map
        public void display() {
            System.out.println("\n--- HashMap Contents ---");
            for (int i = 0; i < capacity; i++) {
                System.out.print("  Bucket " + i + ": ");
                Node current = buckets[i];
                if (current == null) {
                    System.out.println("empty");
                } else {
                    while (current != null) {
                        System.out.print("[" + current.key + "=" + current.value + "]");
                        if (current.next != null) System.out.print(" -> ");
                        current = current.next;
                    }
                    System.out.println();
                }
            }
            System.out.println("Size: " + size);
            System.out.println("------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial capacity of HashMap: ");
        int capacity = sc.nextInt();
        MyHashMap map = new MyHashMap(capacity);

        boolean running = true;
        while (running) {
            System.out.println("\nOperations:");
            System.out.println("  1. Put (Insert/Update)");
            System.out.println("  2. Get (Retrieve)");
            System.out.println("  3. Remove (Delete)");
            System.out.println("  4. Contains Key");
            System.out.println("  5. Display Map");
            System.out.println("  6. Exit");
            System.out.print("Choose an operation: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter key: ");
                    int putKey = sc.nextInt();
                    System.out.print("Enter value: ");
                    int putVal = sc.nextInt();
                    map.put(putKey, putVal);
                    break;

                case 2:
                    System.out.print("Enter key to get: ");
                    int getKey = sc.nextInt();
                    int result = map.get(getKey);
                    if (result == -1) {
                        System.out.println("  Key " + getKey + " not found.");
                    } else {
                        System.out.println("  Value for key " + getKey + " = " + result);
                    }
                    break;

                case 3:
                    System.out.print("Enter key to remove: ");
                    int removeKey = sc.nextInt();
                    if (map.remove(removeKey)) {
                        System.out.println("  Key " + removeKey + " removed successfully.");
                    } else {
                        System.out.println("  Key " + removeKey + " not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter key to check: ");
                    int checkKey = sc.nextInt();
                    System.out.println("  Contains key " + checkKey + ": "
                            + map.containsKey(checkKey));
                    break;

                case 5:
                    map.display();
                    break;

                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}
