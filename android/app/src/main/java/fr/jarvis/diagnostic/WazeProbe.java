package fr.jarvis.diagnostic;
import android.app.Notification;import android.os.Bundle;import android.service.notification.NotificationListenerService;import android.service.notification.StatusBarNotification;
public class WazeProbe extends NotificationListenerService {
 static volatile String report="Aucune notification Maps reçue";
 static volatile android.graphics.drawable.Drawable icon=null;
 static volatile String key="";
 @Override public void onListenerConnected(){super.onListenerConnected();StatusBarNotification[] all=getActiveNotifications();if(all!=null)for(StatusBarNotification s:all)onNotificationPosted(s);}
 @Override public void onNotificationPosted(StatusBarNotification s){if(!"com.google.android.apps.maps".equals(s.getPackageName()))return;Notification n=s.getNotification();Bundle b=n.extras;if(b==null)return;StringBuilder t=new StringBuilder();for(String k:new String[]{Notification.EXTRA_TITLE,Notification.EXTRA_TEXT,Notification.EXTRA_BIG_TEXT,Notification.EXTRA_SUB_TEXT}){CharSequence v=b.getCharSequence(k);if(v!=null)t.append(k).append(": ").append(v).append("\n");}try{icon=n.getLargeIcon()==null?null:n.getLargeIcon().loadDrawable(this);}catch(Exception e){icon=null;}key=s.getKey();report=t.length()==0?"Notification Maps sans texte standard":t.toString();}
 @Override public void onNotificationRemoved(StatusBarNotification s){if(s.getKey().equals(key)){report="Notification terminée";icon=null;key="";}}
 @Override public void onListenerDisconnected(){report="Service déconnecté";icon=null;key="";super.onListenerDisconnected();}
}