package service;

import java.io.*;
import java.util.*;
import model.*;
import app.Main;

public class LoginService {

    public static Customer loginCustomer(String email, String password) {

        try {

            Scanner reader = new Scanner(new File("customers.txt"));

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length < 4) {
                    continue;
                }

                if (email.equals(data[2].trim()) && password.equals(data[3].trim())) {

                    reader.close();

                    return new Customer(
                        Integer.parseInt(data[0].trim()),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim()
                    );
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {

            System.out.println("Customers file not found.");
        }

        return null;
    }

    public static Employee loginEmployee(String email, String password) {

        for (Employee employee : Main.employees) {

            if (email.equals(employee.getEmail())
                    && password.equals(employee.getPassword())) {

                return employee;
            }
        }

        return null;
    }
}
