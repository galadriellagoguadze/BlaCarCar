package blacarcar;

import java.util.ArrayList;

public class Viagem {
	
	private String nome;
	private String desc;
	private int vagas;
	private String ctt;
	private String[] pontos = new String[3];
	private ArrayList<Pass> passageirosC= new ArrayList<>();
	private ArrayList<Pass> passageirosI= new ArrayList<>();
	
	public Viagem(String nome, String desc, int vagas, String ctt, String[] pontos) {
		this.nome = nome;
		this.desc = desc;
		this.vagas = vagas;
		this.ctt = ctt;
		this.pontos = pontos;
	}

	public String[] getPontos() {
		return pontos;
	}
	
	public int getVagas() {
		return vagas;
	}

	public boolean isDisponivel() {
		if(passageirosC.size() < vagas) {
			return true;
		}
		return false;
	}
	
	public void inscrever (Pass p) {
		if(isDisponivel()) {
			passageirosI.add(p);
		}
	}

	public ArrayList<Pass> getPassageirosC() {
		return passageirosC;
	}

	public ArrayList<Pass> getPassageirosI() {
		return passageirosI;
	}
	
	
}
