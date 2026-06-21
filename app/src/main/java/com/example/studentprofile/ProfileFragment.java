package com.example.studentprofile;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {
    private EditText edtName, edtEmail, edtRoll;
    private RadioGroup rgGender;
    private CheckBox chkTerms;
    private Button btnSubmit;
    private TextView txtResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        edtName   = view.findViewById(R.id.edtName);
        edtEmail  = view.findViewById(R.id.edtEmail);
        edtRoll   = view.findViewById(R.id.edtRoll);
        rgGender  = view.findViewById(R.id.rgGender);
        chkTerms  = view.findViewById(R.id.chkTerms);
        btnSubmit = view.findViewById(R.id.btnSubmit);
        txtResult = view.findViewById(R.id.txtResult);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndSubmit();
            }
        });
    }

    private void validateAndSubmit() {
        String name  = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String roll  = edtRoll.getText().toString().trim();

        if (name.isEmpty()) {
            edtName.setError("Name is required!");
            edtName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            edtEmail.setError("Email is required!");
            edtEmail.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("Enter a valid email!");
            edtEmail.requestFocus();
            return;
        }

        if (roll.isEmpty()) {
            edtRoll.setError("Roll number is required!");
            edtRoll.requestFocus();
            return;
        }

        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(getActivity(), "Please select gender!",
                    Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedGender = getView().findViewById(selectedGenderId);
        String gender = selectedGender.getText().toString();

        if (!chkTerms.isChecked()) {
            Toast.makeText(getActivity(), "You must agree to the terms!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String result = "Registration Successful!" +
                "\nName: " + name +
                "\nEmail: " + email +
                "\nRoll No: " + roll +
                "\nGender: " + gender;

        txtResult.setText(result);
        txtResult.setVisibility(View.VISIBLE);

        Toast.makeText(getActivity(), "Submitted successfully!",
                Toast.LENGTH_LONG).show();
    }
}
