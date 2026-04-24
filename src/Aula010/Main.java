package Aula010;

public class Main {

	public static void main(String[] args) {
	Avg avg = new Avg();
   
	
	avg.setDisciplina("POO");
	avg.setNota(10);
    avg.setData("13/05/206");
    avg.setNumeroQuestoes(30);
    
    System.out.println( "Disciplina:" +avg.getDisciplina());
    System.out.println( "Questão:" +avg.getNumeroQuestoes());
    
   Avi avi = new Avi();
   avi.setDisciplina("POO");
   avi.setNota(9);
   avi.setData("13/05/206");
   avi.setRespostaDissertativa(20);
   
   Avc avc = new Avc();
   avc.setDisciplina("POO");
	avc.setNota(10);
   avc.setData("13/05/206");
   avc.setTemaTrabalho(30);
   
   avi.calcularNota();
   avg.calcularNota();
   
   avg.setQtdQuestoes(10);
   avg.setQtdAcertos(7);
   
   
	}

}
