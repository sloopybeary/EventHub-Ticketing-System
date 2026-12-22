# EventHub Ticketing System

A desktop ticket booking app built with **Java Swing**. Users log in, pick an event, choose ticket add-ons, pay with their preferred method and get a receipt. Every booking is saved to a file, so the booking history is still there the next time the app opens.

<p align="center">
  <img src="docs/hero.png" alt="EventHub booking flow: login, choose event, book tickets, pay, receipt" width="900">
</p>

> Group project for **BIT33803 Java Programming**, Faculty of Computer Science and Information Technology (FSKTM), Universiti Tun Hussein Onn Malaysia (UTHM).

---

## Booking Flow

<p align="center">
  <img src="docs/flow.gif" alt="Animated walkthrough of the EventHub booking flow" width="570">
</p>

| Step | Screen | What happens |
|---|---|---|
| 1 | Login | Username and password check, with an error message for wrong details |
| 2 | Dashboard | Choose an event from a drop-down list, or log out |
| 3 | Booking | Enter the ticket quantity, add parking (+RM10) or a meal voucher (+RM20), and calculate the total |
| 4 | Payment | Pay by online banking, e-wallet or credit card |
| 5 | Receipt | A receipt with a random booking ID, plus the full booking history |

### Ticket prices

| Event | Price per ticket |
|---|---|
| Music Festival | RM 120 |
| Sports Championship | RM 100 |
| Tech Conference | RM 80 |
| Food Carnival | RM 40 |

---

## Screenshots

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/01-login.png"><br><sub><b>Login</b></sub></td>
    <td align="center" width="33%"><img src="docs/screenshots/02-dashboard.png"><br><sub><b>Choose an event</b></sub></td>
    <td align="center" width="33%"><img src="docs/screenshots/03-booking.png"><br><sub><b>Ticket booking</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/04-payment.png"><br><sub><b>Payment method</b></sub></td>
    <td align="center"><img src="docs/screenshots/05-receipt.png"><br><sub><b>Receipt and booking history</b></sub></td>
    <td align="center"><img src="docs/class-diagram.png" width="180"><br><sub><b>Class diagram</b></sub></td>
  </tr>
</table>

---

## Java Concepts Used

- **Swing GUI:** `JFrame`, `JLabel`, `JTextField`, `JPasswordField`, `JComboBox`, `JCheckBox`, `JRadioButton`, `JTextArea`, `JList` and `JOptionPane`
- **Event handling:** button `ActionListener`s move the user from one form to the next
- **Object-oriented design:** one class per screen, plus a shared `BookingData` class that carries the booking between forms
- **Collections:** an `ArrayList` holds the booking history
- **File handling:** `FileWriter` and `BufferedReader` save and load `booking_history.txt`
- **Input validation:** pop-up messages for a wrong login or a missing payment method

---

## Project Structure

```text
src/
├── LoginForm.java       Login screen (entry point)
├── DashboardForm.java   Event selection
├── BookingForm.java     Quantity, add-ons and total
├── PaymentForm.java     Payment method
├── ReceiptForm.java     Receipt and booking history
└── BookingData.java     Shared booking data and file storage
nbproject/, build.xml    NetBeans project files
```

---

## How to Run

1. Open the project folder in **Apache NetBeans** (JDK 21).
2. Press **Run Project**. The app starts at `LoginForm`.

Demo login: username `admin`, password `1234`. This is a sample account for the assignment only.

---

## Team (Group 12, Section 2)

- Afrina Farzana Binti Azaruddin
- Aidilynn Balqis Binti Haris
- Balqees Humaira Binti Khairil Ashram
- Nur Aqilah Maisarah Binti Zamri
- Nur Amalin Nabila Binti Azman
- **Siti Aisyah Hanis Binti Mohd Yusof**

Lecturer: Sir Mohd Zaki Bin Mohd Salikon
