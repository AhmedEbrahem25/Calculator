#  Calculus Tools Suite v1.0



A desktop application for calculating Maclaurin series expansions for common mathematical functions using a graphical user interface (GUI) built with Python's Tkinter library.![Language](https://img.shields.io/badge/language-Python%20%7C%20Java-blue)

![License](https://img.shields.io/badge/license-MIT-green)


## Screenshots

Below are some screenshots of the Maclaurin Calculator in action:


# Math Project

![Language](https://img.shields.io/badge/language-Python%20%7C%20Java-blue)
![License](https://img.shields.io/badge/license-MIT-green)
![Status](https://img.shields.io/badge/status-stable-brightgreen)

---

## Overview

**Math Project** is a professional, modular suite for advanced mathematics, split into two main tools:

### 1. Maclaurin Series Calculator
*Python GUI (Tkinter)*

- Calculate Maclaurin series expansions for:
  - $e^x$
  - $\sin(x)$
  - $\cos(x)$
  - $\ln(1+x)$
- User-friendly interface with input validation
- Adjustable number of terms and $x$ value
- Real-time result display

### 2. Reduction Formula Solver
*Java CLI Tool*

- Step-by-step reduction of trigonometric integrals:
  - $\int \sin^n(x)\,dx$
  - $\int \cos^n(x)\,dx$
  - $\int \tan^n(x)\,dx$
  - $\int \sec^n(x)\,dx$
- Prints the full reduction process for educational clarity

---

## Project Structure

```
Math Project/
│
├── Maclaurin/
│   ├── Calculator.py
│   ├── Maclaurin-v2.py
│   └── Main.java
│
├── ReductionFormul/
│   └── ReductionFormul.java
│
├── resources/
│   └──  ...png
│
├── LICENSE
└── README.md
```

---

## Screenshots

<p align="center">
  <img src="resources/mac-v1.png" alt="Screenshot 1" width="400"/>
  <img src="resources/res.png" alt="Screenshot 2" width="400"/>
  <img src="resources/mac-v2.png" alt="Screenshot 3" width="400"/>
  <img src="resources/red.png" alt="Screenshot 4" width="400"/>
</p>

---

## Getting Started

### Prerequisites
- **Python 3.x** (for Maclaurin)
- **Tkinter** (included with Python)
- **Java JDK 8+** (for ReductionFormul)

### Installation
1. Clone the repository:
  ```sh
  git clone https://github.com/AhmedEbrahem25/Calculator.git
  cd Calculator
  ```

---

## Usage

### Maclaurin Series Calculator
1. Go to the Maclaurin directory:
  ```sh
  cd Maclaurin
  ```
2. Run the GUI:
  ```sh
  python Maclaurin-v2.py
  ```
3. Enter $x$ ($0 < x \leq 1$), number of terms (max 85), select a function, and click **Calculate**.

### Reduction Formula Solver
1. Go to the ReductionFormul directory:
  ```sh
  cd ../ReductionFormul
  ```
2. Compile and run:
  ```sh
  javac ReductionFormul.java
  java ReductionFormul
  ```

---

## Maclaurin Series Formulas

- $e^x = \sum_{n=0}^{\infty} \frac{x^n}{n!}$
- $\sin(x) = \sum_{n=0}^{\infty} (-1)^n \frac{x^{2n+1}}{(2n+1)!}$
- $\cos(x) = \sum_{n=0}^{\infty} (-1)^n \frac{x^{2n}}{(2n)!}$
- $\ln(1+x) = \sum_{n=1}^{\infty} (-1)^{n+1} \frac{x^n}{n}$

---

## Contribution

Contributions, issues, and feature requests are welcome! Please open an issue or submit a pull request.

---

## License

Distributed under the MIT License. See [LICENSE](LICENSE) for details.

---

## Author

- Ahmed Ebrahem
  - [GitHub](https://github.com/AhmedEbrahem25)