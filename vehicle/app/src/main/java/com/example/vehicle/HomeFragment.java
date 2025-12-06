package com.example.vehicle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.text.DecimalFormat;

public class HomeFragment extends Fragment {

    private EditText etVehiclePrice, etDownPayment, etLoanPeriod, etInterestRate;
    private TextView tvLoanAmount, tvTotalInterest, tvTotalPayment, tvMonthlyPayment;
    private Button btnCalculate, btnClear;
    private DecimalFormat df = new DecimalFormat("#,##0.00");

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        etVehiclePrice = view.findViewById(R.id.et_vehicle_price);
        etDownPayment = view.findViewById(R.id.et_down_payment);
        etLoanPeriod = view.findViewById(R.id.et_loan_period);
        etInterestRate = view.findViewById(R.id.et_interest_rate);

        tvLoanAmount = view.findViewById(R.id.tv_loan_amount);
        tvTotalInterest = view.findViewById(R.id.tv_total_interest);
        tvTotalPayment = view.findViewById(R.id.tv_total_payment);
        tvMonthlyPayment = view.findViewById(R.id.tv_monthly_payment);

        btnCalculate = view.findViewById(R.id.btn_calculate);
        btnClear = view.findViewById(R.id.btn_clear);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoan();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
            }
        });

        return view;
    }

    private void calculateLoan() {
        if (!validateInputs()) {
            return;
        }

        try {
            double vehiclePrice = Double.parseDouble(etVehiclePrice.getText().toString());
            double downPayment = Double.parseDouble(etDownPayment.getText().toString());
            double loanPeriod = Double.parseDouble(etLoanPeriod.getText().toString());
            double interestRate = Double.parseDouble(etInterestRate.getText().toString());

            if (downPayment >= vehiclePrice) {
                Toast.makeText(getContext(), "Down payment must be less than vehicle price", Toast.LENGTH_SHORT).show();
                return;
            }

            double loanAmount = vehiclePrice - downPayment;
            double totalInterest = loanAmount * (interestRate / 100) * loanPeriod;
            double totalPayment = loanAmount + totalInterest;
            double monthlyPayment = totalPayment / (loanPeriod * 12);

            tvLoanAmount.setText("RM " + df.format(loanAmount));
            tvTotalInterest.setText("RM " + df.format(totalInterest));
            tvTotalPayment.setText("RM " + df.format(totalPayment));
            tvMonthlyPayment.setText("RM " + df.format(monthlyPayment));

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateInputs() {
        if (etVehiclePrice.getText().toString().trim().isEmpty()) {
            etVehiclePrice.setError("Enter vehicle price");
            return false;
        }
        if (etDownPayment.getText().toString().trim().isEmpty()) {
            etDownPayment.setError("Enter down payment");
            return false;
        }
        if (etLoanPeriod.getText().toString().trim().isEmpty()) {
            etLoanPeriod.setError("Enter loan period");
            return false;
        }
        if (etInterestRate.getText().toString().trim().isEmpty()) {
            etInterestRate.setError("Enter interest rate");
            return false;
        }
        return true;
    }

    private void clearFields() {
        etVehiclePrice.setText("");
        etDownPayment.setText("");
        etLoanPeriod.setText("");
        etInterestRate.setText("");
        tvLoanAmount.setText("RM 0.00");
        tvTotalInterest.setText("RM 0.00");
        tvTotalPayment.setText("RM 0.00");
        tvMonthlyPayment.setText("RM 0.00");
    }
}