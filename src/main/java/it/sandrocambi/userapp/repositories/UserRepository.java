package it.sandrocambi.userapp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import it.sandrocambi.userapp.entities.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long>{

}
