package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(new Address("Belarus", "Minsk"), 600);
        costPerAddress.put(new Address("Russia", "Moscow"), 300);
        costPerAddress.put(new Address("Kazakhstan", "Aktobe"), 900);
        costPerAddress.put(new Address("Russia", "SPB"), 500);
        costPerAddress.put(new Address("Belarus", "Grodno"), 700);
        costPerAddress.put(new Address("Kazakhstan", "Almaty"), 800);
        costPerAddress.put(new Address("Russia", "Kazan"), 400);

        Scanner input = new Scanner(System.in);
        int totalCost = 0;
        Set<String> countries = new HashSet<>();
        while (true) {
            System.out.println("Заполнение нового заказа");

            System.out.println("Введите страну:");
            String country = input.nextLine();

            if (country.equals("end")) {
                break;
            }

            System.out.println("Введите город:");
            String city = input.nextLine();

            System.out.println("Введите вес:");
            int weight = Integer.parseInt(input.nextLine());

            Address address = new Address(country, city);

            if (costPerAddress.containsKey(address)) {

                int deliveryCost = costPerAddress.get(address) * weight;

                totalCost += deliveryCost;

                System.out.println("Стоимость доставки составит: "
                        + deliveryCost + " руб.");

                System.out.println("Общая стоимость всех доставок: "
                        + totalCost + " руб.");

                countries.add(country);
                int uniqueCountries = countries.size();
                System.out.println("Количество уникальных стран " + uniqueCountries);

            } else {
                System.out.println("Доставки по этому адресу нет");
            }


        }
    }
}