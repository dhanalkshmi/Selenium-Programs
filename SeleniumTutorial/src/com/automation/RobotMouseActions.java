package com.automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

public class RobotMouseActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		 Robot robot = new Robot();

         // Wait 3 seconds to give you time to manually open Notepad and move it to the top-left corner
         System.out.println("Switch to Notepad... You have 3 seconds.");
         Thread.sleep(5000);

         // Move the mouse to the "File" menu in Notepad (approximate location on 1080p screen)
         int x = 20;  // X-coordinate of "File" menu
         int y = 58;  // Y-coordinate of "File" menu

         robot.mouseMove(x, y);  // Move mouse to the location
         Thread.sleep(500);      // Small delay

         // Simulate left mouse button click
         robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
         robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

         System.out.println("Mouse click on File menu performed.");

     } catch (AWTException | InterruptedException e) {
         e.printStackTrace();
     }
	}

}
