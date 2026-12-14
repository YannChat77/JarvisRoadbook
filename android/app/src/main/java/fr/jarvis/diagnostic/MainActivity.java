package fr.jarvis.diagnostic;
import android.app.Activity;import android.os.Bundle;import android.content.Intent;import android.provider.Settings;import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,40,24,24);
 TextView intro=new TextView(this);intro.setText("Test à l’arrêt. Android autorise techniquement l’accès à toutes les notifications; Jarvis ignore celles qui ne proviennent pas de Maps. Aucun envoi réseau ni stockage. Autorisez seulement si vous acceptez cet accès.");l.addView(intro);
 Button settings=new Button(this);settings.setText("Paramètres accès notifications");settings.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));l.addView(settings);
 TextView out=new TextView(this);ImageView img=new ImageView(this);l.addView(img,new LinearLayout.LayoutParams(120,120));Button refresh=new Button(this);refresh.setText("Afficher le relevé Maps");refresh.setOnClickListener(v->{out.setText(WazeProbe.report);img.setImageDrawable(WazeProbe.icon);});l.addView(refresh);ScrollView scroll=new ScrollView(this);scroll.addView(out);l.addView(scroll);setContentView(l);}
}