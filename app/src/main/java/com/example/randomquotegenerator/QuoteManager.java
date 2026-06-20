package com.example.randomquotegenerator;

import java.util.ArrayList;
import java.util.Random;

public class QuoteManager {

    private ArrayList<Quote> quotes;
    private Random random;

    public QuoteManager() {

        quotes = new ArrayList<>();
        random = new Random();

        quotes.add(new Quote("The future depends on what you do today.", "Mahatma Gandhi"));
        quotes.add(new Quote("Success is not final, failure is not fatal.", "Winston Churchill"));
        quotes.add(new Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"));
        quotes.add(new Quote("Dream big and dare to fail.", "Norman Vaughan"));
        quotes.add(new Quote("The best way to predict the future is to create it.", "Peter Drucker"));
        quotes.add(new Quote("Don't watch the clock. Do what it does. Keep going.", "Sam Levenson"));
        quotes.add(new Quote("Everything you can imagine is real.", "Pablo Picasso"));
        quotes.add(new Quote("If opportunity doesn't knock, build a door.", "Milton Berle"));
        quotes.add(new Quote("Start where you are. Use what you have. Do what you can.", "Arthur Ashe"));
        quotes.add(new Quote("Be yourself; everyone else is already taken.", "Oscar Wilde"));
        quotes.add(new Quote("Do one thing every day that scares you.", "Eleanor Roosevelt"));
        quotes.add(new Quote("Life is what happens when you're busy making other plans.", "John Lennon"));
        quotes.add(new Quote("In the middle of difficulty lies opportunity.", "Albert Einstein"));
        quotes.add(new Quote("The only way to do great work is to love what you do.", "Steve Jobs"));
        quotes.add(new Quote("Stay hungry, stay foolish.", "Steve Jobs"));
        quotes.add(new Quote("It always seems impossible until it's done.", "Nelson Mandela"));
        quotes.add(new Quote("Turn your wounds into wisdom.", "Oprah Winfrey"));
        quotes.add(new Quote("Do what you can, with what you have, where you are.", "Theodore Roosevelt"));
        quotes.add(new Quote("The journey of a thousand miles begins with one step.", "Lao Tzu"));
        quotes.add(new Quote("Happiness depends upon ourselves.", "Aristotle"));
    }

    public Quote getRandomQuote() {
        int index = random.nextInt(quotes.size());
        return quotes.get(index);
    }
}