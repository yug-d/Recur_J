import java.util.*;
public class subset {

    static void subset(int[]a, int i, List<Integer>list, List<List<Integer>> ans){

        if(i==a.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(a[i]);
        subset(a,i+1,list,ans);
        list.removeLast();
        subset(a,i+1,list,ans);

    }
    public static void main (String[] args){
    
         int nums[]={1,2,3};
        List<Integer>list= new ArrayList<>();
        List<List<Integer>>ans = new ArrayList<>();
       
        subset(nums,0,list,ans);

        System.out.println(ans);;
    }
}
