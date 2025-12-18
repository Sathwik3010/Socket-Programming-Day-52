package com.codegnan.socketProgramming;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPFinder {

	public static void main(String[] args) {
//		try {
//			InetAddress address = InetAddress.getLocalHost();
//			System.out.println("Ip Address: "+address.getHostAddress());
//		} catch (UnknownHostException e) {
//			e.printStackTrace();
//		}
		
		String name = null;
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Host name");
		try {
			name=br.readLine();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		InetAddress addr;
		try {
			addr = InetAddress.getByName(name);
			System.out.println("Ip of the host: "+addr);
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
