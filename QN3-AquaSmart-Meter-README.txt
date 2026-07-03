QN3-AquaSmart-Meter

Project Description

This project answers Question Three from the OOP Java revision paper.

The project is based on the AquaSmart prepaid smart water meter system used by Kalangala Infrastructure Services Ltd.

The meter works like this:
- A customer loads water credit using a token.
- The smart meter deducts credit as water is used.
- Each litre costs UGX 50.
- If the credit finishes, the valve closes.
- If a new token is loaded, the valve opens again.

Files Included

1. SmartMeter.java

This file contains the main SmartMeter class.

It has:
- meterId
- creditBalance
- valveOpen

It also has methods for:
- loading a token
- recording water use
- checking the credit balance
- checking if the valve is open

2. Main.java

This file is used to run and test the SmartMeter class.

Run this file in Visual Studio Code to see the output.

File to Run in VS Code

Run this file:

Main.java

How to Run in VS Code

1. Open Visual Studio Code.
2. Click File.
3. Click Open Folder.
4. Choose the folder that contains:

   Main.java
   SmartMeter.java

5. Open Main.java.
6. Right-click inside Main.java.
7. Click Run Java.

How to Run Using Terminal

Open the terminal in the same folder as the two files.

Run:

javac Main.java SmartMeter.java
java Main

Expected Sample Output

Meter ID: MTR001
Opening balance: UGX 500.0
Valve open: true

Water dispensed for 5 litres: true
Balance after 5 litres: UGX 250.0
Valve open: true

Water dispensed for 20 litres: true
Balance after 20 litres: UGX 0.0
Valve open: false

Token loaded. New balance: UGX 1000.0
Valve open after token: true

Short Explanation of the Output

The meter starts with UGX 500 credit.

The first use is 5 litres.
Since each litre costs UGX 50, the cost is UGX 250.
The balance becomes UGX 250.
The valve stays open.

The second use is 20 litres.
The cost would be UGX 1000.
The meter does not have enough credit.
So the balance becomes UGX 0.
The valve closes.

After loading a new token of UGX 1000, the valve opens again.

GitHub Repository Name

QN3-AquaSmart-Meter
