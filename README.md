What the Code Does (Step-by-Step)
1.	Browser Launch
•	Opens Chrome browser
•	Navigates to the InvoicePlane demo URL
•	Maximizes window
•	Sets implicit wait
2.	Login and Client Creation
•	Logs in using admin credentials
•	Creates a dynamic client using:
String Name = "Yogeshwaran_" + System.currentTimeMillis();
•	Fills client details (address, contact info, country, language)
•	Clicks Save
•	Verifies success message
•	Searches client in View Clients page
This ensures the client is successfully created and visible in the system.
3.	Invoice Creation
•	Creates a new invoice for the generated client
•	Adds 2 products
•	Sets quantity, unit price, discount, and tax (19%)
•	Saves invoice
Then it:
•	Calculates expected subtotal, discount, tax, and total using Java
•	Extracts total value from UI
•	Converts European currency format (example: 6.664,00)
•	Compares UI total with calculated total using assertion
This ensures invoice calculations are correct without hardcoded validation.
4.	Partial Payment
•	Changes invoice status
•	Navigates to Payments
•	Enters partial payment amount
•	Saves payment
This ensures partial payment is accepted and processed.
5.	Complete Payment
•	Adds remaining balance amount
•	Saves payment
This ensures invoice becomes fully paid.
6.	Reports Verification
•	Navigates to Reports → Payment History
•	Filters by date
•	Checks payment records
This ensures payments are reflected correctly in reports.

