package com.in28minutes.spring.learn.springframework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

import com.in28minutes.spring.learn.springframework.enterprise.example.MyWebController;
import com.in28minutes.spring.learn.springframework.game.GameRunner;

/***
 * 
 * Adding this comment to  test Git hub Pull request. 
 * 
 ***/
@SpringBootApplication
public class LearnSpringFrameworkApplication {

	public static void main(String[] args) {
		
		
		
		ConfigurableApplicationContext  context =  SpringApplication.run(LearnSpringFrameworkApplication.class, args);
		
		/*
		GamingConsole game = new MarioGame();
		GameRunner runner = new GameRunner(game);
		runner.run();
		
		GamingConsole scGame = new SuperContraGame();
		runner = new GameRunner(scGame);
		runner.run();
		
		
		GamingConsole  pcGame = new PacManGame();
		runner = new GameRunner(pcGame);
		runner.run();
		*/
		
		GameRunner gameRunner = (GameRunner)context.getBean(GameRunner.class);
		//Since MarioGame is marked as "Primary" the bean will get injected. 
		gameRunner.run();
		
		
		//Testing @Component 
		MyWebController  mywebController = context.getBean(MyWebController.class);
		System.out.println(mywebController.returnValueFrombsuinessService());
		
	}

}
