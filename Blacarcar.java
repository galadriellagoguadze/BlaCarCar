package blacarcar;

import java.util.ArrayList;
import java.util.HashMap;

public class Blacarcar {
	
	private ArrayList<Viagem> viagens;
	private HashMap<String, Pass> passageiros;
	
	

	public Blacarcar() {
		this.viagens = new ArrayList<>();
		this.passageiros = new HashMap<>();
	}

	public int cadastrarViagem(String motorista, String descricao, int vagas, String contato, String[] pontos) {
		Viagem v = new Viagem(motorista, descricao, vagas, contato, pontos);
		viagens.add(v);
		return viagens.size() - 1;
	}

	public boolean cadastrarPassageiro(String nome, String cpf, String link, String[] pontos) {
		Pass p = new Pass(nome, cpf, link, pontos);
		
		if(passageiros.containsKey(cpf)) {
			return false;
		}
		passageiros.put(cpf, p);
		return true;
	}

	public boolean cadastrarPassageiro(String nome, String cpf, String[] pontos) {
		Pass p = new Pass(nome, cpf, pontos);
		
		if(passageiros.containsKey(cpf)) {
			return false;
		}
		passageiros.put(cpf, p);
		return true;
	}

	public void atualizarLinkPerfil(String cpf, String novoLink) {
		Pass p = passageiros.get(cpf);
		if(p == null) {
			throw new IllegalArgumentException("cpf inexistente");
		}
		p.atualizarLink(novoLink);
	}

	public String[] listarPassageiros() {
		String[] lista = new String[passageiros.size()];
		int id = 0;
		for(Pass p : passageiros.values()) {
			lista[id] = p.toString();
			id++;
		}
		return lista;
	}

	public void solicitarVaga(String cpf, int indexViagem) {
		Pass p = passageiros.get(cpf);
		if(p == null) {
			throw new IllegalArgumentException("cpf inexistente");
		}
		Viagem v = viagens.get(indexViagem);
		v.inscrever(p);
	}

	public String[] listarPassageirosInscritosViagem(int indexViagem) {
		Viagem v = viagens.get(indexViagem);
		String[] lista = new String[v.getPassageirosI().size()];
		int id = 0;
		for(Pass p : v.getPassageirosI()) {
			int c = calcularCompatibilidade(p.getCpf(), indexViagem);
			lista[id] = p.getNome() + p.getLink() + c;
			id++;
		}
		return lista;
	}

	public String[] listarPassageirosConfirmadosViagem(int indexViagem) {
		Viagem v = viagens.get(indexViagem);
		String[] lista = new String[v.getPassageirosC().size()];
		int id = 0;
		for(Pass p : v.getPassageirosC()) {
			int c = calcularCompatibilidade(p.getCpf(), indexViagem);
			lista[id] = p.getNome() + p.getLink() + c;
			id++;
		}
		return lista;
	}

	public String[] listarPassageirosInscritosCompativeis(int indexViagem, int compatibilidade) {
		Viagem v = viagens.get(indexViagem);
		String[] lista = new String[v.getPassageirosI().size()];
		int id = 0;
		for(Pass p : v.getPassageirosI()) {
			int c = calcularCompatibilidade(p.getCpf(), indexViagem);
			if(c >= compatibilidade) {
			lista[id] = p.getNome() + p.getLink() + c;
			id++;}
		}
		return lista;
	}

	public int calcularCompatibilidade(String cpf, int indexViagem) {
		Pass p = passageiros.get(cpf);
		if(p == null) {
			throw new IllegalArgumentException("cpf inexistente");
		}
		Viagem v = viagens.get(indexViagem);
		int i = 0;
		for(String p1 : p.getPontos()) {
			for(String p2 : v.getPontos()) {
				if(p1.equals(p2)) {
					i++;
				}
			}
		}
		switch(i) {
		case 0:
			return 0;
		case 1:
			return 30;
		case 2:
			return 70;
		case 3: 
			return 100;
		default:
			return -1;
		}
	}

	public String[] confirmarPassageiros(int indexViagem, int compatibilidade) {
		Viagem v = viagens.get(indexViagem);
		String[] lista = new String[v.getVagas()];
		int id = 0;
		for(Pass p : v.getPassageirosI()) {
			int c = calcularCompatibilidade(p.getCpf(), indexViagem);
			if(v.isDisponivel() && c >=compatibilidade) {
				v.getPassageirosC().add(p);
				lista[id] = p.getNome() + p.getLink() + c;
				id++;
			}
		}
		return lista;
	}  
}
