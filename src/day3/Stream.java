package day3;

import java.security.AlgorithmConstraints;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream {
public static void main(String[] args) {
	List<Integer> numbers =
			Arrays.asList(1,2,3,4,2,5,6,3,7);
	
	//HashSet
	HashSet<Integer> str=new HashSet<Integer>();
	
	List<Integer> duplicateNumber=numbers.stream().filter(n->!str.add(n)).toList();
	System.out.println(duplicateNumber);
	
	//ByMap
	HashMap<Integer,Integer> mp=new HashMap<>();
	
	Map<Integer, Long> freq=numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	
	for(Map.Entry<Integer, Long> are:freq.entrySet()){
		if(are.getValue()>1) {
			System.out.println(are.getKey());
		}
		
	}
	
	List<Employee> employees = Arrays.asList(
		    new Employee("A", 50000),
		    new Employee("B", 70000),
		    new Employee("C", 90000),
		    new Employee("D", 70000)
		);
	//own logic
	List<Employee> secondHeightesSalary=employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(2).skip(1).toList();
	System.out.println(secondHeightesSalary);
	
	//by chatGPt
	int second=employees.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
	System.out.println(second);
}
}
