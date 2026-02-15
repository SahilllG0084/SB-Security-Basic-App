package com.cjc.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {
   
	@Bean
	public InMemoryUserDetailsManager userDetailsManager()
	{
		UserDetails user1 = User.withUsername("SAM").password(encoder().encode("SAM@123")).authorities("ADMIN").build();
		
		UserDetails user2 = User.withUsername("JOHN").password(encoder().encode("JOHN@123")).authorities("EMPLOYEE").build();
		
		UserDetails user3 = User.withUsername("ALICE").password(encoder().encode("ALICE@123")).authorities("STUDENT").build();
		
		return new InMemoryUserDetailsManager(user1,user2,user3);
	}
	
	@Bean
	public PasswordEncoder encoder()
	{
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception
	{
		httpSecurity.authorizeHttpRequests()
		            .antMatchers("/student").hasAnyAuthority("STUDENT", "ADMIN")
		            .antMatchers("/employee").hasAnyAuthority("EMPLOYEE", "ADMIN")
		            .antMatchers("/admin").hasAuthority("ADMIN")
		            .anyRequest().permitAll()
		            .and()
		            .formLogin() //From Browser
		            .and()
		            .httpBasic(); //From API Testing Tool
		            
		             return  httpSecurity.build();	            
	}
}
