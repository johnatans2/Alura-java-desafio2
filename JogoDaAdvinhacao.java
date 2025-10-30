import java.util.Scanner;
import java.util.Random;
public class JogoDaAdvinhacao{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		int numeroSecreto=new Random().nextInt(100);
		int numeroDigitado=0;
		for(int tentativas=5;tentativas!=0;tentativas--){
			System.out.println(String.format("Você tem %d %s para encontrar o número secreto.\nDigite um número entre 0 e 100 para tentar encontrar o número secreto:",tentativas,tentativas==1?"tentativa":"tentativas"));
			numeroDigitado=input.nextInt();
			if(numeroDigitado==numeroSecreto)break;
			else System.out.println(numeroDigitado>numeroSecreto?"O número secreto é menor!":"O número secreto é maior!");
		}
		System.out.println(numeroDigitado==numeroSecreto?"Parabéns! Você conseguiu encontrar o número secreto, que era: "+numeroSecreto:"Que pena... você não conseguiu encontrar o número secreto, que era: "+numeroSecreto);
	}
}