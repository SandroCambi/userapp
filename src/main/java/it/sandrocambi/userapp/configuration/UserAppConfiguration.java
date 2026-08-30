package it.sandrocambi.userapp.configuration;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class UserAppConfiguration {
	@Bean
	public DataSource dataSource() {
		
	    DriverManagerDataSource dataSource = new DriverManagerDataSource();

	    dataSource.setDriverClassName("oracle.jdbc.OracleDriver");
	    dataSource.setUsername("demo");
	    dataSource.setPassword("dem0S3cret");
	    dataSource.setUrl("jdbc:oracle:thin:@192.168.2.6:1521/XEPDB1"); 
	    
	    return dataSource;
	}

}
