package task;

import java.util.Collections;
import java.util.List;

public class Controller {

	public void sortById(List<employee> li) {

		Collections.sort(li, (e1, e2) -> Integer.compare(e1.getEid(), e2.getEid()));
		li.forEach(System.out::println);
		System.out.println();

	}

	public void sortByName(List<employee> li) {
		Collections.sort(li, (e1, e2) -> e1.getEname().compareToIgnoreCase(e2.getEname()));
		li.forEach(System.out::println);
		System.out.println();

	}

	public void sortBysalary(List<employee> li) {

		Collections.sort(li, (e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
		li.forEach(System.out::println);
		System.out.println();

	}

}
