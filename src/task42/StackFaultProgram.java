package task42;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackFaultProgram {

    private final Deque<FaultRecord> faults;

    public StackFaultProgram() {
        faults = new ArrayDeque<>();
    }

    // Push a fault report onto the stack.
    public void push(FaultRecord fault) {

        if (fault == null) {
            throw new IllegalArgumentException(
                    "Fault cannot be null."
            );
        }

        faults.push(fault);
    }

    // Pop and return the most recently registered fault.
    public FaultRecord pop() {

        if (isEmpty()) {
            throw new IllegalStateException(
                    "No fault records available."
            );
        }

        return faults.pop();
    }

    public boolean isEmpty() {
        return faults.isEmpty();
    }

    public int size() {
        return faults.size();
    }

    public static void main(String[] args) {

        try {

            StackFaultProgram system =
                    new StackFaultProgram();

            system.push(new FaultRecord(
                    "F001", "Wattala Junction", "Power outage"
            ));

            system.push(new FaultRecord(
                    "F002", "Hendala", "Damaged power line"
            ));

            system.push(new FaultRecord(
                    "F003", "Elakanda", "Transformer failure"
            ));

            system.push(new FaultRecord(
                    "F004", "Nayakakanda", "Residential outage"
            ));

            System.out.println("STACK FAULT STORAGE");
            System.out.println("-------------------");

            System.out.println(
                    "Registered records: " + system.size()
            );

            System.out.println();

            while (!system.isEmpty()) {
                FaultRecord fault = system.pop();
                System.out.println("Retrieved: " + fault);
            }

            System.out.println("-------------------");

            System.out.println(
                    "Remaining records: " + system.size()
            );

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println("ERROR: " + e.getMessage());
        }
    }
}