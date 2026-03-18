package com.example.imitation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class User_profile extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);

        // Находим все ImageView, которые должны открываться в увеличенном виде
        ImageView avatar = findViewById(R.id.avatar);
        ImageView plusIcon = findViewById(R.id.plusIcon);
        ImageView bottomDecoration = findViewById(R.id.bottomDecoration);
        ImageView imageView3 = findViewById(R.id.imageView3);
        ImageView imageView5 = findViewById(R.id.imageView5);
        ImageView imageView6 = findViewById(R.id.imageView6);
        ImageView imageView8 = findViewById(R.id.imageView8);

        // Устанавливаем слушатель на каждую картинку
        setFullscreenClickListener(avatar);
        setFullscreenClickListener(plusIcon);
        setFullscreenClickListener(bottomDecoration);
        setFullscreenClickListener(imageView3);
        setFullscreenClickListener(imageView5);
        setFullscreenClickListener(imageView6);
        setFullscreenClickListener(imageView8);
    }

    /**
     * Устанавливает обработчик клика, который открывает изображение в полноэкранном режиме.
     * @param imageView ImageView, на который нужно установить слушатель
     */
    private void setFullscreenClickListener(final ImageView imageView) {
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Получаем ресурс изображения (drawable) из ImageView
                // Для этого нужно, чтобы изображение было установлено через setImageResource
                // или мы можем передать ID ресурса, если знаем его заранее.
                // Универсальный способ: получить tag с ID ресурса или сам ID.
                // Проще всего предположить, что изображение загружено из ресурса, и получить его через getTag,
                // но в вашем случае можно использовать следующий подход:

                // Так как мы не можем напрямую получить resourceId из ImageView,
                // используем тот факт, что в разметке все ImageView имеют srcCompat с известными именами.
                // Передадим в Intent идентификатор ресурса, полученный по id самого ImageView.
                // Но это не сработает, потому что id ImageView не совпадает с id drawable.

                // Альтернатива: передавать имя ресурса как строку или использовать HashMap.
                // Для простоты я предлагаю передавать сам Drawable через Parcelable? Но это сложно.

                // Вместо этого, мы можем в коде обработчика явно указывать, какой ресурс показывать.
                // Например, используем switch по id ImageView.

                int drawableResId = 0;

                if (imageView.getId() == R.id.avatar) {
                    drawableResId = R.drawable.ellipse_2;
                } else if (imageView.getId() == R.id.plusIcon) {
                    drawableResId = R.drawable.ic_plus;
                } else if (imageView.getId() == R.id.bottomDecoration) {
                    drawableResId = R.drawable.rectangle_84;
                } else if (imageView.getId() == R.id.imageView3) {
                    drawableResId = R.drawable.nav;
                } else if (imageView.getId() == R.id.imageView5) {
                    drawableResId = R.drawable.hamburger;
                } else if (imageView.getId() == R.id.imageView6) {
                    drawableResId = R.drawable.user;
                } else if (imageView.getId() == R.id.imageView8) {
                    drawableResId = R.drawable.logo__1_;
                }

                if (drawableResId != 0) {
                    Intent intent = new Intent(User_profile.this, FullscreenImageActivity.class);
                    intent.putExtra("drawableResId", drawableResId);
                    startActivity(intent);
                }
            }
        });
    }
}