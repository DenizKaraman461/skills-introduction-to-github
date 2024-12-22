import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class SE115Maps {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java Main <input_file> <output_file>");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];

        int lineNumber = 1;

        try (Scanner readInput = new Scanner(Paths.get(inputFile));
             FileWriter outputWriter = new FileWriter(outputFile)) {

            try {
                int cityCount = Integer.parseInt(readInput.nextLine().trim());
                lineNumber++;

                String[] cityNames = readInput.nextLine().trim().split(" ");
                if (cityNames.length != cityCount) {
                    throw new IllegalArgumentException("Mismatch between city count and city names.");
                }
                lineNumber++;

                City[] cities = new City[cityCount];
                for (int i = 0; i < cityCount; i++) {
                    cities[i] = new City(cityNames[i]);
                }

                int routeCount = Integer.parseInt(readInput.nextLine().trim());
                lineNumber++;

                Route[] routes = new Route[routeCount];
                for (int i = 0; i < routeCount; i++) {
                    String[] routeData = readInput.nextLine().trim().split(" ");
                    lineNumber++;

                    if (routeData.length != 3) {
                        throw new IllegalArgumentException("Invalid route format.");
                    }

                    City city1 = new City(routeData[0]);
                    City city2 = new City(routeData[1]);
                    int time = Integer.parseInt(routeData[2]);
                    routes[i] = new Route(city1, city2, time);
                }

                String[] startAndEnd = readInput.nextLine().trim().split(" ");
                lineNumber++;

                if (startAndEnd.length != 2) {
                    throw new IllegalArgumentException("Invalid start and end format.");
                }
                String startCity = startAndEnd[0];
                String endCity = startAndEnd[1];

                System.out.println("File read is successful!");

                CountryMap countryMap = new CountryMap(cities, routes, cityCount, routeCount, startCity, endCity);
                WayFinder wayFinder = new WayFinder(countryMap);

                City start = new City(countryMap.getStartCity());
                City end = new City(countryMap.getEndCity());

                City[] fastestRoute = wayFinder.findFastestRoute(start, end);

                if (fastestRoute.length > 0) {
                    StringBuilder result = new StringBuilder();
                    result.append("Fastest Way: ");
                    for (int i = 0; i < fastestRoute.length; i++) {
                        result.append(fastestRoute[i].getName());
                        if (i < fastestRoute.length - 1) {
                            result.append(" -> ");
                        }
                    }
                    result.append("\n");

                    int totalTime = wayFinder.calculateTotalTime(fastestRoute);
                    result.append("Total Time: ").append(totalTime).append(" min");

                    System.out.println(result);

                    outputWriter.write(result.toString());
                    System.out.println("Output written to: " + outputFile);
                } else {
                    System.out.println("No route found.");
                    outputWriter.write("No route found.");
                }
            } catch (Exception e) {
                outputWriter.write("Error on line: " + lineNumber + " Reason: " + e.getMessage());
                System.out.println("Error on line: " + lineNumber + " Reason: " + e.getMessage());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
