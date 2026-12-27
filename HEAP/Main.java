package HEAP;
import java.util.*;

class MinHeap{
    private int[] arr;
    private int idx=1;
    MinHeap(int capacity){
        arr=new int[capacity+1];
    }

    public int peek(){
        return arr[1];
    }
    public int size(){ return idx-1; }

    public void add(int ele){
        if(size()==arr.length-1){
            System.out.println("HEAP IS FULL!!");
            return;
        }
        // Element ko add kro idx pe
        arr[idx]=ele;
        idx++;

        // Rearrangement
        int temp=idx-1;

        while(temp!=1){
            int parent=temp/2; // Parent node
            int current=temp;

            if(arr[parent]<arr[current]) break;
            else{
                int t=arr[parent];
                arr[parent]=arr[current];
                arr[current]=t;

                temp=temp/2;
            }
        }

    }
    public int remove(){
        if (size()==0){
            System.out.println("HEAP IS EMPTY!!");
            return -1;
        }
        int min=arr[1];
        arr[1]=arr[idx-1];
        idx--;

        // Rearrangement
        int i=1;
        while(i<idx){
            int current=i;
            int left=2*i, right=2*i+1;
            int leftVal= (left<=size()) ? arr[left] : Integer.MAX_VALUE;
            int rightVal= (right<=size()) ? arr[right] : Integer.MAX_VALUE;

            if(arr[current]<leftVal && arr[current]<rightVal) break;
            else {
                if(leftVal<rightVal){
                    int t=arr[current];
                    arr[current]=leftVal;
                    arr[left]=t;
                    i=left;
                } else {
                    int t=arr[current];
                    arr[current]=rightVal;
                    arr[right]=t;
                    i=right;
                }
            }
        }

        return min;
    }
    public void display(){
        for(int i=1; i<=size(); i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
}

class MaxHeap{
    private int[] arr;
    private int idx=1;
    MaxHeap(int capacity){
        arr=new int[capacity+1];
    }

    public int peek(){ return arr[1]; }
    public int size(){ return idx-1; }

    public void add(int ele){
        if(size()==arr.length-1){
            System.out.println("HEAP IS FULL!!");
            return;
        }
        // Element ko add kro idx pe
        arr[idx]=ele;
        idx++;

        // Rearrangement
        int temp=idx-1;

        while(temp!=1){
            int parent=temp/2; // Parent node
            int current=temp;

            if(arr[parent]>arr[current]) break;
            else{
                int t=arr[parent];
                arr[parent]=arr[current];
                arr[current]=t;

                temp=temp/2;
            }
        }

    }
    public int remove(){
        if (size()==0){
            System.out.println("HEAP IS EMPTY!!");
            return -1;
        }
        int max=arr[1];
        arr[1]=arr[idx-1];
        idx--;

        // Rearrangement
        int i=1;
        while(i<idx){
            int current=i;
            int left=2*i, right=2*i+1;
            int leftVal= (left<=size()) ? arr[left] : Integer.MIN_VALUE;
            int rightVal= (right<=size()) ? arr[right] : Integer.MIN_VALUE;

            if(arr[current]>leftVal && arr[current]>rightVal) break;
            else {
                if(leftVal>rightVal){
                    int t=arr[current];
                    arr[current]=leftVal;
                    arr[left]=t;
                    i=left;
                } else {
                    int t=arr[current];
                    arr[current]=rightVal;
                    arr[right]=t;
                    i=right;
                }
            }
        }

        return max;
    }
    public void display(){
        for(int i=1; i<=size(); i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
}

public class Main{
    static void main(String[] args) {
//        MinHeap h1=new MinHeap(10);
//        h1.add(10); h1.add(15); h1.add(8); h1.add(9);
//        h1.display();
//        h1.add(4);
//        h1.display();
//        h1.remove();
//        h1.display();

        MaxHeap h1=new MaxHeap(10);
        h1.add(10); h1.add(15); h1.add(8); h1.add(9);
        h1.display();
        h1.add(26);
        h1.display();
        h1.remove();
        h1.display();
    }
}