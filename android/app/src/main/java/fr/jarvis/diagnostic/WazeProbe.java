package fr.jarvis.diagnostic;
import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public class WazeProbe extends AccessibilityService {
 static volatile String report="Aucune donnée Waze reçue";
 public void onAccessibilityEvent(AccessibilityEvent e){
 if(e.getPackageName()==null||!"com.waze".contentEquals(e.getPackageName()))return;
 AccessibilityNodeInfo n=getRootInActiveWindow();
 if(n==null||!"com.waze".contentEquals(n.getPackageName()==null?"":n.getPackageName()))return;
 StringBuilder b=new StringBuilder(); scan(n,b,0); report=b.length()==0?"Aucun texte accessible":b.toString();
 }
 private void scan(AccessibilityNodeInfo n,StringBuilder b,int depth){
 if(n==null||depth>30||b.length()>4000)return;
 if(n.getText()!=null)b.append(n.getText()).append('\n');
 if(n.getContentDescription()!=null)b.append(n.getContentDescription()).append('\n');
 for(int i=0;i<n.getChildCount()&&b.length()<4000;i++)scan(n.getChild(i),b,depth+1);
 }
 public void onInterrupt(){}
 public void onDestroy(){report="Service arrêté";super.onDestroy();}
}