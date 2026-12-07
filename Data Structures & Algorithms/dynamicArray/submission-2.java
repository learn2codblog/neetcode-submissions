class DynamicArray {
    private int capacity;
    private int[] arr;
    private int size=0;
    public DynamicArray(int capacity) {
      this.capacity=capacity;
      this.size=size;
      this.arr=new int[capacity];
    }

    public int get(int i) {
       return this.arr[i];
    }

    public void set(int i, int n) {
      this.arr[i]=n;
    }

    public void pushback(int n) {
      if(this.size==this.capacity){
        this.resize();
      }
      this.arr[this.size]=n;
      this.size++;
    }

    public int popback() {
     this.size--;
     return arr[this.size];
    }

    private void resize() {
     capacity*=2;
     int [] newArr=new int[this.capacity];
     for(int i=0;i<size;i++){
        newArr[i]=this.arr[i];
     }
     this.arr=newArr;
    }

    public int getSize() {
    return size;
    }

    public int getCapacity() {
      return capacity;
    }
}
