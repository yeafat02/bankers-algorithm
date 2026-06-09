/**
 * This class contains only the Banker's Algorithm logic.
 * It does not handle user input or output.
 */
public class BankersAlgorithm {
    // Input matrices and arrays used by the algorithm.
    private final int[][] allocation;
    private final int[][] max;
    private final int[] available;

    // Calculated result data.
    private final int[][] need;
    private final int[] safeSequence;

    // Total number of processes and resource types.
    private final int processes;
    private final int resources;

    public BankersAlgorithm(int[][] allocation, int[][] max, int[] available) {
        // Store the input data given from App.java.
        this.allocation = allocation;
        this.max = max;
        this.available = available;

        // Process count comes from allocation rows; resource count comes from available length.
        this.processes = allocation.length;
        this.resources = available.length;

        // Prepare arrays for calculated need values and the final safe sequence.
        this.need = new int[processes][resources];
        this.safeSequence = new int[processes];

        // Need must be calculated before checking whether the system is safe.
        calculateNeed();
    }

    public boolean isSafe() {
        // Work is a temporary copy of available resources for the safety simulation.
        int[] work = new int[resources];

        // finish[i] tells whether process Pi has already finished in the simulation.
        boolean[] finish = new boolean[processes];

        // count tracks how many processes have been placed in the safe sequence.
        int count = 0;

        // Copy available into work so the original available array does not change.
        for (int j = 0; j < resources; j++) {
            work[j] = available[j];
        }

        // Continue until every process is safely finished or no progress is possible.
        while (count < processes) {
            // found becomes true if at least one process can finish in this round.
            boolean found = false;

            // Try every unfinished process.
            for (int i = 0; i < processes; i++) {
                // Already finished processes do not need to be checked again.
                if (finish[i]) {
                    continue;
                }

                // Start by assuming this process can run, then prove otherwise if needed.
                boolean canAllocate = true;

                // Check whether every resource need of process Pi can be satisfied by work.
                for (int j = 0; j < resources; j++) {
                    if (need[i][j] > work[j]) {
                        canAllocate = false;
                        break;
                    }
                }

                if (canAllocate) {
                    // If Pi can finish, it releases its allocated resources back to work.
                    for (int j = 0; j < resources; j++) {
                        work[j] = work[j] + allocation[i][j];
                    }

                    // Mark Pi as finished and store it in the safe sequence.
                    finish[i] = true;
                    safeSequence[count] = i;
                    count++;
                    found = true;
                }
            }

            // If no process could finish in a full round, the system is unsafe.
            if (!found) {
                return false;
            }
        }

        // All processes finished, so a safe sequence exists.
        return true;
    }

    public int[][] getNeed() {
        // Return the calculated need matrix so App.java can print it.
        return need;
    }

    public int[] getSafeSequence() {
        // Return the safe process order found by isSafe().
        return safeSequence;
    }

    private void calculateNeed() {
        // Need = maximum demand - current allocation for each process and resource.
        for (int i = 0; i < processes; i++) {
            for (int j = 0; j < resources; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }
    }
}
