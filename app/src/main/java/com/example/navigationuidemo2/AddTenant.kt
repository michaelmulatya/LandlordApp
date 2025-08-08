package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import com.example.navigationuidemo2.databinding.AddtenantActivityBinding

class AddTenant : AppCompatActivity() {

    private val viewModel: TenantViewModel by viewModels()
    private lateinit var tvTenantDetails: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.addtenant_activity)

        val binding: AddtenantActivityBinding =
            DataBindingUtil.setContentView(this, R.layout.addtenant_activity)
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        Log.d("LIFECYCLE", "AddTenantActivity - onCreate")


//        val btnBack = findViewById<Button>(R.id.btnBack)

        binding.btnBack.setOnClickListener {
            finish()
//            val totalTenants = 1
//            val totalRent = 5000

///            intent.putExtra("TotalTenants",totalTenants)
//            intent.putExtra("TotalRent", totalRent)
//            startActivity(intent)
        }


//        val tvDisplayTenantInfo = findViewById<TextView>(R.id.tvAddTenantInfo)
//        val btnAddTenant = findViewById<Button>(R.id.button)
//        val fullName = findViewById<EditText>(R.id.fullName)
//        val unitNumber = findViewById<EditText>(R.id.unitNumber)
//        val fullRent = findViewById<EditText>(R.id.fullRent)
        tvTenantDetails = findViewById(R.id.tvAddTenantInfo)

        binding.button.setOnClickListener {

            val etFullName = binding.fullName.text.toString()
            val etUnitNumber = binding.unitNumber.text.toString()
            val etFullRent = binding.fullRent.text.toString()


            viewModel.tenantInfo.observe(this, Observer { updatedText ->
                binding.tvAddTenantInfo.text = updatedText })


//            viewModel.addTenant(etFullName, etUnitNumber, etFullRent)
//            binding.tvAddTenantInfo.text = viewModel.tenantDetails

//            val tenantInfo = "Name: $etFullName\nUnit: $etUnitNumber\nRent: $etFullRent\n\n"
//            tvDisplayTenantInfo.append(tenantInfo)
            viewModel.addTenant(etFullName, etUnitNumber, etFullRent)
        }




    }
    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "SecondActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "SecondActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "SecondActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "SecondActivity - onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LIFECYCLE", "SecondActivity - onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "SecondActivity - onDestroy")
    }
}