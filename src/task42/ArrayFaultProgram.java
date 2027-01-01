package task42;

public class ArrayFaultProgram {

    private final FaultRecord[] faults;
    private int top;

    // Constructor
    public ArrayFaultProgram(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive."
            );
        }

        faults = new FaultRecord[capacity];
        top = -1;
    }

    // Push a fault report onto the array-based stack.
    public void push(FaultRecord fault) {

        if (fault == null) {
            throw new IllegalArgumentException(
                    "Fault cannot be null."
            );
        }

        if (top == faults.length - 1) {
            throw new IllegalStateException(
                    "Array is full."
            );
        }

        faults[++top] = fault;
    }

    // Pop and return the most recently registered fault.
    public FaultRecord pop() {

        if (isEmpty()) {
            throw new IllegalStateException(
                    "No fault records available."
            );
        }

        FaultRecord fault = faults[top];

        faults[top] = null;
        top--;

        return fault;
    }

    // Check whether the stack is empty.
    public boolean isEmpty() {
        return top == -1;
    }

    // Return the number of stored fault records.
    public int size() {
        return top + 1;
    }

    // Main method
    public static void main(String[] args) {

        try {

            ArrayFaultProgram system =
                    new ArrayFaultProgram(4);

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

            System.out.println("ARRAY FAULT STORAGE");
            System.out.println("-------------------");

            System.out.println(
                    "Registered records: " + system.size()
            );

            System.out.println();

            // Retrieve records using LIFO order.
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