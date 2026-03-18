package br.com.fiapride.model;

// Classe = Veiculos
public class Veiculos {
	
// Atributos:
	public String dono;
	public String placa;
	public int gasolina;
	
// Quanto de gasolina entrou no tanque
	public void adicionarGasolina(int litro) {
	    this.gasolina = this.gasolina + litro; // Adicionado 'this.' para clareza
	}


// Quanto gasta para colocar gasolina
	public void gastoGasolina(double litro) {
	    this.gasolina = (int) (this.gasolina - litro);
	}
}
