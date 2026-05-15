import java.util.NoSuchElementException;

public class Pilha<E> {

	private Celula<E> topo;
	private Celula<E> fundo;

	public Pilha() {

		Celula<E> sentinela = new Celula<E>();
		fundo = sentinela;
		topo = sentinela;

	}

	public boolean vazia() {
		return fundo == topo;
	}

	public void empilhar(E item) {

		topo = new Celula<E>(item, topo);
	}

	public E desempilhar() {

		E desempilhado = consultarTopo();
		topo = topo.getProximo();
		return desempilhado;

	}

	public E consultarTopo() {

		if (vazia()) {
			throw new NoSuchElementException("Nao há nenhum item na pilha!");
		}

		return topo.getItem();

	}

	/**
	 * Cria e devolve uma nova pilha contendo os primeiros numItens elementos
	 * do topo da pilha atual.
	 * 
	 * Os elementos são mantidos na mesma ordem em que estavam na pilha original.
	 * Caso a pilha atual possua menos elementos do que o valor especificado,
	 * uma exceção será lançada.
	 *
	 * @param numItens o número de itens a serem copiados da pilha original.
	 * @return uma nova instância de Pilha<E> contendo os numItens primeiros elementos.
	 * @throws IllegalArgumentException se a pilha não contém numItens elementos.
	 */
	public Pilha<E> subPilha(int numItens) {
		
		Pilha<E> auxiliar = new Pilha<E>();
		Pilha<E> resultado = new Pilha<E>();
		Celula<E> atual = topo;

		for (int i = 0; i < numItens; i++) {
			if (atual == fundo) {
				throw new IllegalArgumentException("A pilha não contém " + numItens + " elementos.");
			}
			auxiliar.empilhar(atual.getItem());
			atual = atual.getProximo();
		}

		while (!auxiliar.vazia()) {
			resultado.empilhar(auxiliar.desempilhar());
		}

		return resultado;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Celula<E> atual = topo;
		while (atual != fundo) {
			sb.append(atual.getItem());
			if (atual.getProximo() != fundo) {
				sb.append(", ");
			}
			atual = atual.getProximo();
		}
		sb.append("]");
		return sb.toString();
	}
}