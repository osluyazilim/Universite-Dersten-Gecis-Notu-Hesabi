
import java.util.Scanner;

public class deneme11 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double ortalama;
        Double quiz,vize,sonsinav;

     System.out.println("Quiz Notunuzu Giriniz :");
     quiz =input.nextDouble();
     System.out.println("Vize Notunuzu Giriniz :");
     vize =input.nextDouble();
     System.out.println("Final Notunuzu Giriniz :");
     sonsinav =input.nextDouble();

        ortalama = (quiz*0.2) + (vize*0.3) + (sonsinav*0.5);
    System.out.println("Not Ortalamanız :" +ortalama );

    String sonuç= (ortalama >=50 ) ? "Geçtiniz" : "Kaldınız"; // ? → “Eğer doğruysa” anlamına gelir.: → “Değilse (yanlışsa)” anlamına gelir.bu kısaca bir eğer döngüsü gibidir
    System.out.println(sonuç);

     

        

    }
}
