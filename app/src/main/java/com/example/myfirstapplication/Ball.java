package com.example.myfirstapplication;

public class Ball implements Runnable {

    float x = 100;
    float y = 100;
    int direction;
    BallView view;

    public Ball(BallView view, int direction) {

        this.view = view;
        this.direction = direction;
    }

    @Override
    public void run(){

        while(true){

            switch(direction){

                case 0:
                    y += 5; // Top → Bottom
                    break;

                case 1:
                    y -= 5; // Bottom → Top
                    break;

                case 2:
                    x += 5; // Left → Right
                    break;

                case 3:
                    x -= 5; // Right → Left
                    break;

                case 4:
                    x += 5;
                    y += 5;
                    break;
            }

            view.postInvalidate();

            try{
                Thread.sleep(40);
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}