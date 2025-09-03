package fag;

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
	Scanner scanner = new Scanner (System.in);
	
	for (int i = 0; i <=3; i++) {
		
		System.out.println("Nome do aluno:");
		String nome = scanner.nextLine();
	    System.out.println("Nota 1:");
	    double n1 =  scanner.nextDouble();
	    System.out.println("Nota 2:");
	    double n2 = scanner.nextDouble();
	    System.out.println("Nota 3:");
	    double n3 = scanner.nextDouble();
	    
double media = calcularMedia (n1,n2,n3);
String status = verificarAprovacao(media); 
exibirResultado(nome, media,n1,n2,n3,status);
	}
	
scanner.close();
		

	}
public static double calcularMedia (double n1, double n2, double n3) {
return ((n1+n2+n3)/3);
	
}

public static String verificarAprovacao (double media) {
	
	if (media >= 7) {
		return ("APROVADO");
		
	}else{
		return ("REPROVADO");
	}
	
}

public static void exibirResultado (String nome, double media, double n1, double n2, double n3, String status) {
	
	System.out.println("Nome:" + nome);
	System.out.println("Media:"+ media);
	System.out.println("Notas:"+ n1 + n2 + n3);
	System.out.println("Status:" + status);
}
	
	
}
