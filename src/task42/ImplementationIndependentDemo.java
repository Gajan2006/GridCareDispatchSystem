package task42;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ImplementationIndependentDemo {

    // This method works with both ArrayList and LinkedList.
    private static FaultRecord findByID(
            List<FaultRecord> faults, String targetID) {

        for (FaultRecord fault : faults) {

            if (fault.getFaultID().equals(targetID)) {
                return fault;
            }
        }

        return null;
    }

    // The same test method is reused for both implementations.
    private static void runTests(
            String structureName, List<FaultRecord> faults) {

        System.out.println();
        System.out.println(structureName);
        System.out.println("-----------------------------");

        // Register three fault records.
        faults.add(new FaultRecord(
                "F001", "Wattala Junction", "Power outage"
        ));

        faults.add(new FaultRecord(
                "F002", "Hendala", "Damaged power line"
        ));

        faults.add(new FaultRecord(
                "F003", "Elakanda", "Transformer failure"
        ));

        System.out.println(
                "Registered records: " + faults.size()
        );

        // Search for a fault using the shared method.
        FaultRecord found = findByID(faults, "F003");

        System.out.println(
                "Search for F003: " +
                        (found != null ? "PASS" : "FAIL")
        );

        // Remove the second record.
        faults.remove(1);

        System.out.println(
                "Records after removal: " + faults.size()
        );

        // Display remaining records.
        for (FaultRecord fault : faults) {
            System.out.println(fault);
        }

        // Validate the results.
        boolean passed =
                faults.size() == 2 &&
                        findByID(faults, "F001") != null &&
                        findByID(faults, "F002") == null &&
                        findByID(faults, "F003") != null;

        System.out.println(
                "Final test result: " +
                        (passed ? "PASS" : "FAIL")
        );
    }

    public static void main(String[] args) {

        System.out.println(
                "IMPLEMENTATION-INDEPENDENT DATA STRUCTURE TEST"
        );

        // Test using ArrayList.
        runTests("ArrayList Implementation",
                new ArrayList<>());

        // Test using LinkedList.
        runTests("LinkedList Implementation",
                new LinkedList<>());

        System.out.println();
        System.out.println("Testing completed.");
    }
}
