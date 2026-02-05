import java.util.Scanner;

public class HesapMakinesi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n1, n2, select;

        System.out.print("Birinci Sayıyı Giriniz:");
        n1 = input.nextDouble();
        System.out.print("İkinci Sayıyı Giriniz:");
        n2 = input.nextDouble();

        System.out.println("1-Toplama\n2-Çıkarma\n3-Çarpma\n4-Bölme");
        System.out.print("Seçiminiz:");
        select = input.nextDouble();

        System.out.println(select);

        if(select == 1 ){
            System.out.println("Toplam:" + (n1 + n2));
        } else if(select == 2){
            System.out.println("Çıkarma:" + (n1 - n2));
        } else if(select == 3){
            System.out.println("Çarpma:" + (n1 * n2));
        } else if(select == 4){
            if(n2 != 0)
            System.out.println("Bölme:" + (n1 / n2));
            else{
                System.out.println("Bir sayı 0'a bölünemez.");
            }
        } else {
            System.out.println("Yanlış seçim yaptınız, tekrar deneyiniz.");
        }

        



    }
    
}
