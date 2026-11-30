package scheduler;
import model.Process;
import util.Display;

import java.util.*;

public class RR {
    // Round Robin(RR) process
    public void schedule(List<Process> processes, int quantumSlice) {
        // Sort list by arrival time
        processes = new ArrayList<>(processes);
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        Map<Process, Integer> remaining = new HashMap<>(); // Store copy of burst times
        for (Process p : processes) {
            remaining.put(p, p.getBurstTime());
        }
        Queue<Process> readyQueue = new LinkedList<>(); // Create empty Queue to hold Process class obj and pass it to readyQueue
        int currentTime = 0; //set currentTime to default value
        int lastIndex = 0; // assign a pointer sorted to arrival list
        Process unfinished = null;
        List<String> labels = new LinkedList<>(); // for Gantt Chart "P1", "P2"
        List<Integer> times = new LinkedList<>(); // Finish time of each slice
        List<Process> timeline = new LinkedList<>();
        times.add(0); // Process start at 0
        // loop for unfinished processes remain or if readyQueue not empty
        while (timeline.size() < processes.size()) {
            // add new arrival first, then the unfinished process
            while (lastIndex < processes.size() && processes.get(lastIndex)
                    .getArrivalTime() <= currentTime) {
                readyQueue.add(processes.get(lastIndex++));
            }
            // if unfinished isn't null
            if (unfinished != null) {
                readyQueue.add(unfinished);
                unfinished = null;
            }
            // if nothing ready: jump to the next arrival
            if (readyQueue.isEmpty()) {
                currentTime = processes.get(lastIndex).getArrivalTime();
                labels.add("Idle");
                times.add(currentTime);
                continue;
            }
        }
        // Call Display methods
        // Display.displayTable();
        // Display.displayTable();
        // Display.displayTable();
    }
}
