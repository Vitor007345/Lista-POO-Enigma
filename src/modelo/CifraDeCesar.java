
/*
 *usei o ASC II inteiro como alfabeto pra cifra de cesar pq fica mais dificil de decifrar sendo mais seguro,
 *além de suportar frases com mais caracteres além de letras e facilitar mto o código
 **/


package modelo;

import erros.DecifragemInvalidaException;
import servicos.Serializable;

public class CifraDeCesar implements Serializable{
	private final int chave;
	private final String msgCifrada;
	
	public CifraDeCesar(String msg, int chave) {
		this.chave = chave;
		this.msgCifrada = this.cifrarMsg(msg);
	}
	
	public CifraDeCesar(int chave, String msgCifrada) {
		this.chave = chave;
		this.msgCifrada = msgCifrada;
	}
	
	public CifraDeCesar(String cifraSerializada) {
		String[] atributos = cifraSerializada.split(";");
		this.chave = Integer.parseInt(atributos[0]);
		this.msgCifrada = atributos[1];
	}
	
	
	public int getChave() {
		return chave;
	}
	public String getMsgCifrada() {
		return msgCifrada;
	}
	
	
	public String cifrarMsg(String msg) {
		char[] msgCharArr = msg.toCharArray();
		for(int i = 0; i < msg.length(); i++) {
			msgCharArr[i] += this.chave;
		}
		return new String(msgCharArr);
	}
	
	
	public String decifrarMsg() {
		char[] msgCharArr = this.msgCifrada.toCharArray();
		for(int i = 0; i < this.msgCifrada.length(); i++) {
			msgCharArr[i] -= this.chave;
		}
		return new String(msgCharArr);
	}
	
	
	/*
	public boolean verificarDecifragem(String msgDecifrada) {
		return msgDecifrada.equals(this.decifrarMsg());
	}
	*/
	
	public void verificarDecifragem(String msgDecifrada) throws DecifragemInvalidaException{
		if(!msgDecifrada.equals(this.decifrarMsg())) {
			throw new DecifragemInvalidaException();
		}
	}


	@Override
	public String serialize() {
		return this.getChave() + ";" + this.getMsgCifrada() + ";";
	}
	
	
	
	
	
	
	
	
	
	
	
}
