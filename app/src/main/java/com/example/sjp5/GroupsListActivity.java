package com.example.sjp5;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ShareActionProvider;
import androidx.core.view.MenuItemCompat;

public class GroupsListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_groups_list);

        var listView = (ListView) findViewById(R.id.groups_list);

        AdapterView.OnItemClickListener listener = (adapterView, view, i, l) -> {
            String group = adapterView.getItemAtPosition(i).toString();
            Intent intent = new Intent(GroupsListActivity.this, StudentGroupActivity.class);
            intent.putExtra(StudentGroupActivity.GROUP_NUMBER, group);
            startActivity(intent);
        };
        listView.setOnItemClickListener(listener);
    }

    @Override
    protected void onStart() {
        super.onStart();

        var listView = (ListView) findViewById(R.id.groups_list);
        ArrayAdapter<StudentsGroup> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                StudentsGroup.groups()
        );
        listView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.groups_menu, menu);

        StringBuilder text = new StringBuilder();
        for (StudentsGroup group : StudentsGroup.groups()) {
            text.append(group.getNumber()).append("\n");
        }

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, text.toString());
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Список груп");

        MenuItem item = menu.findItem(R.id.action_share);
        ShareActionProvider shareActionProvider =
                (ShareActionProvider) MenuItemCompat.getActionProvider(item);

        if (shareActionProvider != null) {
            shareActionProvider.setShareIntent(shareIntent);
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add_group) {
            startActivity(
                    new Intent(this, AddStudentGroupActivity.class)
            );
        }
        return super.onOptionsItemSelected(item);
    }
}
