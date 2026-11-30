package scheduler;

import model.Process;
import util.Display;

import java.util.ArrayList;
import java.util.List;

public class Priority {
    // Priority Scheduling - Non-Preemptive
    // Lower priority number = Higher Priority
    public void schedule(List<model.Process> processes) {
        int currentTime = 0;
        List<model.Process> executionOrder = new ArrayList<>();
        List<model.Process> remaining = new ArrayList<>(processes);
        Display.displayHeader("Priority");

        while (!remaining.isEmpty()) {
            model.Process bestProcess = null;
            int bestPriority = Integer.MAX_VALUE;
            for (model.Process p : remaining) {
                if (p.getArrivalTime() <= currentTime) {
                    if (bestProcess == null
                            || p.getPriority() < bestPriority
                            || p.getPriority() == bestPriority
                            && p.getArrivalTime() < bestProcess.getArrivalTime()) {

                        bestPriority = p.getPriority();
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

            // Adding bestProcess to executionOrder
            executionOrder.add(bestProcess);
            // Set finishTime as currentTime
            currentTime = finishTime;
            // Remove bestProcess in remainingProcess
            remaining.remove(bestProcess);

        }
        // Call the Display Class Methods
        Display.displayTable(executionOrder);
        Display.displayAverages(executionOrder);
        Display.displayGanttChart(executionOrder);
    }
}
