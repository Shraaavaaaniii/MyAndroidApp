package com.example.myfirstapplication;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;

public class BallView extends View {

    Paint paint;
    ArrayList<Ball> balls = new ArrayList<>();

    public BallView(Context context, AttributeSet attrs) {
        super(context, attrs);

        paint = new Paint();
        paint.setColor(Color.RED);
    }

    public void addBall(int direction){

        Ball ball = new Ball(this, direction);
        balls.add(ball);

        Thread t = new Thread(ball);
        t.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {

        super.onDraw(canvas);

        for(Ball b : balls){
            canvas.drawCircle(b.x, b.y, 40, paint);
        }
    }
}