package com.weather.practice_weather_dashboard_greg_w;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import java.util.Scanner;

@SpringBootApplication
public class PracticeWeatherDashboardGregWApplication {

    public static void main(String[] args) {
        int userChoice;
        Scanner scanner = new Scanner(System.in);

        String apiKey = System.getenv("API_KEY");
        String city;
        String url;

        RestTemplate restTemplate = new RestTemplate();

        while (true) {
            System.out.print("1. Kansas City\n2. St. Louis\n3. Charleston\nAny other number: Exit\nEnter your choice: ");
            userChoice = scanner.nextInt();

            if (userChoice == 1) {
                city = "Kansas City";
            } else if (userChoice == 2) {
                city = "St Louis";
            } else if (userChoice == 3) {
                city = "Charleston";
            } else {
                System.out.println("Goodbye!");
                scanner.close();
                break;
            }

            url = "https://api.openweathermap.org/data/2.5/weather?appid=" + apiKey + "&units=imperial&q=" + city;
            Root cityWeather = restTemplate.getForObject(url, Root.class);
            System.out.println("The temperature is " + cityWeather.main.temp + " degrees Fahrenheit. Conditions: " + cityWeather.weather.getFirst().description + ". Humidity is " + cityWeather.main.humidity + "%. Enjoy your day!");
        }
    }
}