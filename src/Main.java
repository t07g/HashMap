import java.util.*;
public class Main {
    public static void main(String[] args){
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(1,12);
        map.put(2,24);
        map.put(3,36);
        map.put(4,48);

        System.out.println(map);
        System.out.println(map.get(1));
        System.out.println(map.get(2));

        int arr[] = {1,2,3,4,5};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int val: arr){
            System.out.print(val+" ");
        }
        System.out.println();

        //entryset


        for(Map.Entry<Integer,Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
        System.out.println();


        //keyset

        Set<Integer> keys = map.keySet();
        for(Integer key : keys){
            System.out.println(key+" "+map.get(key));

        }
        map.remove(1);
        System.out.println(map  );


    }
}