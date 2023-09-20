package it.sandrocambi.userapp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.sandrocambi.userapp.domain.Result;
import it.sandrocambi.userapp.domain.User;
import it.sandrocambi.userapp.entities.UserEntity;
import it.sandrocambi.userapp.exceptions.EmptyRequestException;
import it.sandrocambi.userapp.exceptions.NoDataFoundException;
import it.sandrocambi.userapp.exceptions.UserNotFoundException;
import it.sandrocambi.userapp.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	UserRepository userRepository;
	
	public User findById(long userId) {
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
		return buildBeanFromEntity(userEntity);
	}

	@Override
	public List<User> findAllUsers() {
		List<UserEntity> userEntities = (List<UserEntity>) userRepository.findAll();
		
		if (userEntities != null && !userEntities.isEmpty()) {
			// Trasforma le entity in bean e li raccoglie in una List
			List<User> usersList = userEntities.stream().map(u -> buildBeanFromEntity(u)).collect(Collectors.toList());
			return usersList;
			
		} else {
			// Nessun utente trovato
			throw new NoDataFoundException();
		}
	}

	@Override
	public Result addUser(User user) {
		// Persiste il bean solo se non vuoto
		if (user != null) {
			UserEntity userEntity = buildEntityFromBean(user);
			userRepository.save(userEntity);
			
			return new Result("OK", String.format("Utente ID = %s inserito con successo", user.getUserId()));
			
		} else {
			throw new EmptyRequestException();
		}
	}

	@Override
	public Result updateUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Result cancelUser(long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> findUserByName(String nome, String cognome) {
		// TODO Auto-generated method stub
		return null;
	}
	
	// Metodi Utilita
	private static User buildBeanFromEntity(UserEntity userEntity) {
		User userBean = new User();
		
		if (userEntity != null) {
			userBean.setUserId(userEntity.getUserId());
			userBean.setNome(userEntity.getNome());
			userBean.setCognome(userEntity.getCognome());
			userBean.setEmail(userEntity.getEmail());
			userBean.setIndirizzo(userEntity.getIndirizzo());
		}
		
		return userBean;
	}
	
	private static UserEntity buildEntityFromBean(User user) {
		UserEntity userEntity = new UserEntity();
		
		if (user != null) {
			userEntity.setUserId(user.getUserId());
			userEntity.setNome(user.getNome());
			userEntity.setCognome(user.getCognome());
			userEntity.setEmail(user.getEmail());
			userEntity.setIndirizzo(user.getIndirizzo());
		}
		
		return userEntity;
	}
	
	

}
