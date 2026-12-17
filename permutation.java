import java.util.*;

public class permutation {
   
static void permute(List<List<Integer>> ans,int i,int[]nums){
if(i==nums.length){
List<Integer> list=new ArrayList<>();
    for(int num:nums){list.add(num);}
    ans.add(new ArrayList<>(list));
    return;
}
 for(int j=i;j<nums.length;j++)
 { //swap
int temp=nums[i]; nums[i]=nums[j];nums[j]=temp;
 permute(ans,i+1,nums);
//swap bactrack
temp=nums[i];nums[i]=nums[j];nums[j]=temp;
 }
    }
 
public static void main(String[] args) {
 
 int[] nums={1,2,3};   
List<List<Integer>> ans=new ArrayList<>();

permute(ans,0,nums);

System.out.println(ans); 

 }

}
