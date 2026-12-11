package com.example.tpms;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    private double front = 2.2, rear = 2.4;
    private TextView frontView, rearView, statusView;

    private TextView label(String value, int size) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(Color.WHITE);
        view.setGravity(Gravity.CENTER);
        view.setPadding(12, 24, 12, 24);
        return view;
    }

    private void refresh() {
        frontView.setText(String.format(Locale.US, "FRONT TYRE (FL)\n%.1f bar", front));
        rearView.setText(String.format(Locale.US, "REAR TYRE (RR)\n%.1f bar", rear));
        boolean low = front < 1.8 || rear < 1.8;
        statusView.setText(low ? "WARNING: Low tyre pressure" : "Tyre pressure normal");
        statusView.setTextColor(low ? Color.rgb(255, 130, 110) : Color.rgb(110, 230, 150));
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setPadding(24, 40, 24, 24);
        column.setBackgroundColor(Color.rgb(20, 30, 45));
        ScrollView scroll = new ScrollView(this);
        scroll.addView(column);
        setContentView(scroll);

        column.addView(label("2W TPMS MONITOR", 27));
        column.addView(label("Motorcycle tyre pressure dashboard", 16));
        frontView = label("", 26);
        rearView = label("", 26);
        statusView = label("", 19);
        column.addView(frontView);
        column.addView(rearView);
        column.addView(statusView);

        Button simulate = new Button(this);
        simulate.setText("Simulate low front pressure");
        simulate.setOnClickListener(v -> { front = 1.5; refresh(); });
        column.addView(simulate);
        Button reset = new Button(this);
        reset.setText("Reset demo pressures");
        reset.setOnClickListener(v -> { front = 2.2; rear = 2.4; refresh(); });
        column.addView(reset);
        column.addView(label("Demo readings only. BLE integration is not included.", 13));
        refresh();
    }
}
