package com.zybooks.veteranservices.viewmodel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.zybooks.veteranservices.R;
import com.zybooks.veteranservices.model.InfoDesc;

import java.util.List;

public class InfoAdapter extends RecyclerView.Adapter<InfoAdapter.InfoHolder> {

    private List<InfoDesc> mInfoDescs;
    private final OnInfoClickListener mListener;

    public interface OnInfoClickListener {
        void onInfoClick(InfoDesc infoDesc);
    }

    public InfoAdapter(OnInfoClickListener listener) {
        mListener = listener;
    }

    class InfoHolder extends RecyclerView.ViewHolder {

        private final TextView nameTextView;
        private final CardView cardView;
        private InfoDesc mInfoDesc;

        public InfoHolder(View itemView) {
            super(itemView);

            nameTextView = itemView.findViewById(R.id.vet_title_text_view);
            cardView = itemView.findViewById(R.id.vet_card_view);

            cardView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onInfoClick(mInfoDesc);
                }
            });
        }

        public void bind(InfoDesc infoDesc) {
            mInfoDesc = infoDesc;
            nameTextView.setText(infoDesc.getText());
        }
    }

    @NonNull
    @Override
    public InfoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.vet_card_item, parent, false);
        return new InfoHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InfoHolder holder, int position) {
        if (mInfoDescs != null) {
            holder.bind(mInfoDescs.get(position));
        }
    }

    @Override
    public int getItemCount() {
        return mInfoDescs == null ? 0 : mInfoDescs.size();
    }

    public void setInfoDescs(List<InfoDesc> infoDescs) {
        mInfoDescs = infoDescs;
        notifyDataSetChanged();
    }
}