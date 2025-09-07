package com.silvacorporation_apps.contactosapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.presentation.view.ContactAdapter;
import com.silvacorporation_apps.contactosapp.presentation.view.DetailActivity;
import com.silvacorporation_apps.contactosapp.presentation.viewmodel.ContactViewModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EditText etName, etPhone, etEmail;
    private Button btnAdd;
    private RecyclerView recyclerView;
    private ContactAdapter adapter;
    private ContactViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerContacts);

        viewModel = new ViewModelProvider(this).get(ContactViewModel.class);

        adapter = new ContactAdapter(
                new ArrayList<>(),
                contact -> viewModel.deleteContact(contact),   // eliminar
                contact -> showEditDialog(contact),            // editar
                contact -> {                                   // abrir detalle
                    Intent intent = new Intent(this, DetailActivity.class);
                    intent.putExtra("name", contact.getName());
                    intent.putExtra("phone", contact.getPhone());
                    intent.putExtra("email", contact.getEmail());
                    startActivity(intent);
                }
        );


        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String email = etEmail.getText().toString();

            if (!name.isEmpty() && !phone.isEmpty()) {
                Contact contact = new Contact(0, name, phone, email);
                viewModel.addContact(contact);

                etName.setText("");
                etPhone.setText("");
                etEmail.setText("");
            }
        });

        // Observa cambios en la lista de contactos
        viewModel.contacts.observe(this, contacts -> adapter.updateData(contacts));
    }

    private void showEditDialog(Contact contact) {
        // aquí puedes implementar el AlertDialog de edición
    }
}
