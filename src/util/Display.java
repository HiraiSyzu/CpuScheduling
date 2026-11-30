package util;
import model.Process;
import java.util.List;

public class Display {
    public static void displayTable(List<Process> processes) {
        // Display Table
        System.out.printf("\n%-8s %-10s %-8s %-8s %-8s %-10s %-10s%n",
                "PID", "Arrival", "Burst", "Start", "Finish", "Waiting", "Turnaround");
        for (model.Process p : processes) {
            System.out.printf("%-8s %-10d %-8d %-8d %-8d %-10d %-10d%n", p.getPid(),
                    p.getArrivalTime(), p.getBurstTime(), p.getStartTime(), p.getFinishTime(),
                    p.getWaitingTime(), p.getTurnaroundTime());
        }
    }
    public static void displayAverages(List<Process> processes) {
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
        System.out.printf("\nAverage Waiting Time: %.2f ms%n", averageWaitingTime);
        System.out.printf("Average Turnaround Time: %.2f ms%n", averageTurnaroundTime);
    }
    public static void displayGanttChart(List<Process> processes) {
        // declare lastFinishedTime var set = 0
        StringBuilder bars = new StringBuilder("|");
        StringBuilder times = new StringBuilder(String.format("%-8d", 0));
        int time = 0;

        for (Process p : processes) {
            if (p.getStartTime() > time) {
                time = p.getStartTime(); // start process time as 0
                bars.append(String.format(" %-6s|", "Idle"));
                times.append(String.format("%-8d", time));
            }
            time = p.getFinishTime();
            bars.append((String.format(" %-6s|", p.getPid())));
            times.append(String.format("%-8d", time));
        }
        System.out.print("\n===== Gantt Chart =====\n");
        System.out.println(bars);
        System.out.println(times);
        System.out.println();
    }
    public static void displayGanttChartSlices(List<String> labels, List<Integer> times) {
        StringBuilder bars = new StringBuilder("|");
        StringBuilder timeRow = new StringBuilder(String.format("%-8d", 0));

        for (int i = 0; i < labels.size(); i++) {
            bars.append(String.format(" %-6s|", labels.get(i)));
            timeRow.append(String.format("%-8s", times.get(i + 1)));
        }
        System.out.println("\n====== GANTT CHART ======");
        System.out.println(bars);
        System.out.println(timeRow);
    }
    public static void displayHeader(String algoName) {
        System.out.println("\n====== " + algoName + " ======");
    }
}
