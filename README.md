# BoilerWatch

An automation tool that scrapes the West Lafayette Daily Crime Log at 5:00 AM and emails the latest report, if any, to the user.

## How It Works

1. CrimeLogScraper at 5:00 AM scrapes the West Lafayette Daily Crime Log and filters to see if there is a new recent report.
2. If there is a new recent report, it writes it into savedCrimeLog.txt.
3. CrimeLogSender emails savedCrimeLog.txt as an attachment, with your Gmail account, back to your own Gmail via Gmail SMTP.

## Project Goal

The goal of this project is to automate the process of checking the West Lafayette Campus Daily Crime Log so users can just check their emails when the program has identified that there is new information. 

## MVP Scope

The core functionality of this project is to fetch the most recent crime log, extract the HTML, and print the logs for the user to read.

## Future Plans

Implement the ability to attempt to send and properly format an email at a regular interval as long as recent data is provided. Allow the user to choose what time they would receive the email update. Support other emailing services.

## Tech Stack

I will be writing the code in Java, and the build tool will be Maven. I will use the Jakarta Mail, HttpClient, and Jsoup libraries. I plan to extract data from the West Lafayette Daily Crime Log by scraping their website. I also plan on storing this data on savedCrimeLog.txt.

## Setup

1. Clone the repo
2. Create a Gmail app password, name it "BoilerWatch," and copy the given password
3. Copy the "config.example.properties" to a new file named "config.properties" in the project root, and paste the password into the config file without spaces, including your email in the respective places.
4. Run and keep it running.

## Examples of things to expect

1. If you see an "email sent" in the terminal, that means your chosen email was sent the most recent crime log.

2. Example output of a crime log in the terminal and in the savedCrimeLog.txt file:
    Wednesday, November 18, 2026
    Theft | 2026PU01663 | 11/16/26 1:30 PM | 11/17/26 4:34 PM | Memorial Mall
    Sexual Assault | CSA | Unknown November 2026 | 11/17/26 9:35 PM | 1100 Blk 3rd St

## Road Map

-[x] Scrape the West Lafayette Daily Crime Log
-[x] Print most recent entry to terminal
-[x] Print most recent entry to a text file
-[x] Email the text file via Gmail
-[] Support other email types
-[] Let user choose the time of day
