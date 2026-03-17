# Neural Network Simulator (Java)

A simple neural network simulation written in Java.  
The program models neurons connected by weighted edges and visualizes the network using GraphStream.

The simulation demonstrates how signals propagate through a network and activate neurons based on threshold values.

## Example Network<img width="1920" height="1045" alt="Screenshot_2026-03-17_16-00-56" src="https://github.com/user-attachments/assets/1986460f-94bc-4819-9583-3f08269f9aec" />
<img width="1920" height="1045" alt="Screenshot_2026-03-17_16-00-36" src="https://github.com/user-attachments/assets/ed4aa14f-6670-4fde-bba5-a92a3e84b308" />
<img width="1920" height="1045" alt="Screenshot_2026-03-17_16-00-06" src="https://github.com/user-attachments/assets/95cf1d6f-24a4-4f8f-a7cb-da87509de21d" />
<img width="1920" height="1080" alt="Screenshot_2026-03-17_15-59-37" src="https://github.com/user-attachments/assets/ec146aa0-2233-42ef-b8e8-e8832c09b34e" />


A -> B -> Hidden
|
v
Relay -> B

Signals can reach a neuron through multiple paths, and incoming signals are summed before activation.

## Features

- Neuron objects with thresholds
- Weighted connections between neurons
- Signal propagation through the network
- Threshold-based activation
- Graph visualization using GraphStream

## How to Run

Compile:

javac *.java

Run:

java Main

The program will prompt:

Start? True or False:

Entering "true" runs the simulation and displays the neural network graph.

## Files

Main.java        - Runs the simulation  
Neuron.java      - Neuron behavior and activation logic  
Connection.java  - Signal transmission between neurons  

## Future Improvements

- Learning / training algorithm
- Larger neural networks
- Signal animation between neurons
- Interactive network builder

Author: Arjun
