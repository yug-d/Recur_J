import java.util.*;
public class subsetII{

    static void subset(int[]a, int i, List<Integer>list, List<List<Integer>> ans){

        if(i==a.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(a[i]);
        subset(a,i+1,list,ans);
        list.removeLast();
        int idx=i+1;
        while(idx<a.length && a[idx]==a[idx-1]){idx++;}
        subset(a,idx,list,ans);

    }
    public static void main (String[] args){
    
         int nums[]={1,2,2};
        List<Integer>list= new ArrayList<>();
        List<List<Integer>>ans = new ArrayList<>();
       
        subset(nums,0,list,ans);

        System.out.println(ans);;
    }
}
