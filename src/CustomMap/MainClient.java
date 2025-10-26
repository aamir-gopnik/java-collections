package CustomMap;

public class MainClient {

    public static void main(String[] args) {

        CustomMap<Integer, String> myMap = new CustomMap<Integer, String>(8);
        myMap.put(1, "Aamir");
        myMap.put(2, "Owais");
        myMap.put(3, "Humaira");

        System.out.println(myMap.get(4));
        System.out.println(myMap);
    }
}
