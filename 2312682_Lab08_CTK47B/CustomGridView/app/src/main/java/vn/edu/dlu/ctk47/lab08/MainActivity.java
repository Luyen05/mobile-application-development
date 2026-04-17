package vn.edu.dlu.ctk47.lab08;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;
import android.widget.AdapterView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridView gvContributors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gvContributors = findViewById(R.id.gvContributors);

        ArrayList<Contributor> list = new ArrayList<>();
        list.add(new Contributor(R.drawable.avatar_maboo,        "Maboo",          "283,297"));
        list.add(new Contributor(R.drawable.avatar_sameoldshawn, "SameOldShawn",   "252,433"));
        list.add(new Contributor(R.drawable.avatar_magnitude901, "Magnitude901",   "164,935"));
        list.add(new Contributor(R.drawable.avatar_brandon,      "Brandon",        "100,466"));
        list.add(new Contributor(R.drawable.avatar_clement,      "Clement_RGF",    "93,932"));
        list.add(new Contributor(R.drawable.avatar_nebja,        "Nebja",          "84,187"));
        list.add(new Contributor(R.drawable.avatar_bbds,         "BBDS",           "81,762"));
        list.add(new Contributor(R.drawable.avatar_pleasedemod,  "PleaseDe-ModMe", "79,243"));
        list.add(new Contributor(R.drawable.avatar_dlizzle,      "DLizzle",        "76,331"));
        list.add(new Contributor(R.drawable.avatar_palacelight,  "palacelight",    "75,497"));
        list.add(new Contributor(R.drawable.avatar_thedarkknight,"TheDarkKnight",  "69,138"));
        list.add(new Contributor(R.drawable.avatar_hellrel,      "hellrel",        "68,903"));

        ContributorAdapter adapter = new ContributorAdapter(this, list);
        gvContributors.setAdapter(adapter);

        gvContributors.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    int position, long id) {
                Contributor c = list.get(position);
                Toast.makeText(MainActivity.this,
                        c.username + ": " + c.score,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}