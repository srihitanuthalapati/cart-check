# Cart Check

A Java command-line tool that tracks my clothing purchases and shows where my money actually goes.

## The Problem

I shop for clothes across a lot of different stores, both online and in person, and I never have a clear picture of how much I'm actually spending or where it's going. Each store's orders sit in its own app or email thread, so by the end of the month I just have a vague sense that I overspent. I built Cart Check to bring all my clothing purchases into one place so I can set a realistic budget and see where my money really goes.

## How It Works

Cart Check runs in the terminal with a numbered menu. When it starts, it loads saved purchases from `data/purchases.csv` and the monthly budget from `data/budget.txt`. Each new purchase is saved to the CSV right away, so nothing is lost if the program closes. The spending report adds up totals by store, category, and month, and the budget check compares this month's total to the limit and warns you when you're at 80% or over. Bad input like an empty field, a price that isn't a number, or a wrongly formatted date is caught and asked again instead of crashing the program.

![System diagram](docs/diagram.png)

The full feature breakdown is in the [Eisenhower Matrix](docs/eisenhower-matrix.pdf).

The main classes are:

- `Main` runs the menu and reads input with Scanner
- `Purchase` holds one purchase (date, store, item, category, price)
- `PurchaseStore` loads and saves purchases in the CSV file using Apache Commons CSV
- `SpendingReport` adds up totals and prints the category chart
- `Budget` saves the monthly limit and checks spending against it

## Tech Stack

- Language: Java 17
- Libraries: Apache Commons CSV 1.9.0 for reading and writing the CSV file (included in `lib/`), plus java.time for dates, java.text.NumberFormat for dollar amounts, and java.util.Scanner for input
- Tools: Git and GitHub
- Data storage: `data/purchases.csv` for purchases and `data/budget.txt` for the monthly budget. Both are created automatically the first time you save something.

## Setup

You need Java 17 or newer. The Apache Commons CSV jar is already in the `lib/` folder, so there's nothing else to install. Check your Java version with:

```bash
java -version
```

Then clone the repo and compile:

```bash
git clone https://github.com/srihitanuthalapati/cart-check
cd cart-check
javac -cp lib/commons-csv-1.9.0.jar -d out src/*.java
```

Run it on Mac or Linux:

```bash
java -cp "out:lib/commons-csv-1.9.0.jar" Main
```

On Windows, use a semicolon instead of a colon:

```bash
java -cp "out;lib/commons-csv-1.9.0.jar" Main
```

### Example

Adding a purchase (a bad price gets asked again instead of crashing):

```
=== Cart Check ===
1. Add a purchase
2. View spending by store
3. View spending by category
4. View spending by month
5. Set monthly budget
6. View category chart
7. Quit
> 1
Date (YYYY-MM-DD, or press Enter for today): 2026-10-15
Store: Garage
Item: Red Tank Top
Category (like tops, shoes, jeans): tops
Price: $abc
That's not a number. Try something like 24.99
Price: $26
Saved Red Tank Top from Garage.
```

Viewing spending by store:

```
> 2

Spending by store
  Artizia: $60.00
  Garage: $26.00
```

Viewing spending by month with a $400 budget:

```
> 4

Spending by month
  2026-10: $26.00
  2026-11: $60.00

This month: Spent $60.00 of $400.00 (15%)
```

Viewing the category chart:

```
> 6

Spending by category (chart)
  pants      ############################## $60.00
  tops       ############# $26.00
```

## Roadmap

MVP (Do quadrant)

- [x] Add a purchase from the terminal (store, item, category, price, date)
- [x] Save all purchases to a CSV file and load them back on startup
- [x] Show spending totals by store, category, and month
- [x] Set a monthly budget and warn when spending is close to or over it
- [x] Validate input so a bad price or date doesn't crash the program

Schedule (V2.0+)

- [x] Text-based bar charts of spending by category in the terminal
- [ ] Edit or delete a purchase you entered by mistake
- [ ] Import purchases in bulk from a CSV exported from a store or bank
- [ ] Month-over-month comparison ("you spent 30% more than October")
- [ ] Cost-per-wear tracking by logging how often you wear each item

## What Changed From the Plan

I originally planned to use Gradle and JUnit. While building, I switched to plain `javac` with the Apache Commons CSV jar kept in `lib/`, so the project runs with nothing to install except Java. The budget is saved in `data/budget.txt` instead of a properties file.

## Project Structure

```
cart-check/
├── src/                # Program code (Main, Purchase, PurchaseStore, SpendingReport, Budget)
├── lib/                # Apache Commons CSV jar
├── data/               # purchases.csv and budget.txt, created when you first save
├── docs/               # Eisenhower Matrix, system diagram
└── README.md
```

## Demo

[Video walkthrough](https://youtu.be/mSKHllUH008)

## Author

Srihita Nuthalapati, [GitHub](https://github.com/srihitanuthalapati)
