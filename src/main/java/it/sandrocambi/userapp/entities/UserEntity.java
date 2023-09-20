package it.sandrocambi.userapp.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="UTENTE")
public class UserEntity {
	
	@Id
	@Column(name="U_ID", nullable=false)
	private long userId;
	@Column(name="NOME", nullable=false, length=50)
	private String nome;
	@Column(name="COGNOME", nullable=false, length=50)
	private String cognome;
	@Column(name="EMAIL", nullable=true, length=30)
	private String email;
	@Column(name="INDIRIZZO", nullable=true, length=100)
	private String indirizzo;
	
	public long getUserId() {
		return userId;
	}
	
	public void setUserId(long userId) {
		this.userId = userId;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getCognome() {
		return cognome;
	}
	
	public void setCognome(String cognome) {
		this.cognome = cognome;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getIndirizzo() {
		return indirizzo;
	}
	
	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cognome, email, indirizzo, nome, userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserEntity other = (UserEntity) obj;
		return Objects.equals(cognome, other.cognome) && Objects.equals(email, other.email)
				&& Objects.equals(indirizzo, other.indirizzo) && Objects.equals(nome, other.nome)
				&& userId == other.userId;
	}

	@Override
	public String toString() {
		return "UserEntity [userId=" + userId + ", nome=" + nome + ", cognome=" + cognome + ", email=" + email
				+ ", indirizzo=" + indirizzo + "]";
	}

}
