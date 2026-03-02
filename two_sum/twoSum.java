package two_sum;
public class twoSum {
    
    static int dosSum(int[] arr, int target){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(arr[i] + arr[j] == target){
                    System.out.println("[" + i + "," + j + "]");
                    return arr[i] + arr[j];
                }
            } 
        }
        System.out.print("Nope!");
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {3,2,4};
        int target = 6; 

        dosSum (arr, target);
    }
}
