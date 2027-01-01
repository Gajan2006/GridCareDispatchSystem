package task42;

import java.util.LinkedList;

public class LinkedListFaultProgram {

    private final LinkedList<FaultRecord> faults;

    public LinkedListFaultProgram() {
        faults = new LinkedList<>();
    }

    // Push a fault report onto the LinkedList-based stack.
    public void push(FaultRecord fault) {

        if (fault == null) {
            throw new IllegalArgumentException(
                    "Fault cannot be null."
            );
        }

        faults.addLast(fault);
    }

    // Pop and return the most recently registered fault.
    public FaultRecord pop() {

        if (isEmpty()) {
            throw new IllegalStateException(
                    "No fault records available."
            );
        }

        return faults.removeLast();
    }

    public boolean isEmpty() {
        return faults.isEmpty();
    }

    public int size() {
        return faults.size();
    }

    public static void main(String[] args) {

        try {

            LinkedListFaultProgram system =
                    new LinkedListFaultProgram();

            // Register four fault reports.
            system.push(new FaultRecord(
                    "F001",
                    "Wattala Junction",
                    "Power outage"
            ));

            system.push(new FaultRecord(
                    "F002",
                    "Hendala",
                    "Damaged power line"
            ));

            system.push(new FaultRecord(
                    "F003",
                    "Elakanda",
                    "Transformer failure"
            ));

            system.push(new FaultRecord(
                    "F004",
                    "Nayakakanda",
                    "Residential outage"
            ));

            System.out.println("LINKEDLIST FAULT STORAGE");
            System.out.println("------------------------");

            System.out.println(
                    "Registered records: " + system.size()
            );

            System.out.println();

            // Retrieve records using LIFO order.
            while (!system.isEmpty()) {

                FaultRecord fault = system.pop();

                System.out.println("Retrieved: " + fault);
            }

            System.out.println("------------------------");

            System.out.println(
                    "Remaining records: " + system.size()
            );

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println("ERROR: " + e.getMessage());
        }
    }
}