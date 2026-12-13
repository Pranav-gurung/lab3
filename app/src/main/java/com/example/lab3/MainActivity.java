package com.example.lab3;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    Button changeWallpaper;
    Timer myTimer;
    Drawable drawable;
    WallpaperManager wpm;
    int id=1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        myTimer=new Timer();
        wpm=WallpaperManager.getInstance(this);
        changeWallpaper=findViewById(R.id.btn);
        changeWallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setWallpaper();
            }
        });
    }
    private void setWallpaper(){
        myTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if(id==1){
                    drawable=getResources().getDrawable(R.drawable.wallpaper1);
                    id=2;
                }
                else if(id==2){
                    drawable=getResources().getDrawable(R.drawable.wallpaper2);
                    id=3;
                }
                else if(id==3){
                    drawable=getResources().getDrawable(R.drawable.wallpaper3);
                    id=4;
                }
                else if(id==4){
                    drawable=getResources().getDrawable(R.drawable.wallpaper4);
                    id=5;
                }
                else if(id==5){
                    drawable=getResources().getDrawable(R.drawable.wallpaper5);
                    id=6;
                }
                else if(id==6){
                    drawable=getResources().getDrawable(R.drawable.wallpaper6);
                    id=1;
                }
                Bitmap wallpaper=((BitmapDrawable)drawable).getBitmap();
                try{
                    wpm.setBitmap(wallpaper);
                }
                catch (IOException e){
                    e.printStackTrace();
                }
            }
        },0,5000);
    }
}