# Neural Network Simulator - Project Context

## Overview
This is a Java-based neural network simulator with GraphStream visualization.

It currently models:
- Neurons with thresholds
- Weighted directional connections
- Forward signal propagation
- A simple learning rule that nudges weights using output error

## File Map
- `Main.java`
  Runs simulation rounds, applies learning, and updates the graph UI.
- `Neuron.java`
  Stores name, threshold, and accumulated input. Activates when `input >= threshold`.
- `Connection.java`
  Stores source neuron, destination neuron, and weight. Transmits `from.value * weight`.
- `GraphTest.java`
  Small standalone GraphStream display sanity check.
- `NeuralNetwork.java`
  Placeholder for future object-oriented network wrapper.

## Current Network Design
Structure:
- `A -> B -> Hidden`
- `A -> Relay -> B`

Connections:
- `c`: `A -> B`
- `d`: `B -> Hidden`
- `e`: `A -> Relay`
- `f`: `Relay -> B`

## Simulation Flow
Each round:
1. Reset neuron inputs and connection usage flags.
2. Inject input into `A`.
3. Propagate through active paths.
4. Compute output activation (`Hidden`).
5. Compute error from target.
6. Update only the weights that actually transmitted this round.
7. Render labels/colors in GraphStream.

## Learning Rule (Current)
```text
error = target - actual

if connection used this round:
    newWeight = oldWeight + learningRate * error

weight is clamped to [0.0, 2.0]
```

Notes:
- This is still not backpropagation.
- It is a better step than updating every edge every time.
- It introduces basic credit assignment (only used edges get changed).

## Known Limitations
- Single-output target only (`Hidden` expected active).
- Error signal is binary (0/1), so learning is coarse.
- No explicit train/test split or metric tracking yet.
- Still a hand-crafted topology.

## Change Log
### 2026-03-18
Implemented targeted improvements for clarity and learning behavior:
- Refactored `Main.java` into smaller helper methods.
- Added constants (`LEARNING_RATE`, `MAX_ROUNDS`, etc.) instead of magic values.
- Added mild randomized input per round (`1.0` to `2.0`) to test adaptation under variation.
- Learning now updates only connections that transmitted in that round.
- Added weight clamping to reduce runaway values.
- Replaced `InterruptedException` stack trace with interrupt-safe handling.
- In `Neuron.java`, added `getName()` and introduced `resetInput()` while keeping `resetNInput()` alias.
- In `Connection.java`, removed unused `Random` field/import and added round usage tracking APIs.

## Learning Prompts (Do These Next)
1. Track accuracy over last 20 rounds and print it each round.
2. Try two targets:
   - high input should activate `Hidden`
   - low input should not activate `Hidden`
3. Replace binary error with continuous error using `hidden.getValue()`.
4. Move network objects into a new `NeuralNetwork` class and keep `Main` only for I/O + visualization.

## Working Agreement
For this project workflow, every new task should start by checking this file and end by appending what changed, why, and what to try next.
