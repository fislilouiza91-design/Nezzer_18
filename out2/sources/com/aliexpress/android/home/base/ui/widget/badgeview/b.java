package com.aliexpress.android.home.base.ui.widget.badgeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ValueAnimator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final c[][] a;
    public final WeakReference<QBadgeView> b;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "87633303")) {
                iSurgeon.surgeon$dispatch("87633303", new Object[]{this, valueAnimator});
                return;
            }
            b bVar = b.this;
            QBadgeView qBadgeView = bVar.b.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                bVar.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.home.base.ui.widget.badgeview.b$b, reason: collision with other inner class name */
    public class C0059b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0059b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "138100901")) {
                iSurgeon.surgeon$dispatch("138100901", new Object[]{this, animator});
                return;
            }
            QBadgeView qBadgeView = b.this.b.get();
            if (qBadgeView != null) {
                qBadgeView.reset();
            }
        }
    }

    public class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public Random a;
        public float b;
        public float c;
        public float d;
        public int e;
        public int f;
        public Paint g;

        public final void a(float f, Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-586465799")) {
                iSurgeon.surgeon$dispatch("-586465799", new Object[]{this, Float.valueOf(f), canvas});
                return;
            }
            Paint paint = this.g;
            paint.setColor(this.e);
            float f2 = this.b;
            Random random = this.a;
            this.b = ((random.nextFloat() - 0.5f) * random.nextInt(this.f) * 0.1f) + f2;
            float fNextFloat = ((random.nextFloat() - 0.5f) * random.nextInt(this.f) * 0.1f) + this.c;
            this.c = fNextFloat;
            float f3 = this.b;
            float f4 = this.d;
            canvas.drawCircle(f3, fNextFloat, f4 - (f * f4), paint);
        }
    }

    public b(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        c[][] cVarArr;
        this.b = new WeakReference<>(qBadgeView);
        setFloatValues(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
        setDuration(500L);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438048100")) {
            cVarArr = (c[][]) iSurgeon.surgeon$dispatch("-1438048100", new Object[]{this, bitmap, pointF});
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float fMin = Math.min(width, height) / 6.0f;
            float width2 = pointF.x - (bitmap.getWidth() / 2.0f);
            float height2 = pointF.y - (bitmap.getHeight() / 2.0f);
            c[][] cVarArr2 = (c[][]) Array.newInstance((Class<?>) c.class, (int) (height / fMin), (int) (width / fMin));
            for (int i = 0; i < cVarArr2.length; i++) {
                for (int i2 = 0; i2 < cVarArr2[i].length; i2++) {
                    c cVar = new c();
                    Paint paint = new Paint();
                    cVar.g = paint;
                    paint.setAntiAlias(true);
                    paint.setStyle(Paint.Style.FILL);
                    cVar.a = new Random();
                    float f = i2 * fMin;
                    float f2 = i * fMin;
                    cVar.e = bitmap.getPixel((int) f, (int) f2);
                    cVar.b = f + width2;
                    cVar.c = f2 + height2;
                    cVar.d = fMin;
                    cVar.f = Math.max(width, height);
                    cVarArr2[i][i2] = cVar;
                }
            }
            bitmap.recycle();
            cVarArr = cVarArr2;
        }
        this.a = cVarArr;
        addUpdateListener(new a());
        addListener(new C0059b());
    }

    public final void a(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407554461")) {
            iSurgeon.surgeon$dispatch("407554461", new Object[]{this, canvas});
            return;
        }
        int i = 0;
        while (true) {
            c[][] cVarArr = this.a;
            if (i >= cVarArr.length) {
                return;
            }
            int i2 = 0;
            while (true) {
                c[] cVarArr2 = cVarArr[i];
                if (i2 < cVarArr2.length) {
                    cVarArr2[i2].a(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i2++;
                }
            }
            i++;
        }
    }
}
