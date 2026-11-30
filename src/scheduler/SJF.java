package scheduler;
import model.Process;
import util.Display;
import java.util.ArrayList;
import java.util.List;

public class SJF {
    // Shortest Job First - Non-preemptive
    public void schedule(List<Process> processes) {
        int currentTime = 0;
        List<Process> executionOrder = new ArrayList<>();
        List<Process> remaining = new ArrayList<>(processes);
        Display.displayHeader("SJF");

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
