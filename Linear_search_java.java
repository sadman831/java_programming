
public class Linear_search_java {
    public static int search(int arr[],int n,int x)
    {
      for(int i=0;i<n;i++)
      {
        if(arr[i]==x) return i;
      }
      return -1;
    }

    public static void main(String[] args) {
        int arr[]={11,20,25,11,7,16};
        int x=7;
        int result=search(arr,arr.length,x);
        if(result!=-1) System.out.println("element is present at index :"+result);
        else System.out.println("element is not availabe");
    }
}
