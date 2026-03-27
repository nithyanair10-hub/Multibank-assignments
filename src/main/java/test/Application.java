package test;
import java.util.Map;
import java.util.Scanner;

public class Application {

	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
    System.out.print("Enter a string: ");
    String input = scanner.nextLine();

    Map<Character, Integer> result = CharacterFrequency.countCharacters(input);

    System.out.println("Character Frequency:");
    result.forEach((k, v) -> System.out.print(k + ":" + v + ", "));

    scanner.close();
	}
}
