package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	private static Properties property;
	private static void setupProperty() {
		//File path location to access file
		File file = new File("E:\\Users\\selva\\eclipse-workspace\\DemoBlaze_MavenProject\\src\\main\\resource\\TestData.properties");
		try {
			//Read the file
			FileInputStream fis = new FileInputStream(file);
			property = new Properties(); //It will store the file
			property.load(fis);//It will separed file data with key and values
		} catch (FileNotFoundException e) {
			Assert.fail("Error: Occur during the FileNotFound, Check location of file");
		} catch (IOException e) {
			Assert.fail("Error: Occur during the File reading");
		}
	}
	public static String getDataproperty(String key) {
		setupProperty();
		String value = property.getProperty(key);
		return value;
	}
	public static void main(String[] args) {
		System.out.println(getDataproperty("demoUser"));
		System.out.println(getDataproperty("demoPassword"));
	}
}
