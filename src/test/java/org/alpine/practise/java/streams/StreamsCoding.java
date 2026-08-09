package org.alpine.practise.java.streams;


import org.alpine._assist.model.Employee;
import org.alpine._assist.model.EmployeeGenerator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsCoding {


    @Test
    public void PartitionStringsByPalindrome(){
        // Partition Strings Based on palindrome. Categorize it with two ways - palindrome vs non-palindrome.
        
        List<String> words = Arrays.asList("radar", "level", "java", "stream");

        Map<Boolean, List<String>> partitioned = words
                .stream()
                .collect(Collectors.partitioningBy(word ->
                        word.contentEquals(new StringBuilder((String) word).reverse())));
        System.out.println(partitioned);
    }

    @Test
    public void SortAListBasedOnFrequencyOfElements(){
        // Sort a List Based on Frequency of Elements
        // Question: Sort a list based on the frequency of elements in descending order.
        List<Integer> numbers = Arrays.asList(4, 5, 6, 5, 4, 3);
        List<Integer> collect = numbers.stream()
                .collect(Collectors.groupingBy(i -> i, Collectors.counting()))
                .entrySet().stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey).toList().reversed();
        System.out.println(collect);
    }

    @Test
    public void getNonDuplicateEntriesFromTheGivenArrayOfNumbers() {
        //Ques: Get the list of non-duplicate entires from the array of non-sorted numbers
        // [4,1,3,8,9,9,8] => result=[4,1,3] are the non-repeating numbers

        int[] a = {4, 1, 3, 8, 9, 9, 8};
        List<Integer> list = Arrays.stream(a)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .peek(System.out::println)
                .filter(entry -> entry.getValue().equals(1L))
                .map(Map.Entry::getKey).toList();
        System.out.println(list);
    }

    @Test
    public void filterNumbersFromtheGivenListOfString(){
         // Quest: for a given list of strings(mixed with numbers), just filter only the pure numbers from the list)
        // ["s32","45","odafid","oiu","029", "oiw"];
        List<String> list = Arrays.asList("s32", "45", "odafid","oiu","029", "oiw");
        List<Integer> op = list.stream().filter( str -> {
            try{
                Integer i = Integer.parseInt(str);
                return true;
            }catch(Exception e){
                return false;
            }
        }).map(Integer::parseInt).toList();
        System.out.print(op); // return -> [49, 29]
    }

    @Test
    public void testEmployeeStreams(){
        // Emails starting with employee name starting with A
        List<Employee> employees = EmployeeGenerator.getEmployeeDetails();

        List<String> emails = employees.stream()
                .filter(e -> e.name().startsWith("A"))
                .map(Employee::email)
                .toList();

        emails.forEach(System.out::println);

        // Group by department
        Map<String, Employee> employeeByDepartment =  employees.stream()
                .collect(Collectors.toMap(Employee::department, e->e, (e1, e2) -> e1));

        // Count by Department
        Map<String, Long> employeeByDept = employees.stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
        employeeByDept.keySet().stream().map(v -> v + " : " + employeeByDept.get(v)).forEach(System.out::println);
    }

}
