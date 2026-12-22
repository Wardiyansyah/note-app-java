package com.unipi.noteapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class Adapter extends ArrayAdapter<String> {
    private final Context context;
    private final List<String> values;

    public Adapter(Context context, List<String> values) {
        super(context, R.layout.list_item, values);
        this.context = context;
        this.values = values;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View rowView = inflater.inflate(R.layout.list_item, parent, false);

        TextView textView = ((View) rowView).findViewById(R.id.textView);
        Button btnBuka = rowView.findViewById(R.id.btnBuka);
        Button btnHapus = rowView.findViewById(R.id.btnHapus);

        textView.setText(values.get(position));

        btnBuka.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("ITEM", values.get(position));
                context.startActivity(intent);
            }
        });

        btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Item" + values.get(position) + "telah dihapus", Toast.LENGTH_SHORT).show();
                values.remove(position);
                notifyDataSetChanged();
            }
        });

        return rowView;
    }
}
