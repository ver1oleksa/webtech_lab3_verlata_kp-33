package org.example.webtech_lab_verlata_kp33;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import javax.net.ssl.SSLServerSocketFactory;

import java.util.Map;
import java.util.TreeMap;

@SpringBootApplication
public class WebtechLabVerlataKp33Application {

	public static void main(String[] args) {
		SpringApplication.run(WebtechLabVerlataKp33Application.class, args);
		// Source - https://stackoverflow.com/a/48934806
// Posted by Andreas
// Retrieved 2026-06-13, License - CC BY-SA 3.0

//		SSLServerSocketFactory ssf = (SSLServerSocketFactory)SSLServerSocketFactory.getDefault();
//
//		TreeMap<String, Boolean> ciphers = new TreeMap<>();
//		for (String cipher : ssf.getSupportedCipherSuites())
//			ciphers.put(cipher, Boolean.FALSE);
//		for (String cipher : ssf.getDefaultCipherSuites())
//			ciphers.put(cipher, Boolean.TRUE);
//
//		System.out.println("Default Cipher");
//		for (Map.Entry<String, Boolean> cipher : ciphers.entrySet())
//			System.out.printf("   %-5s%s%n", (cipher.getValue() ? '*' : ' '), cipher.getKey());

	}

}
