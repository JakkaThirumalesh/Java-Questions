import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class practice_set_7 {
	public static void main(String[] args) {
		List<String> stringList = new ArrayList<>();		
		stringList.add("Nikhil");
		stringList.add("Pratik");
		stringList.add("Sahil");
		System.out.println("Original List: "+stringList);
		
		Collections.reverse(stringList);
		System.out.println("Reversed List: "+stringList);
	}
}