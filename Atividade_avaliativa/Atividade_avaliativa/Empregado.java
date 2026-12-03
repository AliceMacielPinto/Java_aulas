package Atividade_avaliativa;

public class Empregado {

	    private String nome;
	    private String sobrenome;
	    private float salarioMensal;

	    public Empregado(String nome, String sobrenome, float salarioMensal) {
	        this.nome = nome;
	        this.sobrenome = sobrenome;
	        this.salarioMensal = salarioMensal > 0 ? salarioMensal : 0; 
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getSobrenome() {
	        return sobrenome;
	    }

	    public void setSobrenome(String sobrenome) {
	        this.sobrenome = sobrenome;
	    }

	    public float getSalarioMensal() {
	        return salarioMensal;
	    }

	    public void setSalarioMensal(float salarioMensal) {
	        this.salarioMensal = salarioMensal > 0 ? salarioMensal : 0;
	    }

	    public void aplicarAumento(int percentual) {
	        if (percentual > 0) {
	            this.salarioMensal += this.salarioMensal * percentual / 100;
	        }
	    }

	    public float calcularGanhoAnual() {
	        return this.salarioMensal * 12;
	}

}
