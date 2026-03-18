//java file creation

import java.util.Arrays;

public static heapSort{
    static String[]heap;
    static int size;
    
    public static void main(String[]args){
        // small letter test
        String[]test={"orange","apple","pear","banana","grape"};
        System.out.println("Original array:");
        System.out.println(Arrays.toString(test));

        //BOTTOM-UP HEAP
        String[]arr1=Arrays.copyOf(test,test.length);
        long start1=System.nanoTime();

        buildHeapBottomUp(arr1);
        heapSort();

        long end1=System.nanoTime();
        System.out.println("\nBOttom-up sorted: ");

        System.out.println(Arrays.toString(heap));
        System.out.println("Time: "+(end1-start1) +"ns");
        


        //TOP-DOWN HEAP

        String[]arr2=Arrays.copyOf(test,test.length);

        long start2=System.nanoTime();

        buildHeapTopDown(arr2);
        heapSort();

        long end2=System.nanoTime();

        System.out.println("\nTop-down sorted: ");

        System.out.println(Arrays.toString(heap));
        System.out.println("Time: "+(end2-start2)+"ns");


       
    }//BUILD HEAP (BOTTOM-UP)
    public static void buildHeapBottomUp(String[]arr){
        heap=arr;
        size=arr.length;

        //start from last non-leaf node
        for(int i=size/(2) -1;i>=0;i--){
            heapify(i);
        }
    }
    //BUILD HEAP(TOP DOWN)
    public static void buildHeapTopDown(String[]arr){
        heap=new String[arr.length];
        size=0;

        for(String word:arr){
            insert(word);

        }
    }

    //INSERT(TOP DOWN)
    public static void insert(String word){
        heap[size]=word;
        int i =size;
        size++;

        while(i>0 &&heap[(i-1)/2].compareTo(heap[i])<0){
            swap(i,(i-1)/2);
            i= (i-1)/2;
        }
    }
    //HEAPIFY(FIX HEAP)
    public static void heapify(int i){
        int largest =i;
        int left=2*i +1;
        int right=2*i+2;

        if(left<szie && heap[left].compareTo(heap[largest])>0){
            largest =left;
        }

        if(right<size && heap[right].compareTo(heap[largest])>0){
            largest=right;
        }
        if(largest!=i){
            swap(i,largest);
            heapify(largest);

        }

    }
    //HEAPSORT
    public static void heapSort(){
        int originalSize =size;

        for (int i=size - 1; i>0 ;i--){
            swap(0,i);
            size--;
            heapify(0);

        }
        size=originalSize;
    }public static void swap(int i,int j){
        String temp=heap[i];
        heap[i]=heap[j];
        heap[j]=temp;
    }
}


