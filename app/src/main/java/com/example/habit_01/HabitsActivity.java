package com.example.habit_01;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HabitsActivity extends AppCompatActivity {

    private CardView cardHabit1;
    private Button btnPopupMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habits);

        cardHabit1 = findViewById(R.id.cardHabit1);
        btnPopupMenu = findViewById(R.id.btnPopupMenu);

        // Register Context Menu for Long Click on Card 1
        registerForContextMenu(cardHabit1);

        // Popup Menu setup
        btnPopupMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(HabitsActivity.this, v);
                popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();
                        if (id == R.id.pop_sort) {
                            Toast.makeText(HabitsActivity.this, "Sorted by Name", Toast.LENGTH_SHORT).show();
                            return true;
                        } else if (id == R.id.pop_filter) {
                            Toast.makeText(HabitsActivity.this, "Filtered Completed", Toast.LENGTH_SHORT).show();
                            return true;
                        } else if (id == R.id.pop_refresh) {
                            Toast.makeText(HabitsActivity.this, "List Refreshed", Toast.LENGTH_SHORT).show();
                            return true;
                        }
                        return false;
                    }
                });
                popupMenu.show();
            }
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Habit Options");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.ctx_view) {
            Toast.makeText(this, "Viewing Habit Details", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_share) {
            Toast.makeText(this, "Habit Shared", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_reminder) {
            Toast.makeText(this, "Reminder Set", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
