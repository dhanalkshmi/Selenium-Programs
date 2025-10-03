package com.automation;

import java.awt.MouseInfo;
import java.awt.Point;

public class XyPosititon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		while (true) {
            Point p = MouseInfo.getPointerInfo().getLocation();
            System.out.println("X: " + p.x + ", Y: " + p.y);
            Thread.sleep(5000);
        }
	}

}
