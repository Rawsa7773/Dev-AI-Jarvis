
package com.devai.jarvis;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(8,12,22));
        getWindow().setNavigationBarColor(Color.rgb(8,12,22));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28,40,28,28);
        root.setBackgroundColor(Color.rgb(8,12,22));

        TextView title = new TextView(this);
        title.setText("D E V   A I");
        title.setTextColor(Color.rgb(80,190,255));
        title.setTextSize(32);
        root.addView(title);

        TextView status = new TextView(this);
        status.setText("Your personal AI assistant");
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setPadding(0,30,0,30);
        root.addView(status);

        EditText input = new EditText(this);
        input.setHint("Type a message...");
        input.setTextColor(Color.WHITE);
        root.addView(input);

        Button send = new Button(this);
        send.setText("SEND");
        root.addView(send);

        send.setOnClickListener(v -> {
            String msg = input.getText().toString().trim();
            status.setText(msg.isEmpty()
                ? "Type something first."
                : "DEV AI received: " + msg);
        });

        setContentView(root);
    }
}
