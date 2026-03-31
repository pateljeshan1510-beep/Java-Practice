public class ArraysPractice {
    public static void main(String[] args) {
        int[] intArray = new int[10];
        for(int i=0;i<intArray.length;i++){
            intArray[i] = i;
        }

        System.out.println("----- intArray Elements -----");
        for(int i=0; i<intArray.length;i++){
            System.out.println("intArray ["+i+"] = "+intArray[i]);
        }

        System.out.println("\n----- Days of Week -----");
        String[] daysOfWeek = {"Monday", "Tuesday", "Wednesday", "Thirsday", "Friday", "Saturday", "Sunday"};
        int l = 0;
        while (l < daysOfWeek.length) {
            System.out.println("Day ["+l+"] : "+daysOfWeek[l]);
            l++;
        }

        System.out.println("\n----- Multidemensional Array -----");
        int[][] matrix2D = new int[3][5];
        int n = 10;
        for(int i=0;i<matrix2D.length;i++){
            for(int j=0;j<matrix2D[i].length;j++){
                matrix2D[i][j] = n;
                n++;
            }
        } 

        System.out.println("\nRows = "+matrix2D.length);

        for(int i=0;i<matrix2D.length;i++){
            for(int j=0;j<matrix2D[i].length;j++){
                System.out.print(matrix2D[i][j]+"\t");
            }
            System.out.println("\nColumns = "+matrix2D[i].length);
            System.out.println();
        } 
    }
}
