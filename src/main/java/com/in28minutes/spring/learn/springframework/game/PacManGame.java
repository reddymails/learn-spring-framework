package com.in28minutes.spring.learn.springframework.game;

import org.springframework.stereotype.Component;

@Component
public class PacManGame implements GamingConsole {

	public void up() {
		System.out.println("Pac-man jump");
	}
	public void down() {
		System.out.println("Pac-man down into a hole");
	}
	public void left() {
		System.out.println("Pac-man stop");
	}
	public void right() {
		System.out.println("Pac-man accelerate");
	}
}
