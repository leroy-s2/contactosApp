package com.silvacorporation_apps.contactosapp.domain.usecase;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.repository.ContactRepository;

import java.util.List;

public class GetContactsUseCase {
    private ContactRepository repository;

    public GetContactsUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public List<Contact> execute() {
        return repository.getAllContacts();
    }
}
