//public class passingExample {
//    public static void main(String[] args) {

import java.util.Arrays;

////        String name = "Anshika Mishra";
////        greet(name);
////    }
////        public static void greet (String name ){
////            System.out.println(name);
////        }
////    }

//public class  passingExample{
//    public static void main(String[] args){
//        String name="Anshika Mishra";
//        changeName(name);
//        System.out.println(name);
//    }
//   public static void changeName( String naam){
//        naam="Rupam Mishra";
//       //System.out.println(naam);
//    }
//}
//
//output=> Anshika Mishra because in string the object is not changeble because string is immutable data type

public class  passingExample {
    public static void main(String[] args) {
        int[] arr={1,2,45,10};
        array(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void array(int[] num){
        num[0]=99;
    }
}

//output=> {99,2,45,10} because Array is mutable



