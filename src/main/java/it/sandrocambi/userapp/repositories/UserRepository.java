package it.sandrocambi.userapp.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import it.sandrocambi.userapp.entities.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long>{
	
	@Query(value = "SELECT u_id,\n"
			+ "            nome,\n"
			+ "            cognome,\n"
			+ "            email,\n"
			+ "            indirizzo\n"
			+ "       FROM utente\n"
			+ "      WHERE (UPPER(nome) = UPPER(:nome) OR :nome IS NULL)\n"
			+ "        AND (UPPER(cognome) = UPPER(:cognome) OR :cognome IS NULL)",
	  nativeQuery = true)
	public List<UserEntity> findUsersByNameOrSurname(@Param("nome") String name, @Param("cognome") String surname);
	
	// Con la generazione automatica della query non viene fatta la UPPER sui campi di ricerca
	// per questo la ricerca non è Case-Insesitive:
	// public List<UserEntity> findUsersByNomeOrCognome(String nome, String cognome);

}
