# udemy-selenium-webdriver-and-java
My project from "Selenium Webdriver &amp; Java - Testing using Real Examples" on Udemy - written from scratch and extended for usability.

The purpose of this project is to layer Java scripting in Eclipse with Selenium, TestNG, Maven, Extent Reports and Apache POI libraries to test https://automationtesting.co.uk/ and the test store at https://teststore.automationtesting.co.uk/index.php

It can be imported and run using the latest version of Eclipse and these local resources:
openjdk version "26.0.1" 2026-04-21
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)

(These versions are also specified in my Jenkins tools configuration to executed automated tests.)

The "final" test scripts which use the entire stack are located at:
liveproject2/src/main/java/test.danp.liveproject1/AddRemoveItemBasketTest.java
liveproject2/src/main/java/test.danp.liveproject1/OrderCompleteTest.java
liveproject2/src/main/java/test.danp.liveproject1/ShopLoginTest.java

Some configuration is available in these files:
liveproject2/src/main/java/resources/config.properties
liveproject2/src/main/java/resources/credentials.xlsx

Reports are generated in this folder:
liveproject2/report

Screenshots are generated in this folder:
liveproject2/target/screenshots
