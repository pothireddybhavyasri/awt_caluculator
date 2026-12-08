<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="AWT & Swing Calculator — Java Desktop Grid Calculator with Division-by-Zero Exception Handling." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20%2F%20AWT-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="GridLayout" src="https://img.shields.io/badge/Layout-4x4%20Keypad-00A6D6?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-8B5CF6?style=flat-square&labelColor=050505">
</p>

<h3 align="center">A classic 4x4 grid Java desktop calculator implementing arithmetic operations and explicit division-by-zero exception guards.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-keypad-exception-handling">Keypad & Exception Handling</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Desktop calculators must smoothly handle sequential digit entry, operator state transitions, and unsafe edge cases like dividing by zero.

Implementing a responsive keypad tests layout organization and event routing together:

**How do 16 keypad buttons share one listener while protecting against division by zero?**

---

## ◆ The solution

AWT & Swing Calculator (`simplecaluculator.java`) pairs a `BorderLayout.NORTH` display with a `GridLayout(4, 4)` keypad:

- 16-button keypad (`0`–`9`, `.`, `+`, `-`, `*`, `/`, `=`) routed through a single `ActionListener`
- Stateful operator capture (`num1`, `op`) clearing the display for the second operand
- Explicit division-by-zero protection alerting via `JOptionPane.showMessageDialog`
- `switch (op)` evaluation updating the `JTextField` display immediately

```text
Keypad Click (e.getActionCommand)
       ↓
Digit Accumulation / Operator Store
       ↓
Equals Trigger & Zero-Div Check
       ↓
switch(op) Arithmetic Evaluation
       ↓
Update JTextField Display
       ↺
```

Implemented in `simplecaluculator.java` on the `javacode` branch.

---

## ◆ How it works

<p align="center">
  <b>Enter Digits → Store Operator → Enter Second Value → Guard Zero → Display</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**4x4 Grid Keypad**

Generates 16 buttons dynamically from an array inside `GridLayout(4, 4)`.

</td>
<td width="33%" valign="top">

**Shared Event Handler**

Routes every button click through `actionPerformed(ActionEvent e)` via `getActionCommand()`.

</td>
<td width="33%" valign="top">

**Division Guard**

Intercepts `op.equals("/") && num2 == 0` and displays a safe `JOptionPane` warning.

</td>
</tr>
<tr>
<td valign="top">

**Compact Window**

Runs in a lightweight `250x300` `JFrame` with `EXIT_ON_CLOSE`.

</td>
</tr>
</table>

---

## ◆ Keypad & Exception Handling

`simplecaluculator` demonstrates concise array-driven UI construction and state handling:

- Uses `BorderLayout` for top `display` (`NORTH`) and center button grid (`CENTER`).
- Prevents unsafe division with explicit `JOptionPane` dialog alerts.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/keypad-grid.svg" alt="Array-Driven 4x4 Keypad" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/division-guard.svg" alt="Arithmetic & Zero Guard" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="AWT & Swing Calculator Workflow" width="100%">
</p>

All 16 keypad controls feed one unified `actionPerformed` dispatcher.

---

## ◆ Why AWT & Swing Calculator

A grid calculator is a rite of passage for learning Java layout managers, state machines, and safe arithmetic checks.

**One listener. Sixteen buttons. Protected division.**

---

## ◆ Product

### Display & Grid Frame (`simplecaluculator`)

Initializes `JTextField` display and 4x4 button matrix.

### Action & Arithmetic Logic (`actionPerformed`)

Manages operand state, zero-division guard, and operator switching.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| UI Framework | Java Swing & AWT (`JFrame`, `GridLayout`, `ActionListener`) |
| Source Branch | `javacode` (`simplecaluculator.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="AWT & Swing Calculator System Architecture" width="100%">
</p>

- Source file `simplecaluculator.java` is hosted on the `javacode` branch.

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `simplecaluculator.java` resides:

```bash
git clone https://github.com/pothireddybhavyasri/awt_caluculator.git
cd awt_caluculator
git checkout javacode
javac simplecaluculator.java
java simplecaluculator
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/awt_caluculator**](https://github.com/pothireddybhavyasri/awt_caluculator)

---

## ◆ Built with purpose

> **Small desktop utilities become reliable when every edge case—like dividing by zero—is handled explicitly.**

**One keypad. Clean state. Guarded arithmetic.**
