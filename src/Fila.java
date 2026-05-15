import java.util.NoSuchElementException;

public class Fila<E> {

    private Celula<E> frente;
    private Celula<E> tras;

    public Fila() {
        Celula<E> sentinela = new Celula<E>();
        frente = sentinela;
        tras = sentinela;
    }

    public boolean vazia() {
        return frente == tras;
    }

    public void enfileirar(E item) {
        Celula<E> novaCelula = new Celula<E>(item);
        tras.setProximo(novaCelula);
        tras = novaCelula;
    }

    public E desenfileirar() {
        E desenfileirado = consultarFrente();
        frente = frente.getProximo();
        if (frente == tras) {
            tras = frente;
        }
        return desenfileirado;
    }

    public E consultarFrente() {
        if (vazia()) {
            throw new NoSuchElementException("Não há nenhum item na fila!");
        }
        return frente.getProximo().getItem();
    }

    /**
     * Conta quantas ocorrências de um determinado elemento existem na fila.
     * @param elemento O elemento a ser contado.
     * @return O número de ocorrências do elemento na fila.
     */
    public int contarOcorrencias(E elemento) {
        int contador = 0;
        Celula<E> atual = frente.getProximo();
        while (atual != null) {
            if (atual.getItem() != null && atual.getItem().equals(elemento)) {
                contador++;
            }
            atual = atual.getProximo();
        }
        return contador;
    }

    /**
     * Desenfileira os primeiros numItens elementos da fila atual, respeitando a ordem de
     * chegada, e retorna esses elementos estruturados em uma nova Fila flexível.
     * Caso a fila original possua menos de numItens itens, o método deve extrair apenas
     * os itens disponíveis, esvaziando a fila de origem.
     *
     * @param numItens o número de itens a serem extraídos da fila.
     * @return uma nova instância de Fila<E> contendo os elementos extraídos.
     */
    public Fila<E> extrairLote(int numItens) {
        Fila<E> novaFila = new Fila<E>();
        int extraidos = 0;
        while (!vazia() && extraidos < numItens) {
            novaFila.enfileirar(desenfileirar());
            extraidos++;
        }
        return novaFila;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Celula<E> atual = frente.getProximo();
        while (atual != null) {
            sb.append(atual.getItem());
            if (atual.getProximo() != null) {
                sb.append(", ");
            }
            atual = atual.getProximo();
        }
        sb.append("]");
        return sb.toString();
    }
}
