package visao;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import modelo.CifraDeCesar;

import erros.DecifragemInvalidaException;
import erros.ArquivoNaoAbertoException;
import servicos.ManipulaArquivoTexto;

import menu.Menu;

public class Enigma {
	
	
	public static ArrayList<CifraDeCesar> cifras = null;
	public static ManipulaArquivoTexto manipulaArquivo = new ManipulaArquivoTexto("cifras.txt");
	public static Scanner sc = new Scanner(System.in);
	
	public static void carregarCifras() {
		try {
			manipulaArquivo.abrirPraLeitura();
			cifras = new ArrayList<>(manipulaArquivo.lerLista(CifraDeCesar.class));
		}catch(FileNotFoundException e) {
			cifras = new ArrayList<>();
			System.out.println("Arquivo de cifras não encontrado");
		}catch(Exception e) {
			System.out.println("Erro inesperado ao carregar cifras\n" + e.getMessage());
			e.printStackTrace();
		}finally {
			manipulaArquivo.fecharArquivo();
		}
	}
	
	public static boolean salvar() {
		try {
			manipulaArquivo.abrirPraGravacao();
			manipulaArquivo.gravarLista(cifras);
			System.out.println("Salvo com sucesso");
			return true;
		}catch(FileNotFoundException e) {
			System.out.println("Erro ao salvar, arquivo não encontrado ou erro na criação do arquivo");
			System.out.println(e.getMessage());
			return false;
		}catch(ArquivoNaoAbertoException e) {
			System.out.println("Erro inesperado ao salvar\n" + e.getMessage());
			e.printStackTrace();
			return false;
		}finally {
			manipulaArquivo.fecharArquivo();
		}
	}
	
	public static void main(String[] args) {
		carregarCifras();
		if(cifras != null) {
			Menu mainMenu = new Menu("Enigma");
			
			boolean[] sair = new boolean[]{false};
			
			mainMenu.addOption("Sair", ()->{
				if(salvar()) {
					sair[0] = true;
				}else {
					System.out.println("Deseja sair sem salvar?[S/N]");
					String userResponse = sc.nextLine().toUpperCase();
					if(userResponse.equals("S")) {
						sair[0] = true;
					}
				}
			});
			
			mainMenu.addOption("Listar mensagens cifradas", ()->{
				int i = 0;
				for(CifraDeCesar cifras : cifras) {
					System.out.println((i++) + " - " + cifras.getMsgCifrada());
				}
			});
			
			
			mainMenu.addOption("Decifrar Mensagem", ()->{
				mainMenu.runOption(1);
				System.out.print("Digite o numero da msg que quer decifrar:");
				int num = sc.nextInt();
				sc.nextLine();
				if(num < cifras.size()) {
					
					boolean desistiuOuAcertou = false;
					do {
						System.out.print("Digite sua tentativa: ");
						String tentativa = sc.nextLine();
						try {
							cifras.get(num).verificarDecifragem(tentativa);
							System.out.println("Parabéns vc acertou!!!!");
							desistiuOuAcertou = true;
						}catch(DecifragemInvalidaException e) {
							System.out.println("Vc errou!!");
							System.out.println("Vc quer desistir igual ela/ele desistiu de vc? [S/N]");
							String userResponse = sc.nextLine().toUpperCase();
							if(userResponse.equals("S")) {
								System.out.println("Vc nunca vai vencer na vida desistindo assim");
								desistiuOuAcertou = true;
							}
							
						}
					}while(desistiuOuAcertou == false);
					
					
				}else {
					System.out.println("Esse número não representa nenhuma das cifras cadastradas");
				}
			});
			
			
			mainMenu.addOption("Adicionar mensagem", ()->{
				System.out.print("Digite a chave: ");
				int chave = sc.nextInt();
				sc.nextLine();
				
				System.out.print("Digite a msg que quer cifrar: ");
				String msg = sc.nextLine();
				
				cifras.add(new CifraDeCesar(msg, chave));
			});
			
			while(sair[0] == false) {
				mainMenu.start();
			}
			
			
		}
	}
}
