This project is an automation framework designed for UI testing for booking website.

**Prerequisites**

Before running the tests, ensure you have the following dependencies:


- Selenium WebDriver
- Java
- Maven
- TestNG
- Browser: Chrome


**Installation & Setup**

git clone <https://github.com/MahmoudHesham94/BookingWebsite-Framework.git>



**Running Tests**

Simply run testNG.xml file from IDE 



**Key points in this project**

1- The test case cover the E2E user journey from entering hotel location and dates then leaving for chechout page

2- The test asserts on booking dates are as entered in the first step

3- The test asserts that the hotel name at the final registration page is the same name in the json file

4- The data are stored in json files for data driven testing




**Project Structure**



├── src

│   ├── main

│   │   ├── java

│   │   │   ├── Pages/           # Page Object classes

│   │   │   ├── Utilities/       #  Read json files , etc..

│   │   └── resources/           # Test data (JSON files)

│   │

│   └── test

│       ├── java


│       │   ├── Tests/          # Test classes


│
├── pom.xml                     # Maven dependencies

├── testng.xml                  # Test suite configuration


