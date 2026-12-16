import java.util.*;
public class array_1D {
    public static void main(String[] args){
        HashSet<Integer> a = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size:");
        int s = sc.nextInt();
        System.out.println("enter array elements:");
        int[] arr = new int[s];
        for(int i = 0;i<s;i++){
            arr[i] = sc.nextInt();
        }
        int count = 0;
        for(int i = 0;i<s;i++){
            for(int j = i+1;j<s;j++){
                if(arr[i] == arr[j]){
                    count++;
                    if(a.contains(arr[i])){
                        break;
                    }else{
                        a.add(arr[i]);
                        
                    }
                }
            }

        }
        System.out.println("duplicate elements:");
        System.out.println(a);
        System.out.println("no.of duplicates:" + count);
        sc.close();
    }
    
}
