package com.example.tpms;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    private final float[] pressure = {2.2f, 2.3f, 2.4f, 2.4f};
    private Dashboard dashboard;
    private TextView status;
    private final float threshold = 1.8f; // Demonstration only, not a vehicle specification.

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(7, 19, 33));
        root.setPadding(dp(12), dp(16), dp(12), dp(14));
        TextView title = text("CAR TPMS", 25, Color.WHITE);
        root.addView(title);
        TextView subtitle = text("LIVE VIEW  |  DEMONSTRATION", 12, Color.rgb(93, 205, 232));
        root.addView(subtitle);
        dashboard = new Dashboard();
        root.addView(dashboard, new LinearLayout.LayoutParams(-1, 0, 1));
        status = text("", 16, Color.WHITE);
        root.addView(status);
        Button simulate = new Button(this);
        simulate.setText("Simulate FL low pressure");
        simulate.setOnClickListener(v -> { pressure[0] = 1.5f; update(); });
        root.addView(simulate);
        Button reset = new Button(this);
        reset.setText("Reset demonstration");
        reset.setOnClickListener(v -> { pressure[0]=2.2f;pressure[1]=2.3f;pressure[2]=2.4f;pressure[3]=2.4f;update(); });
        root.addView(reset);
        TextView note = text("BLE not connected. Values are simulated.", 12, Color.rgb(162, 180, 197));
        root.addView(note);
        setContentView(root);
        update();
    }
    private int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s);t.setTextSize(size);t.setTextColor(color);
        t.setGravity(Gravity.CENTER);t.setPadding(0,dp(5),0,dp(5));return t;
    }
    private void update() {
        boolean low=false;for(float p:pressure)if(p<threshold)low=true;
        status.setText(low?"WARNING  |  LOW TYRE PRESSURE":"ALL FOUR TYRES NORMAL");
        status.setTextColor(low?Color.rgb(255,116,105):Color.rgb(94,237,170));
        dashboard.invalidate();
    }
    class Dashboard extends View {
        Bitmap car;
        Paint p = new Paint(3);
        Dashboard() { super(MainActivity.this);car=BitmapFactory.decodeResource(getResources(),R.drawable.car_top);setLayerType(View.LAYER_TYPE_SOFTWARE,null); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();
            c.drawColor(Color.rgb(7,19,33));
            // Image centered, with tyre readouts anchored at all four wheel positions.
            float imageW=Math.min(w*0.72f,h*0.48f);
            float imageH=imageW*car.getHeight()/car.getWidth();
            if(imageH>h*0.93f){imageH=h*0.93f;imageW=imageH*car.getWidth()/car.getHeight();}
            float left=(w-imageW)/2, top=(h-imageH)/2;
            p.setColor(Color.WHITE);
            c.drawBitmap(car,null,new RectF(left,top,left+imageW,top+imageH),p);
            float chipW=Math.min(w*0.27f,dp(105)),chipH=dp(61);
            chip(c,"FL",pressure[0],left-chipW*0.65f,top+imageH*0.20f,chipW,chipH);
            chip(c,"FR",pressure[1],left+imageW-chipW*0.35f,top+imageH*0.20f,chipW,chipH);
            chip(c,"RL",pressure[2],left-chipW*0.65f,top+imageH*0.72f,chipW,chipH);
            chip(c,"RR",pressure[3],left+imageW-chipW*0.35f,top+imageH*0.72f,chipW,chipH);
        }
        void chip(Canvas c,String name,float value,float x,float y,float width,float height) {
            x=Math.max(2,Math.min(getWidth()-width-2,x));
            y=Math.max(2,Math.min(getHeight()-height-2,y));
            boolean low=value<threshold;
            p.setColor(Color.rgb(14,34,52));p.setStyle(Paint.Style.FILL);
            c.drawRoundRect(new RectF(x,y,x+width,y+height),dp(12),dp(12),p);
            p.setColor(low?Color.rgb(255,105,98):Color.rgb(85,237,177));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(dp(2));
            c.drawRoundRect(new RectF(x,y,x+width,y+height),dp(12),dp(12),p);p.setStyle(Paint.Style.FILL);
            p.setTextAlign(Paint.Align.CENTER);p.setTypeface(Typeface.create("sans-serif-medium",Typeface.BOLD));
            p.setTextSize(dp(13));c.drawText(name,x+width/2,y+dp(18),p);
            p.setColor(Color.WHITE);p.setTextSize(dp(18));
            c.drawText(String.format(Locale.US,"%.1f bar",value),x+width/2,y+dp(43),p);
        }
    }
}

}
