package com.example.mynotes.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.mynotes.R;
import com.example.mynotes.model.Note;
import java.util.List;

public class NoteAdapter extends ArrayAdapter<Note> {
    public NoteAdapter(Context context, List<Note> notes) {
        super(context, 0, notes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Note note = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_note, parent, false);
        }

        TextView tvTitle = convertView.findViewById(R.id.note_title);
        TextView tvDate = convertView.findViewById(R.id.note_date);
        View priorityView = convertView.findViewById(R.id.priority_color);

        tvTitle.setText(note.getNom());
        tvDate.setText(note.getDate());

        int color = Color.GRAY;
        if (note.getPriorite() != null) {
            switch (note.getPriorite()) {
                case "Haute": color = Color.RED; break;
                case "Moyenne": color = Color.YELLOW; break;
                case "Basse": color = Color.GREEN; break;
            }
        }
        priorityView.setBackgroundColor(color);

        return convertView;
    }
}
