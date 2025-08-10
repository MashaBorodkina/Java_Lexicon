package se.lexicon.mb.JavaFundamental_Part3;

import java.util.Arrays;
import java.util.Scanner;


    public class Array {
        static Scanner scanner = new Scanner(System.in);
        public static void main (String[] args){
            //storeElements();
            //System.out.print(indexOf(new int[]{10, 4, 3, -1, 100}, 5));
            //sortStringArray();
            //sortStringArrayIgnoreCase();
            //copyOfArray();
            //twoDimensionalString();
            //arraysAverage();
            unevenNumbers();
        }
        public static void storeElements(){
            int[] numbers = new int [] {11, 23, 39};
            System.out.println(Arrays.toString(numbers));
        }
        public static int indexOf(int[] array, int value) {
            int[] numbers = new int [] {1, 3, 5, -1, 0, 10, 9};
                for (int i=0; i<array.length; i++) {
                    if (array[i]==value) {
                        return i;
                    }

                }
                return -1;
            }

            public static void sortStringArray() {
            String[] cities = new String [] {"Paris", "London", "New York", "Stockholm"};
            Arrays.sort(cities);
            System.out.println(Arrays.toString(cities));
            }

            public static void sortStringArrayIgnoreCase() {
            String[] cities = new String [] {"Paris", "london", "New York", "Stockholm"};
            Arrays.sort(cities);
            System.out.println(Arrays.toString(cities));
            Arrays.sort(cities, String.CASE_INSENSITIVE_ORDER);
            System.out.println(Arrays.toString(cities));
        }

        public static void copyOfArray() {
            int[] array1 = new int[] {1, 15, 20};
            int[] array2 = Arrays.copyOf(array1, 3);
            System.out.println(Arrays.toString(array1));
            System.out.println(Arrays.toString(array2));
        }

        public static void twoDimensionalString() {
            String [][] cities = {
                    {"France ", "Paris"},
                    {"Sweden ", "Stockholm"}
            };
            for (int i=0; i<cities.length; i++) {
                System.out.println(cities[i][0] + cities[i][1]);
            }
        }

        public static void arraysAverage() {
            int[] numbers = new int[] { 43, 5, 23, 17, 2, 14};
            double sum = 0;
            for(int i=0; i<numbers.length;i++){
                sum = sum + numbers[i];
            }
            double average = sum/numbers.length;
            System.out.printf("%.1f", average);
        }
        public static void unevenNumbers() {
            int [] numbers = new int [] {1, 2, 4, 7, 9, 12, -10};
            int [] uneven = new int [4];
            int j = 0;
            for (int i=0; i<numbers.length; i++){
                if(numbers[i] % 2 == 0){
                    uneven [j] = numbers[i];
                    j++;
                }

            }
            System.out.println(Arrays.toString(uneven));
        }

        }

