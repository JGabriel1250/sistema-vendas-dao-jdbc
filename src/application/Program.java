package application;

import model.entites.Department;
import model.entites.Seller;

import java.util.Date;

public class Program {
    public static void main(String[] args) {

        Department dp = new Department(1, "Book");

        Seller seller = new Seller(21, "Bob", "bob@Gmail.com", new Date(), 3000.0, dp);

        System.out.println(seller);
    }
}
