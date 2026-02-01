package DSATraining;
import java.util.*;
public class GreaterRightElemnet {
    public static void main(String[] args) {
        int[]arr={4,2,6,4,5};
        int[]res=new int[arr.length];
     for(int i=0;i<arr.length;i++){
         int greater=0;
          for(int j=i+1;j<arr.length;j++){

              if(arr[i]<arr[j]){
                  greater=arr[j];
                 break;

              }
              }
          res[i]=greater;

          }
     for(int i=0;i<res.length;i++){
         System.out.print(res[i]+" ");
     }
      }
    }

