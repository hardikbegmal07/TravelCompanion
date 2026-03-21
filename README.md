# Travel Companion – Smart Unit Converter Application


## 1. Project Overview

Travel Companion is an Android-based mobile application designed to help users perform quick and accurate unit conversions across multiple domains such as currency, temperature, and fuel measurements.

The application focuses on **simplicity, usability, and accuracy**, providing a smooth user experience while applying fundamental Android development principles.


## 2. Objectives

* To develop a user-friendly mobile application for unit conversions
* To implement reliable **input validation and error handling**
* To design a modular and maintainable code structure
* To apply core Android development concepts in a practical scenario


## 3. Features

### 🔹 Core Functionalities

* **Currency Conversion**

  * USD, AUD, EUR, JPY, GBP

* **Temperature Conversion**

  * Celsius, Fahrenheit, Kelvin

* **Fuel Conversion**

  * MPG, KM/L, Gallon, Liter, Nautical Mile, Kilometer


### 🔹 Additional Features

* Real-time input validation
* Prevention of invalid or negative inputs (where applicable)
* Dynamic UI updates based on selected category
* Clean and responsive user interface
* Automatic keyboard dismissal on button click


## 4. System Design

The application is designed using a **layered structure**, where different components are organized based on their responsibilities. This improves readability, maintainability, and scalability.

### Application Layers

#### 1. User Interface Layer

* `MainActivity`
* Handles user interactions and displays results

#### 2. Logic Layer

* `CurrencyConverter`
* `TemperatureConverter`
* `FuelConverter`

These classes contain the core logic required to perform different types of conversions.

#### 3. Data Representation Layer

* `ConversionResult` – Stores the converted value and unit
* `UnitType` – Enum used for defining supported units

#### 4. Utility Layer

* `ValidationUtils` – Provides helper methods for input validation and error handling


## 5. Project Structure

```
com.example.travelcompanion
│
├── ui
│     MainActivity.java
│
├── converters
│     CurrencyConverter.java
│     TemperatureConverter.java
│     FuelConverter.java
│
├── model
│     ConversionResult.java
│     UnitType.java
│
├── utils
│     ValidationUtils.java
```


## 6. Technologies Used

| Technology  | Purpose                   |
| ----------- | ------------------------- |
| Java        | Core programming language |
| Android SDK | Application development   |
| ViewBinding | Safe UI interaction       |


## 7. Key Implementation Details

* **Enum-Based Unit Handling:**
  `UnitType` is used to avoid string mismatches and ensure type safety.

* **Modular Design:**
  Conversion logic is separated into different classes for better organization.

* **Input Validation:**
  Ensures only valid and meaningful data is processed.

* **User Experience Enhancements:**
  Includes real-time validation and keyboard handling for smoother interaction.


## 8. Testing & Validation

The application was tested using various input scenarios to ensure correctness and stability:

* Valid numeric inputs
* Invalid and non-numeric inputs
* Empty input fields
* Same unit selection cases
* Negative value handling (restricted where required)
  

## 9. Limitations

* Currency conversion uses **fixed rates** (no real-time updates)
* Limited number of supported conversion categories
* No data persistence or history tracking

<img src="https://github.com/user-attachments/assets/aa17557c-6078-4ffc-8003-d7bbec3c2a6d" width="300" />


## 10. Conclusion

The Travel Companion application successfully demonstrates the development of a functional and user-friendly Android application. It highlights the importance of structured coding, proper validation, and modular design in building reliable mobile applications.



## 11. References

* Android Developer Documentation
* Java Official Documentation

