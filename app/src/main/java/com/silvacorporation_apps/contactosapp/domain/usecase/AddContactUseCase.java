package com.silvacorporation_apps.contactosapp.domain.usecase;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.repository.ContactRepository;

public class AddContactUseCase {
    private ContactRepository repository;

    public AddContactUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public void execute(Contact contact) {
        repository.insert(contact);
    }
}
