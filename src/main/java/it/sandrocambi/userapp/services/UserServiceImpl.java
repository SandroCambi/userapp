package it.sandrocambi.userapp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import it.sandrocambi.userapp.domain.User;
import it.sandrocambi.userapp.entities.UserEntity;
import it.sandrocambi.userapp.exceptions.EmptyRequestException;
import it.sandrocambi.userapp.exceptions.NoDataFoundException;
import it.sandrocambi.userapp.exceptions.UserNotFoundException;
import it.sandrocambi.userapp.repositories.UserRepository;
import it.sandrocambi.userapp.utility.CSVManager;

@Service
public class UserServiceImpl implements UserService {
	
	private static final Logger LOG = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	private UserRepository userRepository;
	
	public User findById(long userId) {
		LOG.info(String.format("Retrieving User: %d", userId));
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
		return buildBeanFromEntity(userEntity);
	}

	@Override
	public List<User> findAllUsers() {
		LOG.info("Retrieving whole Users list");
		List<UserEntity> userEntities = (List<UserEntity>) userRepository.findAll();
		
		if (userEntities != null && !userEntities.isEmpty()) {
			// Trasforma le entity in bean e li raccoglie in una List
			LOG.info(String.format("Retrieved %d Users", userEntities.size()));
			List<User> usersList = userEntities.stream().map(u -> buildBeanFromEntity(u)).collect(Collectors.toList());
			return usersList;
			
		} else {
			// Nessun utente trovato
			LOG.error("No user found");
			throw new NoDataFoundException();
		}
	}

	@Override
	public void addUser(User user) {
		// Persiste il bean solo se non vuoto
		if (user != null) {
			LOG.info(String.format("Inserting User: %d", user.getUserId()));
			
			UserEntity userEntity = buildEntityFromBean(user);
			userRepository.save(userEntity);
			
			LOG.info(String.format("Inserted User: %d", user.getUserId()));
			
		} else {
			LOG.error("Request body is empty on Insert");
			throw new EmptyRequestException();
		}
	}

	@Override
	public void updateUser(User user) {
		// Aggiorna la entity solo se presente
		if (user != null) {
			LOG.info(String.format("Updating User: %d", user.getUserId()));
			
			UserEntity userEntity = userRepository.findById(user.getUserId()).orElseThrow(() -> new UserNotFoundException(user.getUserId()));
			// Update record
			userEntity.setNome(user.getNome());
			userEntity.setCognome(user.getCognome());
			userEntity.setEmail(user.getEmail());
			userEntity.setIndirizzo(user.getIndirizzo());
			
			userRepository.save(userEntity);
			
			LOG.info(String.format("Updated User: %d", user.getUserId()));
			
		} else {
			LOG.error("Request body is empty on Update");
			throw new EmptyRequestException();
		}
	}

	@Override
	public void cancelUser(long userId) {
		// Cancella la entity solo se presente altrimenti UserNotFound
		LOG.info(String.format("Deleting User: %d", userId));
		UserEntity userEntity = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
		
		userRepository.delete(userEntity);
		
		LOG.info(String.format("Deleted User: %d", userId));
	}

	@Override
	public List<User> findUsersByNameOrSurname(String name, String surname) {
		LOG.info("Retrieving Users list filtering with parameters");
		LOG.info(String.format("Name: %s", name));
		LOG.info(String.format("Surname: %s", surname));
		List<UserEntity> userEntities = userRepository.findUsersByNameOrSurname(name, surname);
		
		if (userEntities != null && !userEntities.isEmpty()) {
			// Trasforma le entity in bean e li raccoglie in una List
			LOG.info(String.format("Retrieved %d Users with filters", userEntities.size()));
			List<User> usersList = userEntities.stream().map(u -> buildBeanFromEntity(u)).collect(Collectors.toList());
			return usersList;
			
		} else {
			// Nessun utente trovato
			LOG.error("No user found");
			throw new NoDataFoundException();
		}
	}
	
	@Override
	public void bulkInsertFromCSVFile(MultipartFile file) {
		LOG.info(String.format("Processing CSV File: %s", file.getOriginalFilename()));
		List<User> users = CSVManager.csvToUsers(file);

		LOG.info(String.format("Looping through User list to produce Entities - %s", file.getOriginalFilename()));
		List<UserEntity> userEntities = users.stream().map(user -> buildEntityFromBean(user)).collect(Collectors.toList());

		LOG.info(String.format("Saving all Entities: %s", file.getOriginalFilename()));
		userRepository.saveAll(userEntities);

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
