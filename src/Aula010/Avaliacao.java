package Aula010;

public class Avaliacao {
	protected String data;
	protected String disciplina;
	protected double nota;
	
	public String getData() {
		return data;
	}
	
	public void setData(String data) {
		this.data = data;
	}
	public String getDisciplina() {
		return disciplina;
	}
	public void setDisciplina(String disciplina) {
		this.disciplina = disciplina;
	}
	public double getNota() {
		return nota;
	}
	public void setNota(double nota) {
		this.nota = nota;
	}
	
	
	public void calcularNota( ) {
		System.out.println("Nota: "+ this.nota);
	}

		
	}
	


