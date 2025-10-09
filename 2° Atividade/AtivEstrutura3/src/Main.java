public class Main {
    public static void main(String[] args) {

        /*
        1) Levando em consideração uma lista inicialmente vazia
        e que as seguintes operações foram realizadas, responda:

        1. add(l, '%')
        2. add(l, ‘!’)
        3. size()
        4. Add_pos(l, ‘#’, 2)
        5. delete(l, 1)
        6. set(l, ‘@’, 2)
        7. get(l, 2)
        8. add_pos(l, ‘&’, 2)
        9. add_pos(l, ‘+’, 1)
        10. get(3)
        11. delete(2)
        12. set(l, ‘$’, 3)
        13. size()

        a) Qual o estado da lista após o passo 2?
        A lista está = [%, !]

        b) Qual o estado da lista após o passo 5?
        A lista está = [%, #]

        c) Qual o estado da lista após o passo 8?
        A lista está = [%, #, &]

        d) Qual o retorno do passo 10?
        O retorno indica que o item do index 3 é &

        e) Qual o estado da lista após o passo 12?
        O passo 12 em si dá erro de IndexOutOfBoundsException, pois, não existe item no index 3 para que possa
        haver uma alteração. Mas a lista fica = [%, +, &]

        f) Qual o retorno do passo 13?
        O retorno indica que o tamanho da lista é = 3.

        */

        Listas lista = new Listas();

        System.out.println("1°");
        System.out.println(lista.inserir("%"));

        System.out.println("2°");
        System.out.println(lista.inserir("!"));

        System.out.println("3°");
        System.out.println(lista.tamanho());

        System.out.println("4°");
        System.out.println(lista.inserirNo(2, "#"));

        System.out.println("5°");
        System.out.println(lista.remover(1));

        // Vai dar o erro: IndexOutOfBoundsException.
        // System.out.println("6°");
        // System.out.println(lista.settarPosicao(2, "@"));

        // Vai dar o erro: IndexOutOfBoundsException.
        // System.out.println("7°");
        // System.out.println(lista.acessar(2));

        System.out.println("8°");
        System.out.println(lista.inserirNo(2, "&"));

        System.out.println("9°");
        System.out.println(lista.inserirNo(1, "+"));

        System.out.println("10°");
        System.out.println(lista.acessar(3));

        System.out.println("11°");
        System.out.println(lista.remover(2));

        // Vai dar o erro: IndexOutOfBoundsException, pois, não existe item no index 3.
        // System.out.println("12°");
        // System.out.println(lista.settarPosicao(3, "$"));

        System.out.println("13°");
        System.out.println(lista.tamanho());
    }
}
