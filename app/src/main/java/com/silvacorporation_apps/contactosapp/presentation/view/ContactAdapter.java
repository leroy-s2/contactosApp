package com.silvacorporation_apps.contactosapp.presentation.view;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.silvacorporation_apps.contactosapp.R;
import com.silvacorporation_apps.contactosapp.domain.model.Contact;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private List<Contact> contactList;
    private OnContactDeleteListener deleteListener;
    private OnContactEditListener editListener;
    private OnContactClickListener clickListener;

    public interface OnContactDeleteListener {
        void onDelete(Contact contact);
    }

    public interface OnContactEditListener {
        void onEdit(Contact contact);
    }

    public interface OnContactClickListener {
        void onClick(Contact contact);
    }

    public ContactAdapter(List<Contact> contactList,
                          OnContactDeleteListener deleteListener,
                          OnContactEditListener editListener,
                          OnContactClickListener clickListener) {
        this.contactList = contactList;
        this.deleteListener = deleteListener;
        this.editListener = editListener;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        holder.tvName.setText(contact.getName());
        holder.tvPhone.setText(contact.getPhone());
        holder.tvEmail.setText(contact.getEmail());

        // botón eliminar
        holder.btnDelete.setOnClickListener(v -> deleteListener.onDelete(contact));

        // clic en item → detalle
        holder.itemView.setOnClickListener(v -> clickListener.onClick(contact));

        // clic largo → editar
        holder.itemView.setOnLongClickListener(v -> {
            editListener.onEdit(contact);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public void updateData(List<Contact> newList) {
        contactList = newList;
        notifyDataSetChanged();
    }

    static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone, tvEmail;
        Button btnDelete;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
