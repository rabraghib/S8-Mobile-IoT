package com.rabraghib.dev_mobile_labs.activity_05;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rabraghib.dev_mobile_labs.R;

import java.util.List;

public class CityAdapter extends RecyclerView.Adapter<CityAdapter.CityViewHolder> {

  private List<City> cityList;
  private OnItemClickListener listener;

  public interface OnItemClickListener {
    void onEditClick(int position);

    void onDeleteClick(int position);

    void onItemClick(int position);
  }

  public CityAdapter(List<City> cityList, OnItemClickListener listener) {
    this.cityList = cityList;
    this.listener = listener;
  }

  @NonNull
  @Override
  public CityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_05_list_item, parent, false);
    return new CityViewHolder(view, listener);
  }

  @Override
  public void onBindViewHolder(@NonNull CityViewHolder holder, int position) {
    City city = cityList.get(position);
    holder.tvCity.setText(city.getName());
    holder.ivCity.setImageResource(city.getImageResId());
  }

  @Override
  public int getItemCount() {
    return cityList.size();
  }

  public static class CityViewHolder extends RecyclerView.ViewHolder {
    ImageView ivCity;
    TextView tvCity;
    ImageButton btnEdit;
    ImageButton btnDelete;

    public CityViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
      super(itemView);
      ivCity = itemView.findViewById(R.id.iv_city);
      tvCity = itemView.findViewById(R.id.tv_city);
      btnEdit = itemView.findViewById(R.id.btn_edit);
      btnDelete = itemView.findViewById(R.id.btn_delete);

      itemView.setOnClickListener(v -> {
        if (listener != null) {
          int position = getAdapterPosition();
          if (position != RecyclerView.NO_POSITION) {
            listener.onItemClick(position);
          }
        }
      });

      btnEdit.setOnClickListener(v -> {
        if (listener != null) {
          int position = getAdapterPosition();
          if (position != RecyclerView.NO_POSITION) {
            listener.onEditClick(position);
          }
        }
      });

      btnDelete.setOnClickListener(v -> {
        if (listener != null) {
          int position = getAdapterPosition();
          if (position != RecyclerView.NO_POSITION) {
            listener.onDeleteClick(position);
          }
        }
      });
    }
  }
}
