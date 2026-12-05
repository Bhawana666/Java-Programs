public class PrefixSum {
    public static void main(String[] args) {
		System.out.println("Hello World");
		
		int arr[] = {1,2,3,4,5};
		int size = arr.length;
		int prefix[] = new int [size];
		
		prefix[0] = arr[0];
		
		for(int i=1; i<size; i++){
		    prefix[i] = prefix[i-1] + arr[i];
		}
		
		for(int i=0; i<size; i++){
		    System.out.print(prefix[i]+" ");
		}
		
	}
}
	
