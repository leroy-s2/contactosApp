package com.silvacorporation_apps.contactosapp.domain.repository;

import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import java.util.List;

public interface ContactRepository {
    void insert(Contact contact);
    void update(Contact contact);
    void delete(Contact contact);
    List<Contact> getAllContacts();
}
