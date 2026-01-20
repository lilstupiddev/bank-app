package ua.university;

public class ArrayStat {


    public static int findMin(int[] array) {
        if (array == null || array.length == 0) {
            System.out.println("Неправильно заданий масив");
        }
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            if (num < min) {
                min = num;
            }
        }
        return min;
    }




    public static int findMax(int[] array) {
        if (array == null || array.length == 0) {
            System.out.println("Неправильно заданий масив");
        }

        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            if (num > max) {
                max = num;
            }
        }
        return max;
    }



    public static double calculateAvg(int[] array) {
        if (array == null || array.length == 0) {
            System.out.println("Неправильно заданий масив");
        }

        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            int num = array[i];
            sum = sum + num;
        }

        return (double) sum / (double) array.length;
    }



    public static void main(String[] args) {
        int[] numbers = {4, 7, 1, 9, 5};
        int[] numbers2 = {};

        System.out.println("Мінімум: " + findMin(numbers2));
        System.out.println("Максимум: " + findMax(numbers2));
        System.out.println("Середнє: " + calculateAvg(numbers2));
    }




}
