package com.ajac.utilities;

import com.ajac.utilities.presentation.views.frames.MainFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AjacManApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");
		final ConfigurableApplicationContext context = SpringApplication.run(AjacManApplication.class, args);

		final MainFrame mainFrame = context.getBean(MainFrame.class);
		mainFrame.setExtendedState(MainFrame.MAXIMIZED_BOTH);
		mainFrame.setVisible(true);
	}
}
