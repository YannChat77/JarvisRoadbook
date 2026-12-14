package fr.jarvis.diagnostic;
import android.app.Activity;import android.os.Bundle;import android.content.Intent;import android.provider.Settings;import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,40,24,24);
 TextView intro=new TextView(this);intro.setText("Diagnostic à l'arrêt uniquement. Autorisez le service Jarvis, ouvrez Waze puis revenez ici. Les textes accessibles de Waze restent en mémoire locale, sans transmission.");l.addView(intro);
 Button settings=new Button(this);settings.setText("Autoriser le diagnostic");settings.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));l.addView(settings);
 TextView out=new TextView(this);Button refresh=new Button(this);refresh.setText("Afficher le dernier relevé");refresh.setOnClickListener(v->out.setText(WazeProbe.report));l.addView(refresh);ScrollView scroll=new ScrollView(this);scroll.addView(out);l.addView(scroll);setContentView(l);}
}