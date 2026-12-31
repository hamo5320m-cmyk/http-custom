// © Mohammed_Salem
package com.mohamedsalem.httpcustom;
import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import android.os.Bundle;
import android.widget.*;
import java.io.*;

public class MainActivity extends Activity{
TextView log;
protected void onCreate(Bundle b){
super.onCreate(b);
LinearLayout l=new LinearLayout(this);
l.setOrientation(LinearLayout.VERTICAL);
l.setPadding(40,40,40,40);

TextView title=new TextView(this);
title.setText("HTTP Custom\n© Mohammed_Salem");
title.setTextSize(26);
l.addView(title);

Button open=new Button(this);
open.setText("OPEN CONFIG (.hc)");
open.setOnClickListener(v->{
Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);
i.setType("*/*");
startActivityForResult(i,1);
});
l.addView(open);

Button connect=new Button(this);
connect.setText("CONNECT");
connect.setOnClickListener(v->{
Intent i=VpnService.prepare(this);
if(i!=null)startActivityForResult(i,2);
else startService(new Intent(this,MyVpnService.class));
log.setText("VPN Started");
});
l.addView(connect);

log=new TextView(this);
log.setText("اختار ملف .hc");
l.addView(log);
setContentView(l);
}

protected void onActivityResult(int r,int c,Intent d){
super.onActivityResult(r,c,d);
if(r==1&&c==RESULT_OK&&d!=null){
try{
InputStream in=getContentResolver().openInputStream(d.getData());
byte[] buf=new byte[in.available()];
in.read(buf);
log.setText(new String(buf).substring(0,Math.min(buf.length,2000)));
}catch(Exception e){log.setText("Error: "+e.getMessage());}
}
if(r==2&&c==RESULT_OK){
startService(new Intent(this,MyVpnService.class));
log.setText("VPN Started");
}
}
}
