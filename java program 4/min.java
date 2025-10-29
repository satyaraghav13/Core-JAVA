class min{
	public static void main(String[]args){
		int [] arr={100,20,90,40,50};
		int min=99999999;
		for(int i=0;i<arr.length;i++){
			if(arr[i]<min){
				min=arr[i];
			}
		}	
		System.out.println(" minimun number is : "+min);
	}
}