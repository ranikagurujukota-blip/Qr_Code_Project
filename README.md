# 🚗 QR Code-Based Smart Vehicle Parking Management System

## 📌 Project Overview

The **QR Code-Based Smart Vehicle Parking Management System** is a Java-based desktop application developed using Java Swing. It helps manage vehicle entry, parking records, QR code generation, vehicle exit, and parking fee calculation.

The system generates a QR code when a vehicle enters the parking area and records its entry time. During exit, the system calculates the parking duration and automatically determines the parking fee based on the hourly rate.

This project aims to simplify parking management, reduce manual work, and provide an efficient way to maintain vehicle parking records.

## 🎯 Objectives

- Automate vehicle entry and exit management.
- Generate QR codes for vehicle entry details.
- Maintain active parking records using HashMap.
- Prevent duplicate vehicle entries.
- Monitor parking capacity.
- Calculate parking duration and parking charges automatically.
- Reduce manual effort in parking management.

## ✨ Features

- **QR Code Generation:** Generates a QR code containing vehicle number and entry time.
- **Vehicle Entry Management:** Records vehicle details and entry timestamp.
- **Vehicle Exit Processing:** Processes vehicle exit using the registered vehicle number.
- **Automatic Fee Calculation:** Calculates parking fees based on parking duration.
- **Parking Capacity Management:** Supports up to 50 vehicles.
- **Duplicate Entry Prevention:** Prevents the same vehicle from entering twice without exiting.
- **Real-Time Parking Records:** Maintains currently parked vehicles in memory.
- **User-Friendly Interface:** Simple graphical interface developed using Java Swing.
- **Activity Log:** Displays entry, exit, QR generation, and fee details.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| AWT | GUI components and image handling |
| HashMap | Active vehicle record management |
| LocalDateTime | Entry and exit timestamp |
| Duration | Parking duration calculation |
| QR Server API | QR code image generation |
| ImageIO | Loading QR code images |
| DecimalFormat | Formatting parking fees |

## ⚙️ System Requirements

- Java JDK 8 or above
- Any Java IDE (VS Code, IntelliJ IDEA, Eclipse, or NetBeans)
- Internet connection for QR code generation
- Windows / Linux / macOS

## 📂 Project Structure

```text
QR-Code-Based-Smart-Vehicle-Parking/
│
├── SmartParkingEntryQR.java
└── README.md
```

## 🚀 How to Run the Project

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

### Step 2: Open the Project

Open the downloaded project folder in VS Code or any Java IDE.

### Step 3: Compile the Java Program

```bash
javac SmartParkingEntryQR.java
```

### Step 4: Run the Application

```bash
java SmartParkingEntryQR
```

### Step 5: Use the Application

1. Enter the vehicle number in the Entry field.
2. Click **Generate Entry QR**.
3. The system records the entry time and displays the QR code.
4. Enter the vehicle number in the Exit field when the vehicle leaves.
5. Click **Process Exit**.
6. The system calculates parking duration and displays the parking fee.

## 🧠 Algorithms and Techniques

### 1. HashMap-Based Vehicle Storage

A HashMap stores vehicle numbers and their corresponding parking records. It provides efficient insertion, retrieval, and removal of active vehicle information.

### 2. QR Code Generation

The vehicle number and entry timestamp are combined into QR content and encoded into a URL. The QR Server API generates the QR code image, which is displayed in the application.

### 3. Parking Slot Management

The system checks the number of active parking records against the maximum capacity of 50 slots. Entry is permitted only when parking space is available.

### 4. Time Difference Calculation

The Duration class calculates the difference between vehicle entry and exit timestamps. Parking time is rounded up to the next hour, with a minimum charge of one hour.

### 5. Automatic Fee Calculation

The parking fee is calculated using:

**Parking Fee = Charged Hours × ₹20**

## 💰 Parking Fee Structure

| Parking Duration | Fee |
|---|---:|
| Up to 1 Hour | ₹20 |
| 1–2 Hours | ₹40 |
| 2–3 Hours | ₹60 |
| 3–4 Hours | ₹80 |
| Every Additional Hour | ₹20 |

## 🔄 Application Workflow

```text
       Start Application
              |
              v
       Enter Vehicle No.
              |
              v
       Check Availability
              |
       +------+------+
       |             |
   Slot Full     Slot Available
       |             |
   Reject Entry      v
              Record Entry Time
                     |
                     v
              Generate QR Code
                     |
                     v
              Vehicle Parking
                     |
                     v
              Enter Vehicle No.
                     |
                     v
               Process Exit
                     |
                     v
           Calculate Parking Time
                     |
                     v
             Calculate Parking Fee
                     |
                     v
            Remove Active Record
                     |
                     v
                  End
```

## 🔮 Future Enhancements

- QR-based vehicle exit verification.
- Database integration for permanent parking records.
- Real-time parking slot availability display.
- Online payment integration using UPI.
- Admin login and authentication.
- Parking history and report generation.
- Mobile application integration.
- Support for multiple parking areas.

## 👩‍💻 Author

**Ranika Gurujukota**

GitHub: [ranikagurujukota-blip](https://github.com/ranikagurujukota-blip)

## 📄 License

This project is developed for educational and academic purposes. It can be modified and enhanced for further learning and development.
