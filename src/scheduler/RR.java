package scheduler;
import model.Process;
import util.Display;
import java.util.*;

public class RR {
    // Round Robin(RR) Scheduling - Preemptive
    public void schedule(List<Process> processes, int quantumSlice) {
        // Sort list by arrival time
        processes = new ArrayList<>(processes);
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));
        Display.displayHeader("Round Robin(RR)");
        Map<Process, Integer> remaining = new HashMap<>(); // Store copy of burst times
        for (Process p : processes) {
            remaining.put(p, p.getBurstTime());
        }
        Queue<Process> readyQueue = new LinkedList<>(); // Create empty Queue to hold Process class obj and pass it to readyQueue
        int currentTime = 0; //set currentTime to default value
        int lastIndex = 0; // assign a pointer sorted to arrival list
        List<String> labels = new LinkedList<>(); // for Gantt Chart "P1", "P2"
        List<Integer> times = new LinkedList<>(); // Finish time of each slice
        List<Process> timeline = new LinkedList<>();
        Process unfinished = null;
        times.add(0); // Process start at 0

        // Error handling for 0 nor negative value of quantumSlice
        if (quantumSlice <= 0) {
            System.out.println("Quantum must be greater than 0.");
            return;
        }
        // loop for unfinished processes remain or if readyQueue not empty
        while (timeline.size() < processes.size()) {
            // add new arrival first, then the unfinished process
            while (lastIndex < processes.size() && processes.get(lastIndex)
                    .getArrivalTime() <= currentTime) {
                readyQueue.add(processes.get(lastIndex++));
            }
            if (unfinished != null) {
                readyQueue.add(unfinished);
                unfinished = null;
            }
            // if nothing ready: jump to the next arrival
            if (readyQueue.isEmpty()) {
                if (lastIndex >= processes.size()) {
                    break;
                }
                currentTime = processes.get(lastIndex).getArrivalTime();
                labels.add("Idle");
                times.add(currentTime);
                continue;
            }
            // Run one slice
            Process p = readyQueue.poll();
            int leftProcesses = remaining.get(p);

            if (leftProcesses == p.getBurstTime()) {
                p.setStartTime(currentTime); // first run
            }
            int slice = Math.min(quantumSlice, leftProcesses);
            currentTime += slice;
            remaining.put(p, leftProcesses - slice);
            labels.add(p.getPid());
            times.add(currentTime);

            // Finish it, or hold it for the next round
            if (leftProcesses > slice) {
                unfinished = p;
            } else {
                p.setFinishTime(currentTime); // pass currentTime val to finishTime
                p.setTurnaroundTime(currentTime - p.getArrivalTime()); // pass currentTime val and subtract to arrivalTime then pass to TurnaroundTime
                p.setWaitingTime(p.getTurnaroundTime() - p.getBurstTime());
                timeline.add(p);
            }
        }
        Display.displayTable(timeline);
        Display.displayAverages(timeline);
        Display.displayGanttChartSlices(labels, times);
    }
}
