package com.in28minutes.spring.learn.springframework.game;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//By default we will us
@Primary
@Qualifier("MarioGame")
public class MarioGame implements GamingConsole {

	public void up() {
		System.out.println("MarioGame - Jump");
	}
	public void down() {
		System.out.println("MarioGame - Down into a hole");
	}
	public void left() {
		System.out.println("MarioGame - stop");
	}
	public void right() {
		System.out.println("MarioGame - accelerate");
	}
}
