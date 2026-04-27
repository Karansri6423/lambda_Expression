package task;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class user {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		List<employee> li = new ArrayList<>();
		li.add(new employee(2, "Karan khabale", 700000.00));
		li.add(new employee(1, "Raj Mohite", 500000.00));
		li.add(new employee(3, "kunal Patil", 400000.00));
		Controller c = new Controller();
		while (true) {

			System.out.println("-----menu-----");
			System.out.println("1.sort by id");
			System.out.println("2.sort by name");
			System.out.println("3.sort by salary");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				c.sortById(li);
				break;
			case 2:
				c.sortByName(li);
				break;
			case 3:
				c.sortBysalary(li);
				break;
			}

		}

	}

}
