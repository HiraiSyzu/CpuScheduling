# CPU Scheduling Simulator

Console-based CPU scheduling simulator in Java. Supports four algorithms on
the same input, with per-process timing, averages, and text Gantt charts.

## Algorithms

- [x] First-Come, First-Served (FCFS) — non-preemptive
- [x] Shortest Job First (SJF) — non-preemptive
- [x] Round Robin (RR) — preemptive, with quantum slice
- [x] Priority (PRI) — non-preemptive, with priority number

## Features

- Menu-driven: enter processes once, run any algorithm without re-entering
- Per-run isolation via `copyOf` — schedulers never mutate shared input
- CPU idle gaps shown in Gantt
- Per-process start, finish, waiting, turnaround
- Average waiting and turnaround times
- Input validation (letters, zero/negative values re-prompt)
- Auto-generated PIDs (`P1`, `P2`, ...)

## Structure
src/
├── MainScanner.java # entry point, menu, input validation
├── model/
│ └── Process.java # pid, arrival, burst, priority + computed times
├── scheduler/
│ ├── FCFS.java
│ ├── SJF.java
│ ├── RR.java
│ └── Priority.java
└── util/
└── Display.java # table, averages, Gantt (single + slices)

text

## How to Run

Compile:
```bash
javac -d out src/model/*.java src/scheduler/*.java src/util/*.java src/MainScanner.java
Run:

bash
java -cp out MainScanner
Or run MainScanner directly from your IDE.

Usage
Enter the number of processes (≥ 1).

For each process, enter arrival time (≥ 0) and burst time (≥ 1).

Pick an algorithm from the menu:

1 FCFS

2 SJF

3 RR — prompts for quantum (≥ 1)

4 Priority — prompts for priority per process (≥ 0, lower = higher)

5 Exit

The scheduler prints a header, table, averages, and Gantt chart.

Menu loops — run another algorithm on the same input, or exit.

Each run operates on a fresh copy of the original process list.

Algorithm Notes
FCFS — Non-preemptive
Orders by arrival time. Runs each process to completion in arrival order.
Equal arrivals keep input order (stable sort).

SJF — Non-preemptive
Picks shortest burst among arrived processes. Tie → earlier arrival → input order.
Idle gaps shown as Idle blocks.

RR — Preemptive
Each process runs for at most quantum time units, then goes to the back of
the ready queue. Preempted process is requeued after new arrivals are
admitted — preserves correct RR ordering. Gantt shows multiple slices per
process.

Priority — Non-preemptive
Picks highest priority among arrived processes. Lower number = higher priority.
Tie → earlier arrival → input order. Runs to completion (no preemption).

Example
Input: P1(0,5), P2(1,3), P3(2,1), P4(3,4)

Algorithm	Order	Avg Wait	Avg Turnaround
FCFS	P1, P2, P3, P4	4.00	7.25
SJF	P1, P3, P2, P4	3.50	6.75
RR (q=2)	P1, P2, P3, P1, P4, P2, P1, P4	5.00	8.25
Priority (p: 2,1,4,3)	P1, P2, P4, P3	4.75	8.00
Notes
All times in milliseconds (ms)

PIDs auto-generated as P1, P2, ... in input order

Priority direction: lower = higher (priority 1 beats priority 5)

Schedulers mutate their own copy — original input stays clean between runs

text

---

## Commit

```bash
git add README.md
git commit -m "docs: rewrite README for all four schedulers

- Replace FCFS-only README with full project docs
- Document FCFS, SJF, RR, Priority
- Update structure (RR, Priority, util/Display)
- Add usage, validation, and example comparison table
- Remove stale Main.java and branch references"
Then push:

bash
git push origin main