package scheduler;
import model.Process;

import java.util.ArrayList;
import java.util.List;

public class SJF {
    // Constructor
    public void schedule(List<Process> processes) {
        int currentTime = 0;
        List<Process> executionOrder = new ArrayList<>();
        List<Process> remaining = new ArrayList<>(processes);

        while (!remaining.isEmpty()) {
            Process bestProcess = null;
            int bestBurst= Integer.MAX_VALUE;
            for (Process p : remaining) {
                if (p.getArrivalTime() <= currentTime) {
                    if (bestProcess == null
                            || p.getBurstTime() < bestBurst
                            || p.getBurstTime() == bestBurst
                    && p.getArrivalTime() < bestProcess.getArrivalTime()) {

                        bestBurst = p.getBurstTime();
                        bestProcess = p;
                    }
                }
            }
            if (bestProcess == null) {
                int minArrival = Integer.MAX_VALUE;
                for (Process p : remaining) {
                    if (p.getArrivalTime() < minArrival) {
                        minArrival = p.getArrivalTime();
                    }
                }
                currentTime = minArrival;
                continue;
            }
            // Formula for bestProcess
            int startTime = Math.max(currentTime, bestProcess.getArrivalTime());
            int finishTime = startTime + bestProcess.getBurstTime();
            int waitingTime = startTime - bestProcess.getArrivalTime();
            int turnaroundTime = finishTime - bestProcess.getArrivalTime();

            // Setter of bestProcess
            bestProcess.setStartTime(startTime);
            bestProcess.setFinishTime(finishTime);
            bestProcess.setWaitingTime(waitingTime);
            bestProcess.setTurnaroundTime(turnaroundTime);

            // Adding process to executionOrder
            executionOrder.add(bestProcess);
            // Set finishTime at currentTime
            currentTime = finishTime;
            // Remove bestProcess in remainingProcess
            remaining.remove(bestProcess);

        }
        // Call the display Methods
        displayTable(executionOrder);
        displayAverages(executionOrder);
        displayGanttChart(executionOrder);
    }
    private void displayTable(List<Process> processes) {
        // Display Table
        System.out.printf("\n%-8s %-10s %-8s %-8s %-8s %-10s %-10s%n",
                "PID", "Arrival", "Burst", "Start", "Finish", "Waiting", "Turnaround");
        for (Process p : processes) {
            System.out.printf("%-8s %-10d %-8d %-8d %-8d %-10d %-10d%n", p.getPid(),
                    p.getArrivalTime(), p.getBurstTime(), p.getStartTime(), p.getFinishTime(),
                    p.getWaitingTime(), p.getTurnaroundTime());
        }
    }
    private void displayAverages(List<Process> processes) {
        // Step 10: create private method displayAverages with param List Process
        // Step 11: declare two totals before loop (set = 0)
        int sumWaitingTime = 0;
        int sumTurnaroundTime = 0;
        /* Step 11: Loop through processes
        - add p.getWaitingTime to sumWaitingTime
        - add p.getTurnaroundTime to sumTurnaroundTime
         */
        for (Process p : processes) {
            sumWaitingTime += p.getWaitingTime();
            sumTurnaroundTime += p.getTurnaroundTime();
        }
        // Step 12: Compute averages after the loop
        double averageWaitingTime = sumWaitingTime / (double) processes.size();
        double averageTurnaroundTime = sumTurnaroundTime / (double) processes.size();

        // Step 13: Display (print) the average time
        System.out.printf("\nAverage Waiting Time: %.2f seconds%n", averageWaitingTime);
        System.out.printf("Average Turnaround Time: %.2f seconds%n", averageTurnaroundTime);
        System.out.println();
    }
    private void displayGanttChart(List<Process> processes) {
        // declare lastFinishedTime var set = 0
        int lastFinishedTime = 0;
        System.out.print("\n===== Gantt Chart =====\n");
        // Declare a loop processes for PID, and StartTime
        for (Process p : processes) {
            System.out.printf("| %s ", p.getPid());
        }
        System.out.println("|");
        for (Process p : processes) {
            System.out.printf("%-5d", p.getStartTime());
            lastFinishedTime = p.getFinishTime();
        }
        System.out.printf("%-5d%n", lastFinishedTime);
        System.out.println();
    }
}
