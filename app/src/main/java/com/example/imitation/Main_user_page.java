package com.example.imitation;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Main_user_page extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_user_page);

        // Получаем горизонтальный скролл и его внутренний LinearLayout
        HorizontalScrollView horizontalScrollView = findViewById(R.id.horizontalScrollView);
        LinearLayout horizontalLayout = (LinearLayout) horizontalScrollView.getChildAt(0);

        // Проходим по всем дочерним элементам (пунктам меню)
        int childCount = horizontalLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View menuItem = horizontalLayout.getChildAt(i);
            if (menuItem instanceof LinearLayout) {
                menuItem.setOnTouchListener(menuItemTouchListener);
            }
        }
    }

    // Единый обработчик касаний для всех пунктов меню
    private final View.OnTouchListener menuItemTouchListener = new View.OnTouchListener() {
        @Override
        public boolean onTouch(View v, MotionEvent event) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    // При нажатии меняем фон на светло-серый
                    v.setBackgroundColor(Color.parseColor("#DDDDDD"));
                    v.invalidate();
                    return true; // перехватываем событие

                case MotionEvent.ACTION_UP:
                    // Возвращаем исходный белый фон
                    v.setBackgroundColor(Color.WHITE);
                    v.invalidate();

                    // Выполняем действие при клике
                    handleMenuItemClick(v);

                    // Для доступности (accessibility)
                    v.performClick();
                    return true; // событие обработано

                case MotionEvent.ACTION_CANCEL:
                    // Если касание прервано (например, уведено за пределы)
                    v.setBackgroundColor(Color.WHITE);
                    v.invalidate();
                    return true;
            }
            return false;
        }
    };

    /**
     * Обрабатывает клик по пункту меню.
     * @param menuItemView нажатый LinearLayout
     */
    private void handleMenuItemClick(View menuItemView) {
        // Способ 1 (рекомендуемый): получить TextView по ID (если вы добавили ID в разметку)
        // Пример для первого пункта:
        // TextView textView = menuItemView.findViewById(R.id.txtSpokoistvie);
        // Если у всех пунктов разные ID, нужно определить, какой именно пункт нажат.
        // Удобно использовать теги или switch по id самого menuItem, если у menuItem тоже есть ID.

        // Способ 2 (универсальный, без изменения разметки):
        // Ищем TextView внутри LinearLayout (предполагаем, что это второй дочерний элемент)
        LinearLayout itemLayout = (LinearLayout) menuItemView;
        TextView textView = null;
        for (int i = 0; i < itemLayout.getChildCount(); i++) {
            View child = itemLayout.getChildAt(i);
            if (child instanceof TextView) {
                textView = (TextView) child;
                break;
            }
        }

        if (textView != null) {
            String itemName = textView.getText().toString();
            Toast.makeText(this, "Выбрано: " + itemName, Toast.LENGTH_SHORT).show();

            // Здесь можно добавить переход на другую активность:
            // Intent intent = new Intent(this, SomeActivity.class);
            // intent.putExtra("selected", itemName);
            // startActivity(intent);
        }
    }
}
