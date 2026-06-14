package blacarcar;

import java.util.Arrays;
import java.util.Objects;

public class Pass {
	
	private String nome;
	private String cpf;
	private String[] pontos = new String[3];
	private String link;
	
	public Pass(String nome, String cpf, String[] pontos) {
		this.nome = nome;
		this.cpf = cpf;
		this.pontos = pontos;
	}
	
	public Pass(String nome, String cpf, String link, String[] pontos) {
		this.nome = nome;
		this.cpf = cpf;
		this.pontos = pontos;
		this.link = link;
	}
	
	public void atualizarLink(String novoLink) {
		this.link = novoLink;
	}
	
	
	public String getCpf() {
		return cpf;
	}

	public String getNome() {
		return nome;
	}

	public String getLink() {
		return link;
	}

	public String[] getPontos() {
		return pontos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cpf);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pass other = (Pass) obj;
		return Objects.equals(cpf, other.cpf);
	}

	@Override
	public String toString() {
		return "Pass [nome=" + nome + ", cpf=" + cpf + ", pontos=" + Arrays.toString(pontos) + ", link=" + link + "]";
	}
	
	
}
