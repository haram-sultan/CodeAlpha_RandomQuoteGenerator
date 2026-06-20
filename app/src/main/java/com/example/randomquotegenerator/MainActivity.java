package com.example.randomquotegenerator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvQuote, tvAuthor;
    private Button btnNewQuote;
    private QuoteManager quoteManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuote = findViewById(R.id.tvQuote);
        tvAuthor = findViewById(R.id.tvAuthor);
        btnNewQuote = findViewById(R.id.btnNewQuote);

        quoteManager = new QuoteManager();

        displayRandomQuote();

        btnNewQuote.setOnClickListener(view -> displayRandomQuote());
    }

    private void displayRandomQuote() {
        Quote quote = quoteManager.getRandomQuote();

        tvQuote.setText("\"" + quote.getQuoteText() + "\"");
        tvAuthor.setText("- " + quote.getAuthor());
    }
}