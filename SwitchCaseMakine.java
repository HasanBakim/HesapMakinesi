import java.util.Scanner;
public class SwitchCaseMakine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n1,n2;
        int select;
        System.out.print("Birinci Sayıyı Giriniz:");
        n1 = input.nextDouble();
        System.out.print("İkinci Sayıyı Giriniz:");
        n2 = input.nextDouble();
        System.out.println("1-Toplama\n2-Çıkarma\n3-Çarpma\n4-Bölme");
        select = input.nextInt();

        switch(select){
            case 1:
                System.out.println("Toplam:" + (n1 + n2));
                break;
            case 2:
                System.out.println("Çıkarma:" + (n1 - n2));
                break;
            case 3:
                System.out.println("Çarpma:" + (n1 * n2));
                break;
            case 4:
                if(n2 != 0){
                    System.out.println("Bölme:" + (n1 / n2));
                } else if(n2 == 0){
                    System.out.println("Bir sayı 0'a bölünemez.");
                }
                break;
            default:
                System.out.println("Hatalı seçim yaptınız, tekrar deneyiniz.");
        }


    
    }
    
}
