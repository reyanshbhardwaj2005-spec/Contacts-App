package com.example.contacts;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {
    ArrayList<ContactModel> arrContact;
    Context context;
    MyDBHelper dbHelper;
    public RecyclerAdapter(ArrayList<ContactModel> arrContact, Context context) {
        this.arrContact = arrContact;
        this.context = context;
        dbHelper = new MyDBHelper(context);
    }

    @NonNull
    @Override
    public RecyclerAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.contact_item,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerAdapter.ViewHolder holder, int position) {

        ContactModel contact = arrContact.get(position);
        holder.image.setImageResource(contact.getImage());
        holder.number.setText(contact.getNumber());
        holder.contact.setText(contact.getName());

       holder.ll1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Dialog dialog = new Dialog(context);
               dialog.setContentView(R.layout.update_layout);
               EditText edtName = dialog.findViewById(R.id.edtContact);
               EditText edtNumber = dialog.findViewById(R.id.edtNumber);
               Button btnUpdate = dialog.findViewById(R.id.btnUpdate);

               edtName.setText(contact.getName());
               edtNumber.setText(contact.getNumber());

               btnUpdate.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View v) {

                       String name = edtName.getText().toString();
                       String number = edtNumber.getText().toString();

                       dbHelper.updateUser(contact.getId(),name,number,contact.getImage());
                       arrContact.set(position, new ContactModel(contact.getId(), name, number, contact.getImage()));
                       notifyItemChanged(position);
                       dialog.dismiss();
                   }
               });
               dialog.show();
           }
       });

       holder.ll1.setOnLongClickListener(new View.OnLongClickListener() {
           @Override
           public boolean onLongClick(View v) {
               AlertDialog.Builder builder = new AlertDialog.Builder(context);
               builder.setMessage("Are you sure that you want to delete this contact ?");
               builder.setPositiveButton("yes", new DialogInterface.OnClickListener() {
                   @Override
                   public void onClick(DialogInterface dialog, int which) {
                       dbHelper.deleteUser(contact.getId());
                       arrContact.remove(position);
                       notifyItemRemoved(position);
                   }
               });
               builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                   @Override
                   public void onClick(DialogInterface dialog, int which) {
                       dialog.dismiss();
                   }
               });
               builder.show();
               return true;
           }
       });
    }

    @Override
    public int getItemCount() {
        return arrContact.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView number,contact;
        LinearLayout ll1;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            number = itemView.findViewById(R.id.number);
            contact = itemView.findViewById(R.id.contact);
            ll1 = itemView.findViewById(R.id.ll1);
        }
    }
}