package com.nt;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import com.nt.controller.CollegeOperationsController;
import com.nt.model.Employee;

@SpringBootApplication
public class BootProj04RealtimeDiRealtimeStrategyDpApplication {

	@Autowired
	private Environment env;
	
	
	/*
	@Bean(name="C3P0ds")
	public DataSource createC3P0DS() throws Exception
	{
		ComboPooledDataSource c3Ds = new ComboPooledDataSource();
		c3Ds.setDriverClass(env.getRequiredProperty("spring.datasource.driver-class-name"));
		c3Ds.setJdbcUrl(env.getRequiredProperty("spring.datasource.url"));
		c3Ds.setUser(env.getRequiredProperty("spring.datasource.username"));
		c3Ds.setPassword(env.getRequiredProperty("spring.datasource.password"));	
		
		c3Ds.setInitialPoolSize(Integer.parseInt(env.getRequiredProperty("c3p0.minSize")));
		c3Ds.setMaxPoolSize(Integer.parseInt(env.getRequiredProperty("c3p0.maxSize")));
		
		return c3Ds;
		
	}
	*/

	public static void main(String[] args) {
		//get  Accecs to IOC Container
		
		
	ApplicationContext ctx = SpringApplication.run(BootProj04RealtimeDiRealtimeStrategyDpApplication.class, args);
	// get controler class 
	CollegeOperationsController controller = ctx.getBean("clgController",CollegeOperationsController.class);
	
	// invoke the b.methode
	
	try
	{
		List<Employee> list =controller.showEmployeesByDesgs("CLERK","MANAGER","SALESMAN");
		list.forEach(emp->{
			System.out.println(emp);
		});
	} 
	catch (Exception e)
	{
		e.printStackTrace();
	}
	
	((ConfigurableApplicationContext) ctx).close();
	
	}

}
