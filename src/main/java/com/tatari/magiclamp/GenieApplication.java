package com.tatari.magiclamp;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.builder.SpringApplicationBuilder;


@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class GenieApplication {

	public static void main(String[] args) {

		new SpringApplicationBuilder(GenieApplication.class).web(WebApplicationType.SERVLET).run(args);
	}

}
