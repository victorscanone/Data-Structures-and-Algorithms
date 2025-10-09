import java.util.ArrayList;

public class Listas {
    private ArrayList<String> lista;

    public Listas() {
        this.lista = new ArrayList<String>();
    }

    public ArrayList<String> getLista() {
        return lista;
    }

    public void setLista(ArrayList<String> lista) {
        this.lista = lista;
    }

    public String inserir(String item) {
        lista.add(item);
        return "Inserido!\n";
    }

    public String tamanho() {
        return String.format("Tamanho = %d\n", lista.size());
    }

    public String remover(int item) {
        lista.remove(item);
        return String.format("Item do index %d removido!\n", item);
    }

    public String inserirNo(int index, String item) {
        lista.add(index, item);
        return String.format("Item %s inserido no index %d!\n", item, index);
    }

    public String settarPosicao(int index, String item) {
        lista.set(index, item);
        return String.format("Item do index %d alterado para: %s!\n", index, item);
    }

    public String acessar(int index) {
        return String.format("O item do index %d é: %s!\n", index, lista.get(index));
    }
}
