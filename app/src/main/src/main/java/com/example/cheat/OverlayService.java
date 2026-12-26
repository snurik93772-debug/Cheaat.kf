package com.example.cheat;

import android.app.Service;
import android.content.Intent;
import android.graphics.*;
import android.os.IBinder;
import android.view.*;
import android.widget.Button;

public class OverlayService extends Service {
    private WindowManager wm;
    private View overlayView;
    private Button floatingButton;
    private boolean espOn = true;

    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);

        floatingButton = new Button(this);
        floatingButton.setText("G");
        floatingButton.setOnClickListener(v -> {
            espOn = !espOn;
            overlayView.invalidate();
        });

        WindowManager.LayoutParams btnLp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT);
        btnLp.gravity = Gravity.TOP | Gravity.START;
        btnLp.x = 50;
        btnLp.y = 200;

        wm.addView(floatingButton, btnLp);

        overlayView = new View(this) {
            @Override
            protected void onDraw(Canvas c) {
                super.onDraw(c);
                if (!espOn) return;
                Paint p = new Paint();
                p.setColor(Color.RED);
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(5f);
                c.drawRect(200, 400, 400, 700, p);
            }
        };

        WindowManager.LayoutParams ovLp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT);

        wm.addView(overlayView, ovLp);
    }

    @Override
    public IBinder onBind(Intent i) { return null; }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (overlayView != null) wm.removeView(overlayView);
        if (floatingButton != null) wm.removeView(floatingButton);
    }
}
