package Aula010;

public class Avg extends Avaliacao {
	private int numeroQuestoes;
	private int qtdQuestoes;
	private int qtdAcertos;

	public int getQtdQuestoes() {
		return qtdQuestoes;
	}

	public void setQtdQuestoes(int qtdQuestoes) {
		this.qtdQuestoes = qtdQuestoes;
	}

	public int getQtdAcertos() {
		return qtdAcertos;
	}

	public void setQtdAcertos(int qtdAcertos) {
		this.qtdAcertos = qtdAcertos;
	}

	public int getNumeroQuestoes1(int i) {
		return numeroQuestoes;
	}

	public void setNumeroQuestoes(int numeroQuestoes) {
		this.numeroQuestoes = numeroQuestoes;
	}

	public void getNumeroQuestoes(int i) {
		// TODO Auto-generated method stub
		
	}

	public String getNumeroQuestoes() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public void calcularNota(){
		
		this.nota = (qtdQuestoes / 10) * qtdAcertos;
		
		System.out.println("Nota: " + this.nota);
	}

}
