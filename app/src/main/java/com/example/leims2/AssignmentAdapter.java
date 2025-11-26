package com.example.leims2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.ViewHolder> {

    private List<AssignmentModel> assignmentList;
    private OnReturnClickListener returnClickListener;

    public interface OnReturnClickListener {
        void onReturnClick(AssignmentModel assignment);
    }

    public AssignmentAdapter(List<AssignmentModel> assignmentList, OnReturnClickListener listener) {
        this.assignmentList = assignmentList;
        this.returnClickListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_assignment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AssignmentModel assignment = assignmentList.get(position);

        holder.tvEquipName.setText(assignment.getEquipName());
        holder.tvUser.setText(assignment.getUsername());
        holder.tvUserCode.setText(assignment.getUserCode());
        holder.tvUserContact.setText(assignment.getUserContact());
        holder.tvAssignDate.setText(assignment.getAssignDate());
        holder.tvReturnDate.setText(assignment.getReturnDate());

        holder.tvReturn.setOnClickListener(v -> {
            if (returnClickListener != null) {
                returnClickListener.onReturnClick(assignment);
            }
        });
    }

    @Override
    public int getItemCount() {
        return assignmentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEquipName, tvUser, tvUserCode, tvUserContact, tvAssignDate, tvReturnDate, tvReturn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEquipName = itemView.findViewById(R.id.tvEquipName);
            tvUser = itemView.findViewById(R.id.tvUserName);
            tvUserCode = itemView.findViewById(R.id.tvUserCode);
            tvUserContact = itemView.findViewById(R.id.tvUserContact);
            tvAssignDate = itemView.findViewById(R.id.tvAssignDate);
            tvReturnDate = itemView.findViewById(R.id.tvReturnDate);
            tvReturn = itemView.findViewById(R.id.btnReturn); // Add a TextView or Button in your layout
        }
    }
}
