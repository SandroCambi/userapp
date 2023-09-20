package it.sandrocambi.userapp.domain;

public class Result {
	
	private String esito;
	private String messaggio;
	
	public Result(String esito, String messaggio) {
		this.esito = esito;
		this.messaggio = messaggio;
	}
	
	public String getEsito() {
		return esito;
	}
	
	public void setEsito(String esito) {
		this.esito = esito;
	}
	
	public String getMessaggio() {
		return messaggio;
	}
	
	public void setMessaggio(String messaggio) {
		this.messaggio = messaggio;
	}

	@Override
	public String toString() {
		return "Result [esito=" + esito + ", messaggio=" + messaggio + "]";
	}
	
}
