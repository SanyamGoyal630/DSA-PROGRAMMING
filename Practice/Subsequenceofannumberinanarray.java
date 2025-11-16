import java.util.*;
public class Subsequenceofannumberinanarray{
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        int arr[]={1,2,2,3,4,4,4,5,6,6,6,6,7};
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(i==0||arr[i]!=arr[i-1]){
                if(i==n-1 || arr[i]!=arr[i+1]){
                    st.push(arr[i]);
                }
            }
        }
        System.out.println(st);
    }
}