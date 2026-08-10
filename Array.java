



public class Array {
    public static void main(String[] args){

        // int [] marks ={983,948,304,4954,343,43};
        // System.out.println(marks[2]);
        // System.out.println(marks.length);
        
        // for( int i = 0; i<= marks.length; i++){
        //     System.out.println(marks[i]);
        // }

        // //For-each loop
        // for(int i : marks){
        //     System.out.println(i);
        // }

       /* int [][] hi;
        hi = new int [3][4];
        hi[0][1]= 3525;
        hi[0][2]=245;
        hi[0][3]= 985;
        */

// create an array of 5 floats and calaculate their sum.

        /*float [] num = {5,6,98,47,44};
        float sum = 0;
        for(float i: num){
            sum+= i;
        }
        System.out.println(sum);
        */
    

// WAP to find if given integer is in array or not.

        /*int given = 78;
        boolean a = false;
        int [] numset ={857,58,25,78,69,523,547,568,624,35};
        for(int i =0; i<numset.length; i++){
            if(numset[i] == given){
                a = true;
                break;
            }

       }
       if(a==true){
        System.out.println("Integer found.");
       }else{
        System.out.println("integer not found.");
       }
       */

       /* int [] numset ={857,58,25,78,69,523,547,568,624,35};
        int sum = 0;
        for(int i =0; i<numset.length; i++){
            sum = sum + numset[i];
        }
        System.out.println("Avg is: "+sum/numset.length);
        */

// WAP to calculate the avg markes of an array contening marks of all students in physics using for-each loop.


    /* double [] mphy ={55.84,95.01,68.05,76.85,88.22};
        double av = 0.0;
        for(double e: mphy){
            av = av + e;
          
        }
        System.out.println("Avg is: "+ av/mphy.length);*/

// Creat a java program to add two matrix of sign 2*3;


    /*  int [][] dj =   {{2,3,6},{8,5,2}};
        int [][] jk =   {{9,5,7},{7,5,6}};
        int [][] sum =  {{0,0,0},{0,0,0}};

        for(int i = 0; i < dj.length;i++){
            for(int j = 0; j<jk[i].length;j++){
                sum[i][j] = dj[i][j] + jk[i][j];
                System.out.print(sum[i][j]+" ");
            }System.out.println("");
        }*/

// WAJP to revers a array.

      /*int [] arr = {58,24,35,21,25,65,85,45,75};
        int l = arr.length;
        int n = Math.floorDiv(l, 2);  //the Math.floorDiv(4,2) = 2 & (5,2)=2 & (6,2)=3 & (7,2)= 3.
        for(int i = 0; i<n; i++){
            int temp = arr[i];
            arr[i] = arr[l-1-i];
            arr[l-1-i]= temp;
        }
        for(int e: arr){
            System.out.print(e+" ");
        }
        */

// WAJP to find minimum element in array.

  /*int []d = {5,8,4,6,4,75,24,558,14,68};
    int min = Integer.MAX_VALUE;
    for(int i: d){
        if(i<min){
            min = i;
        }
    }
    System.out.println(min);
    */

//WAJP to find is array is sorted or not.
    boolean isSorted = true;
    int []jkl ={57,26,58,95,53,57,1};
    for(int i = 0; i< jkl.length -1;i++){
        if(jkl[i] > jkl[i+1]){
            isSorted =false;
            break;
        }
    }
        if(isSorted == true){
            System.out.println("Array is sorted.");
        }else
            System.out.println("Array is not Sorted.");
    }
}
