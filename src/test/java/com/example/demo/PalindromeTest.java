package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PalindromeTest {

	@Test
	public void isPalindromePositiveTest()
	{
		Palindrome number= new Palindrome();
		boolean actualResult=number.isPalindrome("madam");//aplyala pratek palindrome string sathi he method repeat karavi lagl.
		//te talnyasathi apn sagle palandrome word eka method mdhe pass krnar,
		assertTrue(actualResult);
	}
	
	//this method check all words in one go.but we cannot add thousands of scenario in value source.then we add csv file into resource with data.
	@ParameterizedTest
	@ValueSource(strings= {"level","radar","madam","nayan" ,"mom"})
	public void isPalindromeParameterizedTest(String str)
	{
		Palindrome number= new Palindrome();
		boolean palindrome=number.isPalindrome(str);
		assertTrue(palindrome);
	}
	

}
