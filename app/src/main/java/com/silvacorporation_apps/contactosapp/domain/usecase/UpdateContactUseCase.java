package com.silvacorporation_apps.contactosapp.domain.usecase;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.repository.ContactRepository;

public class UpdateContactUseCase {
    private ContactRepository repository;

    public UpdateContactUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public void execute(Contact contact) {
        repository.update(contact);
    }
}
