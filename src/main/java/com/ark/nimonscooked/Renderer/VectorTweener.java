package com.ark.nimonscooked.Renderer;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Updatable;
import com.ark.nimonscooked.World.Vector;

public class VectorTweener implements Updatable {
    boolean isLerping = false;
    final Vector initialVector;
    Vector currentVector;
    final Vector targetVector;
    final double seconds;
    Ease ease;
    public VectorTweener(Vector v1, Vector v2, double seconds, Ease ease){
        initialVector = v1;
        currentVector = v1;
        targetVector = v2;
        isLerping = true;
        this.ease = ease;
        this.seconds = seconds;
        NimonsCooked.registerUpdate(this);
    }

    public enum Ease{
        LINEAR_IN(1, 1),
        LINEAR_OUT(1, 2),
        LINEAR_INOUT(1,3),
        QUAD_IN(2, 1),
        QUAD_OUT(2, 2),
        QUAD_INOUT(2,3),
        CUBIC_IN(3, 1),
        CUBIC_OUT(3, 2),
        CUBIC_INOUT(3,3);
        int n;
        int id;
        Ease(int power, int id){this.n = power; this.id = id;}
        float getValue(float t){
            if(id==1){
                return (float) Math.pow(t, n);
            }else if(id==2){
                return (float) (1-Math.pow(1-t, n));
            }else if(id==3){
                if(t<0.5){
                    return (float) (Math.pow(2, n-1)*Math.pow(t,n));
                }else{
                    return (float) (1-Math.pow(-2*t+2, n)/2);
                }
            }else return t;
        }
    }

    public void lerp(float percentage) {
        if(!isLerping) return;
        if(percentage >= 1){
            endLerp();
            return;
        }
        Vector delta = new Vector((targetVector.x- initialVector.x)* ease.getValue(percentage), (targetVector.y- initialVector.y)* ease.getValue(percentage));
        currentVector.add(delta);
    }

    public void endLerp(){
        isLerping = false;
        currentVector = targetVector;
        NimonsCooked.unregisterUpdate(this);
    }

    public void pauseLerp(){
        isLerping = false;
    }

    double countTimer = 0;
    @Override
    public void update(double dt) {
        countTimer += dt;
        lerp((float) (countTimer/seconds));
    }

    public boolean isLerping() {
        return isLerping;
    }

    public Vector getCurrentVector() {
        return currentVector;
    }

    public Vector getTargetVector() {
        return targetVector;
    }
}
