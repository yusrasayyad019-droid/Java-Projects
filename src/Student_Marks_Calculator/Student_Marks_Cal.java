
    import java.util.Scanner;

    public class Student_Marks_Cal {

        public static double percentage(int total){
            double percentage=(total/500.0)*100;
            return percentage;

        }
        public static int findHighest(int[]marks){
            int highest=marks[0];
            for(int i=0;i<marks.length;i++){
                if(marks[i]>highest){
                    highest=marks[i];

                }
            }
            return highest;
        }
        public static int findLowest(int[]marks){
            int Lowest=marks[0];
            for(int i=0;i<marks.length;i++){
                if(marks[i]<Lowest){
                    Lowest=marks[i];

                }
            }
            return Lowest;
        }
        public static void Checkresult(int[] marks){
            boolean isPass=true;
            for(int i=0;i< marks.length;i++){
                if(marks[i]<35){
                    isPass=false;
                    break;
                }

            }
            if(isPass){
                System.out.println("Result:Pass");
            }else{
                System.out.println("Result:Fail");
            }

        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] marks = new int[5];
            System.out.println("Enter Marks:");
            for (int i = 0; i < marks.length; i++) {
                marks[i] = sc.nextInt();

            }
            int total = 0;
            for (int i = 0; i < marks.length; i++) {
                total += marks[i];
            }
            System.out.println("Total Marks:" + total);
            System.out.println("The Percentage:"+(percentage(total)));
            System.out.println("The Highest:"+(findHighest(marks)));
            System.out.println("The Lowest:"+(findLowest(marks)));
            Checkresult(marks);


        }





    }


