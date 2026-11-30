import model.Process;
import scheduler.FCFS;
import scheduler.Priority;
import scheduler.SJF;
import scheduler.RR;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/* This is for Scanner version, Run this when sir req scanner version
 */
public class MainScanner {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in); // create scanner obj
            List<Process> processes = readProcesses(sc); // store readProcess value into Process
            readProcessMenu(sc, processes);
            sc.close();
    }
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                // Ask how many processes needed ex. P11
                System.out.print(prompt);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input, Please enter a number!");
                sc.nextLine();
            }
        }
    }
    private static List<Process> readProcesses(Scanner sc) {
            List<Process> processes = new ArrayList<>();

            int count;
            do {
                count = readInt(sc, "How many Processes? \t");
                if (count < 1) {
                    System.out.println("Number of processes must be at least 1.");
                }
            }while (count < 1);
        for (int i = 1; i <= count; i++) {
            System.out.println("\nProcess " + i);
            String pid = "P" + i;

            // arrival and burst time (negative value error handling)
            int arrival;
            do {
                arrival = readInt(sc, "Arrival time: \t");
                if (arrival < 0) {
                    System.out.println("Arrival time cannot be negative.");
                }
            } while (arrival < 0);
            int burst;
            do {
                burst = readInt(sc, "Burst time: \t");
                if (burst < 1) {
                    System.out.println("Burst time must be at least 1.");
                }
            }while (burst < 1);
            // add pid,arrival, and burst in List
            processes.add(new Process(pid, arrival, burst, 0));
        }
        return processes;
    }
    private static void readProcessMenu(Scanner sc, List<Process> processes) {
            // Loop through userChoices
        while (true) {
            System.out.println();
            System.out.println("====== CPU SCHEDULING ALGORITHM ======");
            System.out.println("[1] First-Come, First-Served (FCFS - Non-preemptive)");
            System.out.println("[2] Shortest Job First, (SJF - Non-preemptive)");
            System.out.println("[3] Round Robin, (RR - Preemptive with quantum slice)");
            System.out.println("[4] Priority Scheduling (PRI - Non-Preemptive - with priority number)");
            System.out.println("[5] Exit");
            // read user input
            int choice = readInt(sc, "Enter your choice (1-5): \t");

            switch (choice) {
                case 1 -> new FCFS().schedule(copyOf(processes));// Call FCFS Scheduling
                case 2 -> new SJF().schedule(copyOf(processes));// Call SJF Scheduling
                case 3 -> {
                    int quantumSlice;
                    do {
                        quantumSlice = readInt(sc,  "Enter Quantum: ");
                        if (quantumSlice < 1) {
                            System.out.println("Quantum must be at least 1.");
                        }
                    } while(quantumSlice < 1);
                    new RR().schedule(copyOf(processes), quantumSlice); // Call Round Robin (With Quantum Slice)
                }
                case 4 -> {
                    for (Process p : processes) {
                        int priority;
                        do {
                            priority = readInt(sc, "Priority for " + p.getPid() + ": ");
                            if (priority < 0) {
                                System.out.println("Priority cannot be negative.");
                            }
                        } while (priority < 0);
                        p.setPriority(priority);
                    }
                    new Priority().schedule(copyOf(processes)); // Call Priority Scheduling
                }
                case 5 -> {
                    return;
                }
                default -> System.out.println("Invalid Choice\n");
            }
        }
    }
    private static List<Process> copyOf(List<Process> originalValue) {
            List<Process> copy = new ArrayList<>();
            for (Process p : originalValue) {
                copy.add(new Process(p.getPid(), p.getArrivalTime(), p.getBurstTime(), p.getPriority())); // add pid, arrivalTime, burstTime
            }
            return copy; // return copy list
    }
}
