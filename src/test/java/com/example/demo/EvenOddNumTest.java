package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class EvenOddNumTest {

	@ParameterizedTest
	@CsvFileSource(resources="/test.csv",numLinesToSkip = 1)//path of csv file which is present in src/main/resources folder.
	//numLinesToSkip = 1  mhnje aplya csv file mdhe 2 column ahet ani tyala heading ahet.tr te heading aplyala ithe skip kryche ahet.mhnun line no 1 skip kra.
	public void  evenorOddNumTest(String input,String expected)//input and expected comes from csv file.input and expected are heading of that columns.
	{
		EvenOddNum evenOdd=new EvenOddNum();
		String actualResult=evenOdd.evenOddNum(Integer.parseInt(input));//karan csv file mdhe je input mdhe number astil te as string format astil.tyana apn ithe integer mdhe type caste kel ahe.
		assertEquals(expected,actualResult);//expected cha column asel csv mdhe.
		
		
		
	}
}
