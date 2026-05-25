package com.example.bookkeepingdemo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * @author : yevachenchen
 * @version : 0.0.1
 * @Date : 2026/5/22 16:09
 * @E-Mail : afinalstone@foxmail.com
 */

class BillAdapter (
    private val bills: MutableList<BillItem>,
): RecyclerView.Adapter<BillAdapter.BillViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BillViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_bill, parent, false)
        return  BillViewHolder(view)
    }

    override fun onBindViewHolder(holder: BillViewHolder, position: Int) {
        holder.bind(bills[position])
    }

    override fun getItemCount(): Int = bills.size

    fun addBill(bill: BillItem) {
        bills.add(0, bill)
        notifyItemInserted(0)
    }

    class BillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val billNameTextView: TextView = itemView.findViewById(R.id.tvBillName)
        private val billAmountTextView: TextView = itemView.findViewById(R.id.tvBillAmount)

        fun bind(bill: BillItem) {
            billNameTextView.text = bill.name
            billAmountTextView.text = itemView.context.getString(R.string.bill_amount_prefix, bill.amount)
        }
    }
}
