import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      int day,month;

      Scanner sc=new Scanner(System.in);

        System.out.print("Kacinci ayda dogdunuzu giriniz:");
        month= sc.nextInt();

        System.out.print("Dogdunuz gunu giriniz:");
        day= sc.nextInt();

      if(month>0 && month<12 ) {
            switch (month) {
                case 1:
                    if (day <= 21) {
                        System.out.println("Oglak Burcu!");
                    } else System.out.println("Kova Burcu!");

                    break;

                case 2:
                    if (day <= 19) {
                        System.out.println("kova burcu!");
                    } else System.out.println("balik burcu!");
                    break;

                case 3:
                    if (day <= 20) {
                        System.out.println("balik burcu!");
                    } else System.out.println("koc burcu!");
                    break;

                case 4:
                    if (day <= 20) {
                        System.out.println("koc burcu!");
                    } else System.out.println("boga burcu!");
                    break;

                case 5:
                    if (day <= 21) {
                        System.out.println("boga burcu!");
                    } else System.out.println("ikizler burcu!");
                    break;

                case 6:
                    if (day <= 22) {
                        System.out.println("ikizler burcu!");
                    } else System.out.println("yengec burcu!");
                    break;

                case 7:
                    if (day <= 22) {
                        System.out.println("yengec burcu!");
                    } else System.out.println("aslan burcu!");
                    break;

                case 8:
                    if (day <= 22) {
                        System.out.println("aslan burcu!");
                    } else System.out.println("basak burcu!");
                    break;

                case 9:
                    if (day <= 22) {
                        System.out.println("basak burcu!");
                    } else System.out.println("terazi burcu!");
                    break;

                case 10:
                    if (day <= 21) {
                        System.out.println("terazi burcu!");
                    } else System.out.println("akrep burcu!");
                    break;

                case 11:
                    if (day <= 21) {
                        System.out.println("akrep burcu!");
                    } else System.out.println("yay burcu!");
                    break;

                case 12:
                    if (day <= 21) {
                        System.out.println("yay burcu!");
                    } else System.out.println("oglak burcu!");
                    break;

                default:
                    System.out.println("gecerli bir ay giriniz!!");

            }
        }else{
          System.out.println("Geçerli bir gun giriniz!!");
      }
    }
}