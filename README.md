# Coding Assignment: Mystic Waves, CargoCraft Fleet, and Frontend Login Page

This repository contains solutions for three programming tasks completed in Java and React. The tasks involve calculating magical energy sequences, analyzing fleet propulsion units, and building a responsive login page.

## Overview

1. **Mystic Waves**: Calculates the total magical energy of alternating waves given a value `x` and number of waves `n`.
2. **CargoCraft Fleet**: Determines possible numbers of Type A (4 propulsion units) and Type B (6 propulsion units) crafts to match a given total propulsion value `n`.
3. **Frontend Login Page**: React-based login page with email and password validation, welcome message, and logout functionality.

## Mystic Waves (Java)

**Description**  
Given an integer `x` and number of waves `n`, the program calculates the total energy of a sequence of alternating waves: `x, -x, x, -x, ...`.

**Input:**
- First line: number of test cases `t`
- Next `t` lines: integers `x` and `n`

**Output:**
- Total energy for each test case

**Setup & Run:**
```bash
cd A
cd src
javac Main.java
java Main

```

## CargoCraft Fleet (Java)

**Description**

Calculates the minimum and maximum number of crafts that can form a fleet with a given number of propulsion units.

Type A: 4 propulsion units

Type B: 6 propulsion units

If no combination is possible, outputs -1.


**Setup & Run:**
```bash
cd B
cd src
javac Main.java
java Main

```


## Frontend Login Page (React)

**Description**

A responsive login page with frontend validation.

Features:

Email validation against a predefined list (e.g., ["test@example.com
"])

Password validation (8–16 characters, at least one uppercase, lowercase, number, and symbol)

Error messages for invalid credentials

On successful login: displays Welcome, [user email]! and a logout button returning to login page

Fully responsive for desktop and mobile
**Setup & Run:**
```bash
cd C
cd login-page
npm install
npm start


```
**Sample Credentials:**
- email: user@solumedic.com.au, password: User@1234 ,
- email: admin@solumedic.com.au, password: Admin@1234



## Author

- [@Abishan Parameswaran](https://github.com/deb-abi/solum-clinic-technical-test)


