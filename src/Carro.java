import java.util.ArrayList;
import java.util.List;

// Classe abstrata base
abstract class Carro {
    private String modelo;
    private String marca;

    public Carro(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    // Método abstrato — cada tipo de carro pode implementar à sua maneira
    public abstract void acelerar();

    @Override
    public String toString() {
        return marca + " " + modelo;
    }
}

// Classe concreta 1
class Sedan extends Carro {
    public Sedan(String modelo, String marca) {
        super(modelo, marca);
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo() + " acelerando suavemente...");
    }
}

// Classe concreta 2
class SUV extends Carro {
    public SUV(String modelo, String marca) {
        super(modelo, marca);
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo() + " acelerando com força!");
    }
}

// Classe concreta 3
class Esportivo extends Carro {
    public Esportivo(String modelo, String marca) {
        super(modelo, marca);
    }

    @Override
    public void acelerar() {
        System.out.println(getMarca() + " " + getModelo() + " acelerando a 300 km/h!");
    }
}

// Classe genérica que aceita QUALQUER tipo de Carro
class Garagem<T extends Carro> {
    private List<T> carros = new ArrayList<>();

    public void adicionarCarro(T carro) {
        carros.add(carro);
    }

    public void listarCarros() {
        for (T carro : carros) {
            System.out.println(carro);
        }
    }

    public void testarCarros() {
        for (T carro : carros) {
            carro.acelerar();
        }
    }
}
