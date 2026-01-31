import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner mouse = new Scanner(System.in);
        System.out.println("-----------------------------------");;
        System.out.print("Digite sua nota do 1ºbimestre: ");
        short nota1 = mouse.nextShort();
        System.out.print("Digite sua nota do 2ºbimestre: ");
        short nota2 = mouse.nextShort();
        System.out.print("Digite sua nota do 3ºbimestre: ");
        short nota3 = mouse.nextShort();
        System.out.print("Digite sua nota do 4ºbimestre: ");
        short nota4 = mouse.nextShort();

        int soma = nota1 + nota2 + nota3 + nota4;
        double media = soma / 4.0d;
        System.out.println("Sua média é de: " + media);
        if (media >= 6){
            System.out.println("Você está APROVADO! Parabéns!!");
        }else {
            System.out.println("Você está REPROVADO!");
        }
        System.out.println("-----------------------------------");
    }
}

