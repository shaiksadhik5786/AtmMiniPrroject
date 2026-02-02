🏦 ATM Simulation Web Application

https://img.shields.io/badge/Java-17-blue

https://img.shields.io/badge/Servlet-5.0-orange

https://img.shields.io/badge/Oracle-XE-green

https://img.shields.io/badge/Tomcat-10-red

https://img.shields.io/badge/Maven-Build-success





A simple ATM Simulation Project built using Java Servlets, JSP, JDBC, and Oracle Database.

This project demonstrates core banking operations such as PIN Generation, Deposit, Withdrawal, and Balance Check with proper validation and user-friendly UI.



📌 Features

\- PIN Generation: Create a new ATM account with card number, PIN, expiry date, and initial balance.

\- Deposit: Add money to your account with validation (min ₹500, max ₹20,000).

\- Withdrawal: Withdraw money with validation (min ₹500, max ₹20,000, sufficient balance check).

\- Balance Check: View your current account balance.

\- Error Handling: Friendly error messages for invalid inputs, wrong PIN, or database issues.

\- UI/UX: Modern styled JSP pages with gradients, animations, and responsive design.



🛠️ Tech Stack

\- Backend: Java Servlets (Jakarta Servlet API)

\- Frontend: JSP, HTML, CSS

\- Database: Oracle XE

\- Server: Apache Tomcat

\- Build Tool: Maven (optional)



📂 Project Structure



ATM-Simulation/

│

├── src/main/java/com/atm/servlet/

│   ├── DbConnector.java

│   ├── CheckBalance.java

│   ├── DepositeServlet.java

│   ├── WithdrawalServlet.java

│   └── PinGenerationServlet.java

│

├── src/main/webapp/

│   ├── index.html                # ATM Options Menu

│   ├── Withdrawal.jsp            # Withdrawal Form

│   ├── Deposite.jsp              # Deposit Form

│   ├── CheckBalance.jsp          # Balance Check Form

│   ├── PinGeneration.jsp         # PIN Generation Form

│   ├── DisplayBalance.jsp        # Balance Display Page

│   ├── Success.jsp               # Reusable Success Page

│   ├── error.jsp                 # Error Page

│   └── style.css                 # Shared Stylesheet

│

└── README.md





⚙️ Setup Instructions

1\. Database Setup

\- Install Oracle XE.

\- Create a user atm with password atm.

\- Run the script below or use db.sql file:

CREATE USER atm IDENTIFIED BY atm;

GRANT CONNECT, RESOURCE TO atm;



CREATE TABLE atm\_user (

&nbsp;   card\_number VARCHAR2(20) PRIMARY KEY,

&nbsp;   password VARCHAR2(20) NOT NULL,

&nbsp;   expiry\_date DATE NOT NULL,

&nbsp;   balance NUMBER(15) DEFAULT 0

);





2\. Configure Tomcat

\- Place .war file in webapps/ or run via IDE.

\- Ensure ojdbc8.jar is in Tomcat lib/.

3\. Run Application

\- Start Tomcat.

\- Open browser: http://localhost:8080/ATM-Simulation/index.html

\- Use the menu to perform operations.



🚀 Future Enhancements

\- Transaction history (mini statement).

\- Password hashing for security.

\- Session management for logged-in users.

\- Responsive design for mobile devices.



👨‍💻 Author

Shaik Sadhik

Passionate about building robust, secure, and user-friendly web applications with Java Servlets and JSP.







