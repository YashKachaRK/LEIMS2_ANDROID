package com.example.leims2;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EquipmentAdapter extends RecyclerView.Adapter<EquipmentAdapter.ViewHolder> {

    private ArrayList<Equipment> equipmentList;

    public EquipmentAdapter(ArrayList<Equipment> equipmentList) {
        this.equipmentList = equipmentList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_equipment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Equipment eq = equipmentList.get(position);

        if (holder.eqName != null) holder.eqName.setText(eq.getName());
        if (holder.eqType != null) holder.eqType.setText(eq.getType());
        if (holder.eqQty != null) holder.eqQty.setText("Qty: " + eq.getQuantity());
        if (holder.eqStatus != null) holder.eqStatus.setText(eq.getStatus());
    }

    @Override
    public int getItemCount() {
        return equipmentList != null ? equipmentList.size() : 0;
    }

    public void filterList(ArrayList<Equipment> filteredList) {
        this.equipmentList = filteredList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView eqName, eqType, eqQty, eqStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            eqName = itemView.findViewById(R.id.eqName);
            eqType = itemView.findViewById(R.id.eqType);
            eqQty = itemView.findViewById(R.id.eqQty);
            eqStatus = itemView.findViewById(R.id.eqStatus);

            // Debug to check if any view is null
            Log.d("ViewHolderCheck", "eqName=" + eqName + ", eqType=" + eqType + ", eqQty=" + eqQty + ", eqStatus=" + eqStatus);
        }
    }
}
