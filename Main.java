import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application");
            String opt = scanner.nextLine();

            switch (opt) {
                case "1":
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    seriesReport();
                    break;
                case "6":
                    exitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid option.\n");

            }
        }

    }

    private static void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        int age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            try {
                age = Integer.parseInt(scanner.nextLine());
                if (age >= 2 && age <= 18) {
                    break;
                } else {
                    System.out.println("You have entered a incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered a incorrect series age!!!");
            }
            System.out.println("Please re-enter the series age >> ");
        }
        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes = Integer.parseInt(scanner.nextLine());

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        scanner.nextLine();
    }

    private static void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equals(id)) {
                found = s;
                break;
            }
        }

        if (found != null) {
            System.out.println("----------------------------");
            System.out.println(found);
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        System.out.println("Enter (1) to launch menu or any other key to exit");
        scanner.nextLine();
    }

    private static void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();
        SeriesModel s = null;
        for (SeriesModel sc : seriesList) {
            if (sc.getSeriesId().equals(id)) {
                s = sc;
                break;
            }
        }

        if (s != null) {
            System.out.print("Enter the series name: ");
            s.setSeriesName(scanner.nextLine());

            int age;
            while (true) {
                System.out.print("Enter the age restriction: ");
                try {
                    age = Integer.parseInt(scanner.nextLine());
                    if (age >= 2 && age <= 18) {
                        break;
                    } else {
                        System.out.println("You have entered a incorrect series age!!!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("You have entered a incorrect series age!!!");
                }
                System.out.println("Please re-enter the series age >> ");
            }

            s.setSeriesAge(age);

            System.out.print("Enter the number of episodes: ");
            s.setSeriesNumberOfEpisodes(Integer.parseInt(scanner.nextLine()));

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        System.out.println("Enter (1) to launch menu or any other key to exit");
        scanner.nextLine();
    }

    private static void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();
        SeriesModel toDelete = null;
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equals(id)) {
                toDelete = s;
                break;
            }
        }

        if (toDelete != null) {
            System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete. ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(toDelete);
                System.out.println("Series with Series Id: " + id + " WAS deleted!");
            }
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        System.out.println("Enter (1) to launch menu or any other key to exit");
        scanner.nextLine();
    }

    private static void seriesReport() {
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count++);
            System.out.println(s);
        }
        System.out.println("Enter (1) to launch menu or any other key to exit");
        scanner.nextLine();
    }

    private static void exitSeriesApplication() {
        System.out.println("Exiting application...");
    }
}







