package com.typeMe.typerPackage.methods;

import org.springframework.core.io.ClassPathResource;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class GetRandomString {
	public static String randomString(String lang) {
		String randomString="";
		String raw="";
		try {
			if(lang!=null) {
				ClassPathResource resource = new ClassPathResource("text/" + lang + ".txt");
				raw = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
			}
			raw.replaceAll(",","");
			raw.replaceAll(".", "");
			raw.replaceAll("-","");
			raw.replaceAll("'","");
			String[] strSplit = raw.split(" ");
	        ArrayList<String> wordList = new ArrayList<String>(Arrays.asList(strSplit));
	        Collections.shuffle(wordList);
	        randomString= String.join(" ", wordList);
		}catch(Exception e) {
			System.out.println(e);
		}
		return randomString;
    }
}
