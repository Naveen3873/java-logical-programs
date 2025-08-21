import java.util.*;
import java.util.stream.Collectors;

public class Sample {
    public static void main(String args[]) {
        // arrayOrderChange();
        // streamAPI();
        // revereEachWord();
        findEvenNumbers();
    }

    public static void revereEachWord() {
        String inputString = "Hello World This Is Java";
        String[] words = inputString.split(" ");

        List<String> results = Arrays.stream(words)
            .map((word) -> new StringBuilder(word).reverse().toString())
            .collect(Collectors.toList());

        System.out.println(results);
    }

    public static void streamAPI() {
        List<String> names = Arrays.asList("John", "Jane", "Jack", "Tom");
        List<String> filtered = names.stream()
            .filter(name -> name.startsWith("J"))
            .collect(Collectors.toList());
        System.out.println(filtered); // [John, Jane, Jack]
    }

    public static void arrayOrderChange() {
        List<String> list = Arrays.asList("apple","cherry","banana");
        // list.sort((s1,s2) -> s2.compareTo(s1)); // desc
        list.sort((s2,s1) -> s2.compareTo(s1)); // asc
        System.out.println(list);
    }

    public static void findEvenNumbers() {
        // List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
            // list.stream()
            //     .filter(n -> n % 2 == 0)
            //     .forEach(System.out::println);
        
        // int arr[] = {10,15,8,49,25,98,32};
        // Map<Boolean, List<Integer>> list = Arrays.stream(arr).boxed()
        // .collect(Collectors.partitioningBy(num -> num % 2 == 0));
        // System.out.println(list);
    }
}