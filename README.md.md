# Hospital ER Management System

A Java-based hospital management system focused on emergency room triage — patients are treated based on medical severity, not arrival order. Built for CMPS 347 (Data Structures) at Beirut Arab University.

## Overview

The core problem this project solves is the non-FIFO nature of ER patient processing: the system needs to automatically identify and serve the highest-priority patient at any given moment, rather than processing patients in the order they arrive. This is handled with a custom-built **Priority Queue**, backed by a custom **Linked List** implementation (not Java's built-in collections).

## Features

- Patient admission with automatic priority scoring based on condition severity
- Doctor and room assignment
- Treatment prescription and tracking
- Automated bill generation
- Department management
- Save/load system state to file (persistence between sessions)

## Architecture

The system is organized into 9 core classes:

| Class | Responsibility |
|---|---|
| `Patient` | Stores patient identification, demographics, and condition data |
| `ERQueue` | Couples patient data with calculated priority score |
| `Hospital` | Central class linking all other classes together |
| `Room` | Tracks room assignment and availability |
| `Staff` | Stores staff data |
| `Treatment` | Tracks treatments assigned to patients |
| `Bill` | Handles payment and billing information |
| `Department` | Stores department data |
| `Doctor` | Stores doctor data and availability |

Supporting data structures (`LinkedList`, `LinkedListQ`, `PriorityQueue`, `Node`) were implemented from scratch rather than relying on Java's built-in collection classes.

## Tech Stack

- **Language:** Java
- **Core concepts:** Object-Oriented Programming, custom Priority Queue, custom Linked List, file I/O

## How to Run

```bash
javac Main.java
java Main
```

Follow the console menu to add departments, admit patients, assign doctors, manage the ER queue, and generate bills.

## Authors

Yehia Hamad, Chafik Hachicho — submitted to Dr. Ali Al-Zaart, CMPS 347 Data Structures, Beirut Arab University.

## Conclusion

This project demonstrates the practical utility of the Priority Queue data structure in solving real-world scheduling problems based on importance rather than chronology — providing a reliable foundation for emergency resource allocation.
