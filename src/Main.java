//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Task 1

        int[] arr1 = new int[3];
        arr1[0] = 1;
        arr1[1] = 2;
        arr1[2] = 3;

        double[] arr2 = {1.57, 7.654, 9.986};

        boolean[] arr3 = {true, true, false, true};

        //Task 2
        System.out.println(" ");
        System.out.println("Task 2");
        System.out.println(" ");

        for (int i = 0; i < arr1.length; i++){
            System.out.print(arr1[i]);
            if (i == arr1.length-1){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }

        for (int i = 0; i < arr2.length; i++){
            System.out.print(arr2[i]);
            if (i == arr2.length-1){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }

        for (int i = 0; i < arr3.length; i++){
            System.out.print(arr3[i]);
            if (i == arr3.length-1){
                break;
            }
            System.out.print(", ");
        }

        //Task 3
        System.out.println(" ");
        System.out.println("Task 3");
        System.out.println(" ");

        for (int i = arr1.length-1; i >= 0; i--){
            System.out.print(arr1[i]);
            if (i == 0){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }

        for (int i = arr2.length-1; i >= 0; i--){
            System.out.print(arr2[i]);
            if (i == 0){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }
        for (int i = arr3.length-1; i >= 0; i--){
            System.out.print(arr3[i]);
            if (i == 0){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }
        //Task 4
        System.out.println(" ");
        System.out.println("Task 4");
        System.out.println(" ");

        for (int i = 0; i < arr1.length; i++){
            if (arr1[i] % 2 != 0){
                arr1[i] = arr1[i] + 1;
            }

            System.out.print(arr1[i]);

            if (i == arr1.length-1){
                System.out.println();
                break;
            }
            System.out.print(", ");
        }

    }
}