# Mini Trading Platform 📈

This repository contains the complete implementation of **Assignment 1: Mini Trading Platform** for the **Advanced Programming (CO2039)** course at **Ho Chi Minh City University of Technology (HCMUT)**.

**Original Assignment Author:** MEng. Tran Truong Tuan Phat

## 📖 Project Overview
The Mini Trading Platform is a Java-based financial system designed to manage diverse financial instruments such as equities, fixed-income securities, and derivative contracts. The project synthesizes advanced Object-Oriented Programming (OOP) concepts including class hierarchies, abstract classes, interfaces, generics, and multiple design patterns to ensure a clean separation of concerns and system extensibility.

## 🏗️ Architecture & Features

The project is structured into 5 distinct parts, each solving a specific architectural problem:

### Part A: Instrument Hierarchy (OOP & Polymorphism)
* Implemented a robust class hierarchy with `Instrument` as the abstract base class.
* Concrete classes include `Stock`, `Bond`, and a `Derivative` family (`Option`, `Future`).
* Each instrument independently calculates its specific `riskScore()` and identifies its `assetClass()` via polymorphism.

### Part B: Interfaces & Strategy Pattern
* **Interfaces:** Implemented `Tradeable` and `Priceable` to define market presence and price fluctuation capabilities.
* **Strategy Pattern:** Created a `PricingStrategy` interface to allow runtime-swappable pricing models. 
    * `SimplePricingStrategy`: Applies a flat 5% premium.
    * `RiskAdjustedPricingStrategy`: Dynamically scales the premium based on the instrument's risk score.

### Part C: Portfolio Management (Observer Pattern)
* **Observer Pattern:** Implemented `Observable<T>` and `Observer<T>` interfaces to decouple UI/logging from the core logic.
* `Portfolio` acts as the observable subject, managing a list of `Position` objects.
* Automatically broadcasts events (`ADDED`, `REMOVED`, `REVALUED`) to registered observers whenever the portfolio changes.

### Part D: Generic Risk Analysis (Generics)
* Developed a `RiskAnalyzer<T extends Instrument>` class using bounded generics.
* Performs statistical analysis (average risk, highest/lowest risk, risk threshold filtering) on any collection of financial instruments while ensuring type safety.

### Part E: Tax Reporting (Visitor Pattern)
* **Visitor Pattern:** Implemented to add new analytical capabilities (tax reporting) without modifying the core instrument hierarchy.
* `InstrumentVisitor` defines overloaded `visit()` methods.
* `TaxReportVisitor` traverses the portfolio, applying specific tax rates using double dispatch: 15% for Stocks, 30% for Bonds, and 20% for Derivatives.

## 🛠️ Technologies Used
* **Language:** Java
* **Core Concepts:** OOP, Generics, Interfaces, Exception Handling.
* **Design Patterns:** Strategy, Observer, Visitor.

## 🚀 How to Run
1. Clone this repository:
   ```bash
   git clone [https://github.com/DatVo975/LTNC_252.git](https://github.com/DatVo975/LTNC_252.git)
