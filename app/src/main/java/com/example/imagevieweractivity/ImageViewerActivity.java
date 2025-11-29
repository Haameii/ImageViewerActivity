package com.example.imagevieweractivity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


public class ImageViewerActivity extends AppCompatActivity {

    private ImageView img;
    private TextView tvCounter;
    private Button btnPrev, btnNext;

    // TODO: đổi tên ảnh theo của bạn
    private final int[] images = new int[] {
            R.drawable.pic_1,
            R.drawable.pic_2,
            R.drawable.pic_3,
            R.drawable.pic_4
    };
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_viewer);

        img = findViewById(R.id.img);
        tvCounter = findViewById(R.id.tvCounter);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);

        render();

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            render();
        });
        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            render();
        });
    }

    private void render() {
        img.setImageResource(images[index]);
        tvCounter.setText(getString(R.string.counter, index + 1, images.length));
    }
}
