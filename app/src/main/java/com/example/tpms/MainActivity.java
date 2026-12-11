package com.example.tpms;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
 private final int orange=Color.rgb(244,91,29), ink=Color.rgb(27,40,56), muted=Color.rgb(100,117,139);
 private final float[] psi={33f,34f,32f,33f};
 private final String[] names={"FL","FR","RL","RR"};
 private final TextView[] readings=new TextView[4];
 private TextView status,assistantStatus;
 private LinearLayout content;
 private boolean demo=false, assistant=false;
 private Spinner tyre;
 private EditText target,tolerance;
 private int dp(float n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
 private GradientDrawable bg(int color,int stroke,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));if(stroke!=0)d.setStroke(dp(1),stroke);return d;}
 private TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
 private LinearLayout vertical(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
 private LinearLayout horizontal(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
 private void add(LinearLayout parent,View child,int width,int height){parent.addView(child,new LinearLayout.LayoutParams(width<0?width:dp(width),height<0?height:dp(height)));}
 private Button button(String s,boolean primary){Button b=new Button(this);b.setText(s);b.setAllCaps(false);b.setTextSize(12);b.setTextColor(primary?Color.WHITE:ink);b.setBackground(bg(primary?orange:Color.WHITE,primary?0:0xffc9d3dd,9));b.setPadding(dp(6),0,dp(6),0);return b;}
 private void gap(LinearLayout l,int h){add(l,new View(this),1,h);}
 private LinearLayout card(){LinearLayout l=vertical();l.setPadding(dp(14),dp(15),dp(14),dp(15));l.setBackground(bg(Color.WHITE,0xffd8e0e7,15));return l;}
 private TextView section(String name){TextView t=text("▏"+name,17,ink,true);t.setPadding(0,0,0,dp(12));return t;}
 @Override public void onCreate(Bundle state){super.onCreate(state);ScrollView sc=new ScrollView(this);sc.setFillViewport(true);content=vertical();content.setPadding(dp(15),dp(20),dp(15),dp(24));content.setBackgroundColor(0xfff4f5f7);sc.addView(content);setContentView(sc);render();}
 private void render(){content.removeAllViews();
  TextView brand=text("◢ AUMOVIO",25,Color.BLACK,true);add(content,brand,-1,-2);gap(content,7);
  TextView tag=text("E N G I N E E R I N G   D E M O N S T R A T O R",9,orange,true);add(content,tag,-1,-2);
  add(content,text("TPMS Live Monitor",23,ink,true),-1,-2);gap(content,8);
  View rule=new View(this);rule.setBackgroundColor(orange);add(content,rule,-1,2);gap(content,12);
  LinearLayout controls=horizontal();Button ble=button("Select BLE sensor",true),start=button("Start demo",false),stop=button("Stop",false);
  controls.addView(ble,new LinearLayout.LayoutParams(0,dp(45),1.5f));controls.addView(start,new LinearLayout.LayoutParams(0,dp(45),1));controls.addView(stop,new LinearLayout.LayoutParams(0,dp(45),0.75f));add(content,controls,-1,-2);
  ble.setOnClickListener(v->Toast.makeText(this,"BLE connection not implemented in this demo",Toast.LENGTH_LONG).show());
  start.setOnClickListener(v->{demo=true;psi[0]=33;psi[1]=34;psi[2]=32;psi[3]=33;update();});
  stop.setOnClickListener(v->{demo=false;assistant=false;update();});gap(content,10);
  LinearLayout tabs=horizontal();Button dash=button("Dashboard",true),settings=button("Settings",false);add(tabs,dash,105,42);add(tabs,settings,95,42);add(content,tabs,-1,-2);
  settings.setOnClickListener(v->Toast.makeText(this,"Use the target and tolerance settings below",Toast.LENGTH_SHORT).show());gap(content,8);
  status=text("",12,ink,false);status.setPadding(dp(12),dp(12),dp(12),dp(12));status.setBackground(bg(Color.WHITE,0,9));add(content,status,-1,-2);gap(content,12);
  LinearLayout vehicle=card();add(vehicle,section("Vehicle overview"),-1,-2);
  LinearLayout grid=horizontal();LinearLayout left=vertical(),right=vertical(),center=vertical();
  for(int idx:new int[]{0,2}){add(left,tyreCard(idx),-1,112);gap(left,13);}
  ImageView car=new ImageView(this);car.setImageResource(R.drawable.car_top);car.setScaleType(ImageView.ScaleType.FIT_CENTER);car.setBackground(bg(0xffedf0f3,0,10));
  add(center,car,-1,237);
  for(int idx:new int[]{1,3}){add(right,tyreCard(idx),-1,112);gap(right,13);}
  grid.addView(left,new LinearLayout.LayoutParams(0,-2,1.15f));grid.addView(center,new LinearLayout.LayoutParams(0,-2,0.9f));grid.addView(right,new LinearLayout.LayoutParams(0,-2,1.15f));add(vehicle,grid,-1,-2);
  add(vehicle,text("Front at top · Wheel positions: FL / FR / RL / RR",10,muted,false),-1,-2);add(content,vehicle,-1,-2);gap(content,12);
  LinearLayout fill=card();add(fill,section("Tire filling assistant"),-1,-2);
  add(fill,text("Tyre",12,ink,false),-1,-2);
  tyre=new Spinner(this);ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"Front left","Front right","Rear left","Rear right"});tyre.setAdapter(adapter);add(fill,tyre,-1,44);
  LinearLayout inputs=horizontal();LinearLayout a=vertical(),b=vertical();add(a,text("Target (psi)",12,ink,false),-1,-2);target=new EditText(this);target.setSingleLine(true);target.setInputType(8194);target.setText("33");add(a,target,-1,48);add(b,text("Tolerance (psi)",12,ink,false),-1,-2);tolerance=new EditText(this);tolerance.setSingleLine(true);tolerance.setInputType(8194);tolerance.setText("0.5");add(b,tolerance,-1,48);inputs.addView(a,new LinearLayout.LayoutParams(0,-2,1));inputs.addView(b,new LinearLayout.LayoutParams(0,-2,1));add(fill,inputs,-1,-2);gap(fill,8);
  LinearLayout actions=horizontal();Button assist=button("Start assistant",true),end=button("End session",false);actions.addView(assist,new LinearLayout.LayoutParams(0,dp(45),1));actions.addView(end,new LinearLayout.LayoutParams(0,dp(45),1));add(fill,actions,-1,-2);gap(fill,8);
  assistantStatus=text("Select a tyre and its vehicle-approved cold inflation pressure.",12,ink,false);assistantStatus.setPadding(dp(10),dp(12),dp(10),dp(12));assistantStatus.setBackground(bg(0xffedf3f6,0,8));add(fill,assistantStatus,-1,-2);gap(fill,8);
  add(fill,text("Demonstration only. Always verify pressure with an accurate tyre gauge.",10,muted,false),-1,-2);add(content,fill,-1,-2);
  assist.setOnClickListener(v->{try{float t=Float.parseFloat(target.getText().toString());float tol=Float.parseFloat(tolerance.getText().toString());if(t<=0||t>100||tol<0||tol>20)throw new NumberFormatException();if(!demo){assistantStatus.setText("Start demo first. Live BLE readings are not connected.");return;}assistant=true;update();}catch(NumberFormatException e){assistantStatus.setText("Enter valid positive target and tolerance values.");}});
  end.setOnClickListener(v->{assistant=false;assistantStatus.setText("Session ended.");});update();
 }
 private LinearLayout tyreCard(int idx){LinearLayout box=vertical();box.setGravity(Gravity.CENTER);box.setBackground(bg(0xfff7f9fb,0xffd4dde6,12));add(box,text(names[idx],15,muted,true),-2,-2);TextView value=text("-- psi",18,ink,true);value.setGravity(Gravity.CENTER);add(box,value,-1,-2);readings[idx]=value;TextView hint=text("No data",11,muted,false);hint.setGravity(Gravity.CENTER);add(box,hint,-1,-2);return box;}
 private void update(){if(status==null)return;status.setText(demo?"Demo running · Simulated tyre pressures":"Ready. Select a BLE device or start demo mode.");for(int i=0;i<4;i++){if(readings[i]!=null){readings[i].setText(demo?String.format(Locale.US,"%.1f psi",psi[i]):"-- psi");readings[i].setTextColor(demo?0xff1e8c64:muted);}}
  if(assistant&&assistantStatus!=null){try{int index=tyre.getSelectedItemPosition();float t=Float.parseFloat(target.getText().toString()),tol=Float.parseFloat(tolerance.getText().toString());float delta=psi[index]-t;assistantStatus.setText(Math.abs(delta)<=tol?"Target reached (demo). Verify with gauge.":delta<0?String.format(Locale.US,"Add %.1f psi (demo estimate)",-delta):String.format(Locale.US,"Above target by %.1f psi (demo estimate)",delta));}catch(Exception e){assistantStatus.setText("Check target settings.");}}}
}
