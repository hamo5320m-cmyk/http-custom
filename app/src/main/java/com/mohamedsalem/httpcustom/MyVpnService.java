// © Mohammed_Salem
package com.mohamedsalem.httpcustom;
import android.content.Intent;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;

public class MyVpnService extends VpnService{
ParcelFileDescriptor tun;
public int onStartCommand(Intent i,int f,int s){
tun=new Builder()
.setSession("HTTP Custom - Mohammed_Salem")
.addAddress("10.0.0.2",32)
.addRoute("0.0.0.0",0)
.addDnsServer("8.8.8.8")
.establish();
return START_STICKY;
}
public void onDestroy(){
try{if(tun!=null)tun.close();}catch(Exception e){}
super.onDestroy();
}
}
