package com.silvacorporation_apps.contactosapp.presentation.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.silvacorporation_apps.contactosapp.data.repository.ContactRepositoryImpl;
import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.usecase.AddContactUseCase;
import com.silvacorporation_apps.contactosapp.domain.usecase.DeleteContactUseCase;
import com.silvacorporation_apps.contactosapp.domain.usecase.GetContactsUseCase;
import com.silvacorporation_apps.contactosapp.domain.usecase.UpdateContactUseCase;

import java.util.List;

public class ContactViewModel extends AndroidViewModel {
    private AddContactUseCase addContactUseCase;
    private GetContactsUseCase getContactsUseCase;
    private UpdateContactUseCase updateContactUseCase;
    private DeleteContactUseCase deleteContactUseCase;

    public MutableLiveData<List<Contact>> contacts = new MutableLiveData<>();

    public ContactViewModel(@NonNull Application application) {
        super(application);

        ContactRepositoryImpl repository = new ContactRepositoryImpl(application);

        addContactUseCase = new AddContactUseCase(repository);
        getContactsUseCase = new GetContactsUseCase(repository);
        updateContactUseCase = new UpdateContactUseCase(repository);
        deleteContactUseCase = new DeleteContactUseCase(repository);

        loadContacts();
    }

    public void addContact(Contact contact) {
        addContactUseCase.execute(contact);
        loadContacts();
    }

    public void loadContacts() {
        contacts.setValue(getContactsUseCase.execute());
    }

    public void updateContact(Contact contact) {
        updateContactUseCase.execute(contact);
        loadContacts();
    }

    public void deleteContact(Contact contact) {
        deleteContactUseCase.execute(contact);
        loadContacts();
    }
}
