public class GoodPair {
    public static int goodPair(int [] arr,int k){
        int count = 0;

        for(int i = 0;i<arr.length;i++){
            int c = k- arr[i];
            for(int j=i+1;j<arr.length;j++){
                if(c == arr[j] ){count++;}
            }
        }return count;
    }
    public static void main(String[] args) {
        // int [] arr = {1,5,7,-1,5}; int k = 6;
        // int [] arr = {1,1,1,1}; int k = 2;
        int [] arr = {3,3,3}; int k = 6;
        System.out.println(goodPair(arr,k));
    }
}
