package day3;

import java.security.AlgorithmConstraints;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream {
public static void main(String[] args) {
	List<Integer> numbers =
			Arrays.asList(1,2,3,4,2,5,6,3,7);
	HashSet<Integer> str=new HashSet<Integer>();
	
	List<Integer> ans=numbers.stream().filter(n->!str.add(n)).toList();
	System.out.println(ans);
	
	HashMap<Integer,Integer> mp=new HashMap<>();
	
	numbers.stream().collect(Collectors.toMap(Function.identity(),new HashMap(), Collectors.counting()));
	
	employee.stream().sorted(Employee::getSalary).revered.limit(2).findFirst();
}
}
