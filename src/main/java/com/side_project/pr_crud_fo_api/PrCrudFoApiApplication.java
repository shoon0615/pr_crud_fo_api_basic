package com.side_project.pr_crud_fo_api;

import com.side_project.pr_crud_fo_api.config.apiConfig.httpInterface.autoProxy.HttpInterfaceAutoProxyAutoConfigure;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.web.filter.HiddenHttpMethodFilter;

@Import(HttpInterfaceAutoProxyAutoConfigure.class)
@ConfigurationPropertiesScan
@SpringBootApplication
public class PrCrudFoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrCrudFoApiApplication.class, args);
	}

	@Bean
	public HiddenHttpMethodFilter hiddenHttpMethodFilter() {
		return new HiddenHttpMethodFilter();
	}

}
