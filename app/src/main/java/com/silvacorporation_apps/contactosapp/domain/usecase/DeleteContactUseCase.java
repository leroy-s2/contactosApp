package com.silvacorporation_apps.contactosapp.domain.usecase;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.repository.ContactRepository;

public class DeleteContactUseCase {
    private ContactRepository repository;

    public DeleteContactUseCase(ContactRepository repository) {
        this.repository = repository;
    }

    public void execute(Contact contact) {
        repository.delete(contact);
    }
}
