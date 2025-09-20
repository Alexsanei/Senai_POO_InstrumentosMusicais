import java.util.ArrayList; // importa a arrayList
import java.util.List; // Importa a Lista

public class MainInstrumento {
    public static void main(String[] args) {
        // Criar uma lista de instrumentos
        List<Instrumento> instrumentos = new ArrayList<>();

        // Adicionar instrumentos diferentes na lista
        instrumentos.add(new Violao());
        instrumentos.add(new Piano());
        instrumentos.add(new Bateria());

        // Usar polimorfismo para tocar todos os instrumentos
        for (Instrumento inst : instrumentos) { 
            inst.tocar();
        // for = inicio do laço de repetição
        //(Instrumento inst : instrumentos) = Para cada objeto INST do tipo Instrumento dentro da lista instrumentos
        // inst = A variável que representa o instrumento atual
        //inst.tocar(); = Chama o método tocar() para esse instrumento
        }
    }
}