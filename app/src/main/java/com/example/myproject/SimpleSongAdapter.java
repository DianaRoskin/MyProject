package com.example.myproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SimpleSongAdapter extends RecyclerView.Adapter<SimpleSongAdapter.SongViewHolder> {

    private List<String> songList;

    public SimpleSongAdapter(List<String> songList) {
        this.songList = songList;
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // שימי לב שהוא טוען את קובץ העיצוב של פריט בודד שיצרנו קודם (item_song)
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_song, parent, false);
        return new SongViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        String song = songList.get(position);
        holder.tvSongTitle.setText(song);
    }

    @Override
    public int getItemCount() {
        return songList.size();
    }

    public static class SongViewHolder extends RecyclerView.ViewHolder {
        TextView tvSongTitle;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            // מוודא שזה מתאים ל-ID של הטקסט בתוך item_song.xml
            tvSongTitle = itemView.findViewById(R.id.tvSongTitle);
        }
    }
}