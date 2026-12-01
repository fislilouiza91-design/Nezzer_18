package com.lazada.msg.ui.view.refresh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CircleImageView extends ImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Animation.AnimationListener a;
    public final int b;

    public class a extends OvalShape {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final Paint b;
        public final int c;

        public a(int i, int i2) {
            Paint paint = new Paint();
            this.b = paint;
            this.a = i;
            this.c = i2;
            float f = i2 / 2;
            paint.setShader(new RadialGradient(f, f, i, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public final void draw(Canvas canvas, Paint paint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1326317513")) {
                iSurgeon.surgeon$dispatch("-1326317513", new Object[]{this, canvas, paint});
                return;
            }
            CircleImageView circleImageView = CircleImageView.this;
            float width = circleImageView.getWidth() / 2;
            float height = circleImageView.getHeight() / 2;
            int i = this.c;
            canvas.drawCircle(width, height, (i / 2) + this.a, this.b);
            canvas.drawCircle(width, height, i / 2, paint);
        }
    }

    public CircleImageView(Context context, int i, float f) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f2 = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (f * f2 * 2.0f);
        int i3 = (int) (1.75f * f2);
        int i4 = (int) (BitmapDescriptorFactory.HUE_RED * f2);
        int i5 = (int) (3.5f * f2);
        this.b = i5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162493186") ? ((Boolean) iSurgeon.surgeon$dispatch("-162493186", new Object[]{this})).booleanValue() : true) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.s(this, f2 * 4.0f);
        } else {
            shapeDrawable = new ShapeDrawable(new a(i5, i2));
            Paint paint = shapeDrawable.getPaint();
            WeakHashMap weakHashMap2 = ViewCompat.a;
            setLayerType(1, paint);
            shapeDrawable.getPaint().setShadowLayer(i5, i4, i3, 503316480);
            setPadding(i5, i5, i5, i5);
        }
        shapeDrawable.getPaint().setColor(i);
        setBackgroundDrawable(shapeDrawable);
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399128459")) {
            iSurgeon.surgeon$dispatch("-1399128459", new Object[]{this});
            return;
        }
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593445170")) {
            iSurgeon.surgeon$dispatch("-593445170", new Object[]{this});
            return;
        }
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30367296")) {
            iSurgeon.surgeon$dispatch("30367296", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onMeasure(i, i2);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-162493186") ? ((Boolean) iSurgeon2.surgeon$dispatch("-162493186", new Object[]{this})).booleanValue() : true) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i3 = this.b * 2;
        setMeasuredDimension(measuredWidth + i3, getMeasuredHeight() + i3);
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617904449")) {
            iSurgeon.surgeon$dispatch("1617904449", new Object[]{this, animationListener});
        } else {
            this.a = animationListener;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208545909")) {
            iSurgeon.surgeon$dispatch("-208545909", new Object[]{this, Integer.valueOf(i)});
        } else if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(getResources().getColor(i));
        }
    }
}
