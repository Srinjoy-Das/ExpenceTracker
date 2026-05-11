package com.srinjoy.expencetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.srinjoy.expencetracker.adapter.TransactionAdapter;
import com.srinjoy.expencetracker.model.Transaction;
import com.srinjoy.expencetracker.ui.AddTransactionActivity;
import com.srinjoy.expencetracker.viewmodel.TransactionViewModel;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TransactionViewModel viewModel;
    private TransactionAdapter adapter;

    private TextView tvBalance, tvIncome, tvExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBalance = findViewById(R.id.tvBalance);
        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TransactionAdapter();
        recyclerView.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddTransactionActivity.class)));

        viewModel = new ViewModelProvider(this).get(TransactionViewModel.class);

        viewModel.getAllTransactions().observe(this, this::updateUI);
    }

    private void updateUI(List<Transaction> transactions) {
        adapter.setTransactions(transactions);

        double income = 0;
        double expense = 0;

        for (Transaction t : transactions) {
            if ("Income".equals(t.getType())) {
                income += t.getAmount();
            } else {
                expense += t.getAmount();
            }
        }

        double balance = income - expense;

        tvIncome.setText("Income: ₹" + income);
        tvExpense.setText("Expense: ₹" + expense);
        tvBalance.setText("₹" + balance);
    }
}