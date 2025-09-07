package com.silvacorporation_apps.contactosapp.data.repository;

import android.content.Context;
import androidx.room.Room;
import com.silvacorporation_apps.contactosapp.data.local.AppDatabase;
import com.silvacorporation_apps.contactosapp.data.local.ContactDao;
import com.silvacorporation_apps.contactosapp.data.local.ContactEntity;
import com.silvacorporation_apps.contactosapp.domain.model.Contact;
import com.silvacorporation_apps.contactosapp.domain.repository.ContactRepository;

import java.util.ArrayList;
import java.util.List;

public class ContactRepositoryImpl implements ContactRepository {
    private ContactDao contactDao;

    public ContactRepositoryImpl(Context context) {
        AppDatabase db = Room.databaseBuilder(
                context,
                AppDatabase.class,
                "contact_db"
        ).allowMainThreadQueries().build();

        contactDao = db.contactDao();
    }

    @Override
    public void insert(Contact contact) {
        ContactEntity entity = new ContactEntity();
        entity.name = contact.getName();
        entity.phone = contact.getPhone();
        entity.email = contact.getEmail();
        contactDao.insert(entity);
    }

    @Override
    public void update(Contact contact) {
        ContactEntity entity = new ContactEntity();
        entity.id = contact.getId();
        entity.name = contact.getName();
        entity.phone = contact.getPhone();
        entity.email = contact.getEmail();
        contactDao.update(entity);
    }

    @Override
    public void delete(Contact contact) {
        ContactEntity entity = new ContactEntity();
        entity.id = contact.getId();
        entity.name = contact.getName();
        entity.phone = contact.getPhone();
        entity.email = contact.getEmail();
        contactDao.delete(entity);
    }

    @Override
    public List<Contact> getAllContacts() {
        List<ContactEntity> entities = contactDao.getAllContacts();
        List<Contact> contacts = new ArrayList<>();
        for (ContactEntity e : entities) {
            contacts.add(new Contact(e.id, e.name, e.phone, e.email));
        }
        return contacts;
    }
}
