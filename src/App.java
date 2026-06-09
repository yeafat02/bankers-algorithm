import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Scanner is used to take input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        System.out.println("Banker's Algorithm");
        System.out.println("--------------------------------");

        // First, take the number of resource types.
        // Example: if resources are A, B, C then resource count is 3.
        System.out.print("Enter resource count: ");
        int resourceCount = readPositiveInt(scanner);

        // Take total available amount of each resource in the whole system.
        int[] totalResources = readArray(scanner, resourceCount, "Enter total resources");

        // Take the number of processes.
        // Example: P0, P1, P2, P3, P4 means process count is 5.
        System.out.print("Enter process count: ");
        int processCount = readPositiveInt(scanner);

        // max matrix stores the maximum resource demand of each process.
        int[][] max = readMatrix(scanner, processCount, resourceCount, "Enter max matrix");

        // allocation matrix stores how many resources each process already has.
        int[][] allocation = readMatrix(scanner, processCount, resourceCount, "Enter allocation matrix");

        // Calculate currently free resources from total resources and allocation matrix.
        int[] available = calculateAvailable(totalResources, allocation);

        // Check whether the input data is logically valid before running the algorithm.
        if (!isValidInput(max, allocation, available)) {
            scanner.close();
            return;
        }

        // Create BankersAlgorithm object and check whether the system is safe.
        BankersAlgorithm bankersAlgorithm = new BankersAlgorithm(allocation, max, available);
        boolean safe = bankersAlgorithm.isSafe();

        // Print calculated available resources.
        System.out.println("--------------------------------");
        System.out.println("Available resources:");
        printArray(available);

        // Print need matrix. Need = Max - Allocation.
        System.out.println("Need matrix:");
        printMatrix(bankersAlgorithm.getNeed());

        // Print final result: safe or not safe.
        System.out.println("--------------------------------");
        if (safe) {
            System.out.println("The system is in a safe state.");
            System.out.print("Safe sequence: ");
            printSafeSequence(bankersAlgorithm.getSafeSequence());
        } else {
            System.out.println("The system is not in a safe state.");
        }

        scanner.close();
    }

    private static int readPositiveInt(Scanner scanner) {
        // This loop continues until the user enters a valid positive integer.
        while (true) {
            String input = scanner.nextLine();
            int value;

            // Try to convert input text into an integer number.
            try {
                value = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid positive number: ");
                continue;
            }

            if (value <= 0) {
                System.out.print("Enter a valid positive number: ");
                continue;
            }

            return value;
        }
    }

    private static int[] readArray(Scanner scanner, int size, String message) {
        // This method reads a one-dimensional array.
        // Here it is used for total resources.
        int[] array = new int[size];

        System.out.println(message + ":");
        for (int i = 0; i < size; i++) {
            // Keep asking for the same resource until a valid value is entered.
            while (true) {
                System.out.print("R" + (i+1) + ": ");
                String input = scanner.nextLine();
                int value;

                // Convert typed input into an integer.
                try {
                    value = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number.");
                    continue;
                }

                if (value < 0) {
                    System.out.println("Negative value is not allowed.");
                    continue;
                }

                array[i] = value;
                break;
            }
        }

        return array;
    }

    private static int[][] readMatrix(Scanner scanner, int rows, int cols, String message) {
        // This method reads a two-dimensional matrix.
        // Each row represents one process, and each column represents one resource.
        int[][] matrix = new int[rows][cols];

        System.out.println("--------------------------------"  + message);
        System.out.println(message + ":");
        System.out.println("Enter " + cols + " values for each process.");

        for (int i = 0; i < rows; i++) {
            // Read one full row for process Pi.
            while (true) {
                System.out.print("P" + (i+1) + ": ");
                String line = scanner.nextLine();
                String[] values = line.trim().split("\\s+");

                // The user must enter exactly one value for each resource.
                if (values.length != cols) {
                    System.out.println("Please enter exactly " + cols + " values.");
                    continue;
                }

                boolean validRow = true;

                for (int j = 0; j < cols; j++) {
                    // Convert every value in the row from text to integer.
                    try {
                        matrix[i][j] = Integer.parseInt(values[j]);
                    } catch (NumberFormatException e) {
                        System.out.println("Enter only numbers.");
                        validRow = false;
                        break;
                    }

                    if (matrix[i][j] < 0) {
                        System.out.println("Negative value is not allowed.");
                        validRow = false;
                        break;
                    }
                }

                if (validRow) {
                    break;
                }
            }
        }

        return matrix;
    }

    private static int[] calculateAvailable(int[] totalResources, int[][] allocation) {
        // available[j] means how much of resource Rj is free right now.
        int resourceCount = totalResources.length;
        int processCount = allocation.length;
        int[] available = new int[resourceCount];

        for (int j = 0; j < resourceCount; j++) {
            int allocated = 0;

            // Add all allocated amounts of resource Rj from every process.
            for (int i = 0; i < processCount; i++) {
                allocated = allocated + allocation[i][j];
            }

            // Free resource = total resource - already allocated resource.
            available[j] = totalResources[j] - allocated;
        }

        return available;
    }

    private static boolean isValidInput(int[][] max, int[][] allocation, int[] available) {
        // If available is negative, users allocated more than total resources.
        for (int j = 0; j < available.length; j++) {
            if (available[j] < 0) {
                System.out.println("Invalid input: total allocation is greater than total resource for R" + j + ".");
                return false;
            }
        }

        // Allocation cannot be greater than max demand for any process-resource cell.
        for (int i = 0; i < allocation.length; i++) {
            for (int j = 0; j < available.length; j++) {
                if (allocation[i][j] > max[i][j]) {
                    System.out.println("Invalid input: allocation is greater than max at P" + i + ", R" + j + ".");
                    return false;
                }
            }
        }

        return true;
    }

    private static void printArray(int[] array) { 
        // Print a one-dimensional array in one line.
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    private static void printMatrix(int[][] matrix) {
        // Print a matrix with process labels: P1, P2, P3, ...
        for (int i = 0; i < matrix.length; i++) {
            System.out.print("P" + (i + 1) + ": ");

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }

    private static void printSafeSequence(int[] safeSequence) {
        // Print the process finishing order found by Banker's Algorithm.
        for (int i = 0; i < safeSequence.length; i++) {
            System.out.print("P" + (safeSequence[i] + 1));

            if (i < safeSequence.length - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }
}
