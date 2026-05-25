package com.example.bookkeepingdemo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private val bills = mutableListOf<BillItem>()
    private lateinit var billAdapter: BillAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nameEditText: EditText = findViewById(R.id.etBillName)
        val amountEditText: EditText = findViewById(R.id.etBillAmount)
        val addButton: Button = findViewById(R.id.btnAddBill)
        val emptyTextView: TextView = findViewById(R.id.tvEmpty)
        val billsRecyclerView: RecyclerView = findViewById(R.id.rvBills)

        billAdapter = BillAdapter(bills)
        billsRecyclerView.layoutManager = LinearLayoutManager(this)
        billsRecyclerView.adapter = billAdapter

        updateEmptyState(emptyTextView)

        addButton.setOnClickListener {
            val billName = nameEditText.text.toString().trim()
            val billAmount = amountEditText.text.toString().trim()

            if (billName.isEmpty() || billAmount.isEmpty()) {
                Toast.makeText(this, getString(R.string.bill_input_error), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            billAdapter.addBill(BillItem(name = billName, amount = billAmount))
            nameEditText.text.clear()
            amountEditText.text.clear()
            updateEmptyState(emptyTextView)
            billsRecyclerView.scrollToPosition(0)
        }
    }

    private fun updateEmptyState(emptyTextView: TextView) {
        emptyTextView.visibility = if (bills.isEmpty()) TextView.VISIBLE else TextView.GONE
    }
}
