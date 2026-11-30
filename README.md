# CPU Scheduling — FCFS

Terminal-based First Come, First Served (FCFS) CPU scheduling.
## Features
- FCFS (non-preemptive) scheduling
- SJF - Shortest Job First (Non-preemptive) scheduling
- Handles CPU idle gaps
- Per-process start, finish, waiting, turnaround
- Average waiting and turnaround times
- Text Gantt chart
- Two entry points: `Main` (hardcoded) and `MainScanner` (interactive, with input validation)
- Auto-generated PIDs in the Scanner version

## Structure
src/
├── Main.java # hardcoded demo
├── MainScanner.java # interactive input
├── model/Process.java # process data
└── scheduler/FCFS.java # FCFS logic + output

text

## How to Run
Compile:
```bash
javac src/model/Process.java src/scheduler/FCFS.java src/Main.java src/MainScanner.java
Hardcoded demo:

bash
java -cp src Main
Interactive:

bash
java -cp src MainScanner
Sample Output
text
PID      Arrival    Burst    Start    Finish   Waiting    Turnaround
P1       0          5        0        5        0          5
P2       1          3        5        8        4          7
P3       2          8        8        16       6          14

Average Waiting Time: 8.20 seconds
Average Turnaround Time: 13.00 seconds

| P1 | P2 | P3 |
0    5    8    16
Notes
FCFS orders by arrival time, not input order.

Equal arrivals keep input order (stable sort).

Branches
main — stable

proto — development

text

### 🔁 Then
```bash
git add README.md
git commit -m "Add project README"
git push origin proto
Then merge:

bash
git checkout main && git pull origin main && git merge proto && git push origin main && git checkout proto

## SJF (Shortest Job First) — Non-preemptive

Picks the process with the **shortest burst time** among those that have
already arrived. Once a process starts, it runs to completion — a shorter
job arriving later does **not** interrupt it.

### Selection rule
At each scheduling point, from the set of processes with `arrivalTime <= currentTime`:
1. Pick the one with the **smallest burst time**.
2. Tie on burst → pick the one with the **earlier arrival time**.
3. Tie on both → pick the one earlier in the input list.

### Idle handling
If no process has arrived yet, `currentTime` jumps to the earliest
arrival time among the remaining processes. This idle gap is shown as
an `Idle` block in the Gantt chart.

### Timing formulas
- `startTime = max(currentTime, arrivalTime)`
- `finishTime = startTime + burstTime`
- `waitingTime = startTime - arrivalTime`
- `turnaroundTime = finishTime - arrivalTime`

### Example

Input:
| PID | Arrival | Burst |
|-----|---------|-------|
| P1  | 0       | 5     |
| P2  | 3       | 2     |
| P3  | 1       | 2     |

Execution order: **P1 → P3 → P2**
- P2 and P3 both have burst 2, but P3 arrived earlier (1 vs 3), so P3 runs first.
- Averages: waiting 2.67, turnaround 5.67.

### Implementation
- File: `src/scheduler/SJF.java`
- Uses `copyOf(...)` from `MainScanner` so the original process list is
  never mutated between menu runs.
- Display output is handled by `util.Display`.