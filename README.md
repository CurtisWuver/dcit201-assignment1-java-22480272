# DCIT 201 - Assignment 1 (Object-Oriented Programming in Java)

Name: Curtis Kafui Wuver
Student ID: 22480272
Repository: https://github.com/CurtisWuver/dcit201-assignment1-java-22480272

## How to run

Each question has its own folder and compiles on its own. Go into the folder and run:

```
javac *.java
java WalletTest        # q1-encapsulation
java VehicleTest       # q2-inheritance
java PayrollTest       # q3-polymorphism
java NotificationTest  # q4-abstraction
```

I compiled and ran everything with OpenJDK 17.

## Question 1: Encapsulation (Mobile Money Wallet)

### Output

```
Deposits:
deposit 1200.00 -> true
deposit 0.00 -> false

Withdrawals:
withdraw 200.00 with wrong PIN 0000 -> false
withdraw 200.00 with PIN 1234 -> true
withdraw 50000.00 more than balance -> false

Daily limit:
deposit 10000.00 -> true
withdraw 4000.00 -> true
withdraw 1500.00 would pass the limit -> false

Transfers:
transfer to null wallet -> false
transfer to same wallet -> false
transfer 500.00 to Kofi -> true

PIN change:
changePin with wrong old PIN -> false
changePin to 2 digits -> false
changePin 1234 to 4567 -> true
withdraw 100.00 with old PIN 1234 -> false
withdraw 200.00 with new PIN 4567 -> true
withdraw 300.00 transfer already counted -> false

Invalid constructor arguments:
IllegalArgumentException: Invalid phone number
IllegalArgumentException: Invalid PIN

Wallets at the end:
Ama Mensah (024****567): GHS 6300.00
Kofi Boateng (050****543): GHS 500.00
Ama transactions: 6
Kofi transactions: 1
```

### Why there is no setBalance() and no getPin()

All the rules about money sit inside deposit(), withdraw() and transfer(). If the class had a setBalance(), any code holding a wallet could call wallet.setBalance(1000000) and skip every check in one line. The amount check, the balance check, the daily limit and the transaction count would all be bypassed, so the balance would stop being something the class protects and become just a number it stores.

getPin() is left out for the same reason. The PIN is what lets someone spend the money and nothing outside the class needs to read it. Only withdraw() and changePin() compare it, and they can read the field directly because they are already inside the class. There is no setter for the PIN either. The only way to change it is changePin(), which first checks the old PIN and then checks that the new one is 4 digits.

If balance was public, a program could set it to anything, even a negative number, or add money without ever calling deposit(). Setting withdrawnToday back to 0 would make the daily limit useless. transactionCount would mean nothing because it could be edited directly. And since any object with a reference to the wallet could change the balance, you could not say who changed it or when. Keeping the fields private and making every change go through the methods is what stops all of that.

## Question 2: Inheritance (Transport Fares)

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

Vehicle holds what every vehicle has: registration number, capacity, base fare, RATE_PER_KM and the normal calculateFare(). Trotro and Taxi extend Vehicle directly and change the fare. IntercityBus extends Vehicle and adds a company, so VipBus extends IntercityBus and gets the company field, getCompany() and IntercityBus's getDetails() without writing any of it again. Taxi does not take a capacity in its constructor because a taxi always seats 4, so it passes 4 to super.

### Output

```
Fares for a 20.0 km trip:
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare: GHS 19.5
Reg: GE-4521-23 | Capacity: 4 | A/C: yes
Fare: GHS 38.4
Reg: GT-7788-22 | Capacity: 4 | A/C: no
Fare: GHS 32.0
Reg: GR-9900-24 | Capacity: 45 | Company: VIP Jeoun
Fare: GHS 42.0
Reg: GR-2211-24 | Capacity: 30 | Company: STC | Wi-Fi: yes
Fare: GHS 63.0
Reg: GR-2212-24 | Capacity: 30 | Company: STC | Wi-Fi: no
Fare: GHS 63.0
```

### Overriding getRegistrationNumber() in Taxi

I put this in Taxi to see what would happen:

```java
@Override
public String getRegistrationNumber() {
    return super.getRegistrationNumber();
}
```

This is the error from javac:

```
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared final in Vehicle, and a final method cannot be overridden by any subclass. The compiler stops at that point so Taxi will not compile at all. I think it is final because a plate number does not change for the life of the vehicle. If a subclass could change what that method returns, code holding a Vehicle could get a plate number that is not real, like a taxi reporting a different number to avoid a fare. The field is private as well, so that final method is the only way to read it. To fix the error you remove the override and call the inherited method.

## Question 3: Polymorphism (Staff Payroll)

### Output

```
Staff list:
SAL741 | Nana Adjei | Salaried | GHS 4800.0
HE583 | Efua Asante | Hourly | GHS 3204.0
CE290 | Sadia Yakubu | Commission | GHS 4020.0
IN614 | Joel Tetteh | Intern | GHS 1200.0

Total payroll: GHS 13224.0

Bonus for Sadia Yakubu:
10 percent bonus: GHS 402.0
7.5 percent bonus: GHS 301.5

Description of each staff:
Nana Adjei is on a fixed amount
Efua Asante is hourly and worked 172 hours
Sadia Yakubu is on commission and sold GHS 42000.0 worth of goods
Joel Tetteh is on a fixed amount
```

### Compile-time and run-time polymorphism

Compile-time polymorphism is the two Payroll.calculateBonus methods. One takes a single Employee and the other takes an Employee and a double percent. The compiler decides which one to call by counting the arguments in the call. Payroll.calculateBonus(staff[2]) goes to the one argument version and Payroll.calculateBonus(staff[2], 7.5) goes to the two argument version. Same name, different parameter list, and it is sorted out while compiling.

Run-time polymorphism is calculatePay() and getRole(). totalPayroll loops over an Employee[] and calls staff[i].calculatePay(). At that line the compiler only knows the element is an Employee, so it only checks that Employee has calculatePay(). Which version runs is decided later by the object sitting in the array. For staff[1], which is an HourlyEmployee, it runs the hourly version with the 1.5 overtime rate. For staff[2], which is a CommissionEmployee, it runs the version that adds the commission. That is method overriding, and the decision waits until run time.

### Why each employee prints the correct role

The array is Employee[], so every variable in the loop is only an Employee reference. The object behind it is still a full HourlyEmployee or Intern though. Employee's toString() does not print the fields directly. It calls getRole() and calculatePay(), and both are overridden in the subclasses, so the calls reach the version belonging to the real object. The reference type does not decide this, only the object does. That is why one loop prints Salaried, Hourly, Commission and Intern without any instanceof. None of the subclasses override toString(), so println(staff[i]) uses the one from Employee, and the role and pay inside it come out different for each object.

## Question 4: Abstraction (Student Notification Service)

### Output

```
Sending all notifications:
SMS to 0241234567: Your results are ready. Log in... | Cost: GHS 0.05
SMS to 0209876543: Dear student, the Faculty of S... | Cost: GHS 0.10
Email to ama.mensah@st.ug.edu.gh: Reminder: DCIT 201 lab session... | Cost: GHS 0.00
Email failed: invalid recipient ama.mensah@stug
Push to tok_9f3ab2c7d1e4: Assignment 1 is due tonight at... | Cost: GHS 0.00
Push failed: invalid recipient tok_12345

Total cost: GHS 0.15

Scheduling for 2026-12-28 09:00:
SMS to 0241234567 scheduled for 2026-12-28 09:00
SMS to 0209876543 scheduled for 2026-12-28 09:00
Email to ama.mensah@st.ug.edu.gh scheduled for 2026-12-28 09:00
Email to ama.mensah@stug skipped: invalid recipient
Push to tok_9f3ab2c7d1e4 cannot be scheduled
Push to tok_12345 skipped: invalid recipient
```

### Trying new Notification(...) in main

I added this line:

```java
Notification n = new Notification("0241234567", "hello");
```

javac says:

```
Demo.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "hello");
                         ^
1 error
```

Notification is abstract so it cannot be used with new. It declares getChannel(), isValidRecipient() and getCost() but gives no body for any of them. An object of that type would not know how to send, validate or price anything, so Java refuses to create it.

### Why Notification is an abstract class and Schedulable is an interface

Notification is an abstract class because the three channels share real code, not just method names. It holds the recipient and message fields, the constructor, the getters and send(). send() checks the recipient, cuts the message to 30 characters, adds the three dots when it is longer, and adds the cost. All three channels use that same method, so it is written once. An interface cannot have private fields, a constructor or a final method like send(), so moving send() into the interface would mean writing that logic again in each class. With the abstract class each subclass only fills in the parts that differ.

Schedulable is an interface because scheduling is a separate ability that only some of the classes should have. SmsNotification and EmailNotification can be scheduled and PushNotification cannot, so it should not be forced to carry a schedule() method it has nothing to do with. An interface can be added to just the classes that need it, and I can check for it with instanceof. A class can also implement several interfaces but extend only one class, so keeping scheduling separate leaves the channels free to extend Notification and still take on other abilities later. In scheduleAll() I only need the Schedulable type to call schedule(), so the service does not care which channel it is.

## AI tools statement

There was the use of an ai tool in doing this assignment, google gemini was used to help understand certain concepts better and proofread the code in search of any missed errors, as well as providing options to make the code more concise.
