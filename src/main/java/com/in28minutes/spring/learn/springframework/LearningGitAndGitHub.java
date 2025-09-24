package com.in28minutes.spring.learn.springframework;

/**
 * @author RReddy
 *
 * Created  new branch learning-spring-framework-branch2
 * 
 * Git hub: https://github.com/reddymails/learn-spring-framework/branches
 *
 */
public class LearningGitAndGitHub {
	
	 private static String gitCommandsForNewbranch =""" 
			
			Create and Switch to the New Branch 🌿
			Here are the steps to create your new, correctly-spelled branch and switch to it.
			
			Create the new branch with the correct spelling:
			
			Bash
			
			git branch learning-spring-framework-branch1
			Switch to your new branch to start working on it. The git switch command is the modern way to do this.
			
			Bash
			
			git switch learning-spring-framework-branch1
			Verify that you are on the new branch. The asterisk * will be next to its name.
			
			Bash
			
			git branch
			Your output should now look like this:
			
			* learning-spring-framework-branch1
			  learning-spring-frmework-branch1
			  master
			
			""";
	
		
	 	public static void main(String[] args) {
			System.out.println("Print the commands: " + gitCommandsForNewbranch);
		}
	
}
