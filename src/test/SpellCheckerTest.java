package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	// Tests if the numWords method returns the number of words in the SpellChecker.
	@Test
	void numWordsTest() {

		SpellChecker checker = new SpellChecker();

		assertEquals(0, checker.getNumberOfWords());

		checker.addWord("hello");

		assertEquals(1, checker.getNumberOfWords());

	}

	// Checks that the number of words in the SpellChecker
	// does not change when the same word is added twice.
	@Test
	void alreadyContainedTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");

		assertEquals(1, checker.getNumberOfWords());

		checker.addWord("hello");

		assertEquals(1, checker.getNumberOfWords());

	}

	// Checks that isSpeltCorrectly returns true if and only if
	// a correctly spelt word is passed.
	@Test
	void isSpeltCorrectlyTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");

		assertTrue(checker.isSpeltCorrectly("hello"));
		assertFalse(checker.isSpeltCorrectly("hlloe"));

	}

	// Checks that the spell checker is case-insensitive.
	@Test
	void isCaseInsensitiveTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWord("heLLo");

		assertTrue(checker.isSpeltCorrectly("hello"));
		assertTrue(checker.isSpeltCorrectly("HELLO"));
		assertTrue(checker.isSpeltCorrectly("HEllO"));

	}

	// Checks that the suggest method properly returns the closest word
	// to the word passed to it.
	@Test
	void wordSuggestTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("world");


		assertEquals(checker.suggest("hlloe"), "hello");
		assertEquals(checker.suggest("wrlod"), "world");
		assertEquals(checker.suggest("hello"), "hello");
		assertEquals(checker.suggest("world"), "world");
		
	}

	// Tests getWordList, which returns an array of all words
	// in the SpellChecker in alphabetical order.
	@Test
	void getWordListTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWord("hello");
		checker.addWord("can");
		checker.addWord("you");
		checker.addWord("hear");
		checker.addWord("me");

		String[] wordList = {"can", "hear", "hello", "me", "you"};

		assertArrayEquals(checker.getWordList(), wordList);
		
	}

	// Tests addWords, which lets you add multiple words to the
	// SpellChecker by passing a String array.
	@Test
	void addWordsTest() {

		SpellChecker checker = new SpellChecker();

		checker.addWords(new String[]{"hello", "world"});
		
		assertTrue(checker.isSpeltCorrectly("hello"));
		assertTrue(checker.isSpeltCorrectly("world"));
		
	}



}
