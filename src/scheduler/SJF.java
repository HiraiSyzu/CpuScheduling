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
                    if (p.getBurstTime() < bestBurst) {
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
        }
    }
}
