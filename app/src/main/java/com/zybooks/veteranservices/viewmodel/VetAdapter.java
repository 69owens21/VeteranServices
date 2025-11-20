package com.zybooks.veteranservices.viewmodel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.zybooks.veteranservices.R;
import com.zybooks.veteranservices.model.VetInfo;

import java.util.List;

public class VetAdapter extends RecyclerView.Adapter<VetAdapter.VetHolder> {

    private List<VetInfo> mVets;
    private final OnVetClickListener mListener;

    public interface OnVetClickListener {
        void onVetClick(VetInfo vetInfo);
    }

    public VetAdapter(OnVetClickListener listener) {
        mListener = listener;
    }

    class VetHolder extends RecyclerView.ViewHolder {

        private final TextView nameTextView;
        private final CardView cardView;
        private VetInfo mVetInfo;

        public VetHolder(View itemView) {
            super(itemView);

            // Correct IDs from your XML
            nameTextView = itemView.findViewById(R.id.vet_title_text_view);
            cardView = itemView.findViewById(R.id.vet_card_view);

            // Click Listener handles the callback
            cardView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onVetClick(mVetInfo);
                }
            });
        }

        public void bind(VetInfo vetInfo) {
            mVetInfo = vetInfo;
            nameTextView.setText(vetInfo.getText());
        }
    }

    @NonNull
    @Override
    public VetHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.vet_card_item, parent, false);
        return new VetHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VetHolder holder, int position) {
        if (mVets != null) {
            holder.bind(mVets.get(position));
        }
    }

    @Override
    public int getItemCount() {
        return mVets == null ? 0 : mVets.size();
    }

    public void setVets(List<VetInfo> vets) {
        mVets = vets;
        notifyDataSetChanged();
    }
}