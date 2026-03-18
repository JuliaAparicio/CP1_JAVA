package br.com.fiapride.main;

// Import localizar a classe 
import br.com.fiapride.model.Veiculos;

public class SistemaPrincipal {
    
    public static void main(String[] args) {
        
    	// Cria (instancia) o objeto na memória a partir do molde da classe Veiculos
    	Veiculos carro1 = new Veiculos();
    	
    	// Define o nome do proprietário deste veículo específico
    	carro1.dono = "Carlos"; 

    	// Atribui a identificação da placa ao objeto
    	carro1.placa = "ABC-1234";

    	// Inicializa o nível de combustível com zero (estado inicial)
    	carro1.gasolina = 0; 

    	// Chama o método para somar 50 litros ao nível de gasolina atual
    	carro1.adicionarGasolina(50);

    	// Chama o mesmo método novamente, somando mais 100 litros (totalizando 150)
    	carro1.adicionarGasolina(100);
        System.out.println("Dono: " + carro1.dono + " | Placa: " + carro1.placa + " | Gasolina: " + carro1.gasolina);
    }
}