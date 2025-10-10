package com.itccloud.mwccdc.controller;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.csv.*;


public class CsvFilehandling2 {

	public static List<Person> main() throws IOException {
		List<Person> result = readCsv();
		
		return result;
		
		
	}

	private static List<Person> readCsv() throws FileNotFoundException, IOException {
		List<Person> ret = new ArrayList<Person>();
		
		String root = "c:\\Development\\filehandling\\";
		String filePath = root + "persons2.csv";
		
		FileReader reader = new FileReader(filePath);
		CSVParser parser =  CSVParser.parse(reader,CSVFormat.DEFAULT.withIgnoreSurroundingSpaces());
		for(CSVRecord record: parser) {
			Address address = new Address(record.get(3));
			Person person = new Person(record.get(0), record.get(1), record.get(2), address);
			System.out.println(person);
			ret.add(person);
			
		}
		
		return ret;
	}

}
