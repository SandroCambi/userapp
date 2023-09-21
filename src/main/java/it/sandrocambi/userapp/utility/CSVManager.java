package it.sandrocambi.userapp.utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import it.sandrocambi.userapp.domain.User;

public class CSVManager {
	
	private static final Logger LOG = LoggerFactory.getLogger(CSVManager.class);

	public static final String CSV_MIME_TYPE = "text/csv";
	
	private static final String[] CSV_HEADERS = { "ID", "Nome", "Cognome", "Email", "Indirizzo" };
	
	private static final String DELIMITER = ";";
	
	private static User csvLineToBean(CSVRecord csvRecord) {
		LOG.info("Start Conversion CSV-to-Bean");
		User user = new User();
		
		user.setUserId(Long.parseLong(csvRecord.get("ID")));
		user.setNome(csvRecord.get("Nome"));
		user.setCognome(csvRecord.get("Cognome"));
		user.setEmail(csvRecord.get("Email"));
		user.setIndirizzo(csvRecord.get("Indirizzo"));
		LOG.info(String.format("User: %s", user));
		
		return user;
	}

	public static boolean hasCSVFormat(MultipartFile file) {
		return CSV_MIME_TYPE.equals(file.getContentType());
	}
	
	public static List<User> csvToUsers(MultipartFile csvFile) {
		LOG.info(String.format("Parsing CSV file - %s", csvFile.getOriginalFilename()));
		
		List<User> users = null;
		
		try (BufferedReader fileReader = new BufferedReader(new InputStreamReader(csvFile.getInputStream(), "UTF-8"));
		        CSVParser csvParser = new CSVParser(fileReader, buildCSVFormat());) {
			
			LOG.info(String.format("Get CSV records - %s", csvFile.getOriginalFilename()));
			List<CSVRecord> csvRecords = csvParser.getRecords();
			
			LOG.info(String.format("Transform CSV records into Beans - %s", csvFile.getOriginalFilename()));
			users = csvRecords.stream().map(csvRecord -> csvLineToBean(csvRecord)).collect(Collectors.toList());
			
			LOG.info(String.format("Read %d lines from CSV file - %s", users.size(), csvFile.getOriginalFilename()));
			
			return users;
			
		} catch (IOException ex) {
			LOG.error(String.format("Cannot parse CSV file - %s", csvFile.getOriginalFilename()));
			throw new RuntimeException(String.format("Cannot parse CSV file - %s", ex.getMessage()));
		}
		
	}
	
	// Utility
	private static CSVFormat buildCSVFormat() {
		CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
				.setHeader(CSV_HEADERS)
				.setDelimiter(DELIMITER)
				.setIgnoreEmptyLines(true)
				.setSkipHeaderRecord(true)
				.build();
		return csvFormat;
	}
	

}
