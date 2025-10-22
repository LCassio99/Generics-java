// Classe principal
public class Main {
    public static void main(String[] args) {
        // Cria uma garagem que aceita QUALQUER tipo de carro (usando a classe base)
        Garagem<Carro> garagem = new Garagem<>();

        // Adiciona diferentes tipos de carros
        garagem.adicionarCarro(new Sedan("Civic", "Honda"));
        garagem.adicionarCarro(new SUV("Compass", "Jeep"));
        garagem.adicionarCarro(new Esportivo("911 Turbo", "Porsche"));

        System.out.println("Lista de carros na garagem:");
        garagem.listarCarros();

        System.out.println("\nTestando aceleração:");
        garagem.testarCarros();
    }
}