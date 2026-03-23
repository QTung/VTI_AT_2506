package Example.BT;

import java.util.HashMap;
import java.util.Map;

public class MapTest {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // 1. Kiểm tra theo KEY và in ra VALUE tương ứng
        int searchKey = 2;
        if (map.containsKey(searchKey)) {
            System.out.println("Key " + searchKey + " tồn tại. Value là: " + map.get(searchKey));
        } else {
            System.out.println("Không tìm thấy Key: " + searchKey);
        }

        // 2. Kiểm tra theo VALUE và in ra KEY tương ứng
        String searchValue = "Java";
        if (map.containsValue(searchValue)) {
            System.out.print("Value '" + searchValue + "' tồn tại với Key: ");
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                if (entry.getValue().equals(searchValue)) {
                    System.out.print(entry.getKey() + " ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Không tìm thấy Value: " + searchValue);
        }
    }
}
