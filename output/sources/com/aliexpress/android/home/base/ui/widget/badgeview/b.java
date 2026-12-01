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
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ValueAnimator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[][] f20853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<QBadgeView> f20854b;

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
            QBadgeView qBadgeView = bVar.f20854b.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                bVar.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.home.base.ui.widget.badgeview.b$b, reason: collision with other inner class name */
    public class C0191b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0191b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "138100901")) {
                iSurgeon.surgeon$dispatch("138100901", new Object[]{this, animator});
                return;
            }
            QBadgeView qBadgeView = b.this.f20854b.get();
            if (qBadgeView != null) {
                qBadgeView.reset();
            }
        }
    }

    public class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Random f20857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f20858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f20859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f20860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20861e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20862f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Paint f20863g;

        public final void a(float f12, Canvas canvas) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-586465799")) {
                iSurgeon.surgeon$dispatch("-586465799", new Object[]{this, Float.valueOf(f12), canvas});
                return;
            }
            Paint paint = this.f20863g;
            paint.setColor(this.f20861e);
            float f13 = this.f20858b;
            Random random = this.f20857a;
            this.f20858b = ((random.nextFloat() - 0.5f) * random.nextInt(this.f20862f) * 0.1f) + f13;
            float fNextFloat = ((random.nextFloat() - 0.5f) * random.nextInt(this.f20862f) * 0.1f) + this.f20859c;
            this.f20859c = fNextFloat;
            float f14 = this.f20858b;
            float f15 = this.f20860d;
            canvas.drawCircle(f14, fNextFloat, f15 - (f12 * f15), paint);
        }
    }

    public b(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        c[][] cVarArr;
        this.f20854b = new WeakReference<>(qBadgeView);
        setFloatValues(0.0f, 1.0f);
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
            for (int i12 = 0; i12 < cVarArr2.length; i12++) {
                for (int i13 = 0; i13 < cVarArr2[i12].length; i13++) {
                    c cVar = new c();
                    Paint paint = new Paint();
                    cVar.f20863g = paint;
                    paint.setAntiAlias(true);
                    paint.setStyle(Paint.Style.FILL);
                    cVar.f20857a = new Random();
                    float f12 = i13 * fMin;
                    float f13 = i12 * fMin;
                    cVar.f20861e = bitmap.getPixel((int) f12, (int) f13);
                    cVar.f20858b = f12 + width2;
                    cVar.f20859c = f13 + height2;
                    cVar.f20860d = fMin;
                    cVar.f20862f = Math.max(width, height);
                    cVarArr2[i12][i13] = cVar;
                }
            }
            bitmap.recycle();
            cVarArr = cVarArr2;
        }
        this.f20853a = cVarArr;
        addUpdateListener(new a());
        addListener(new C0191b());
    }

    public final void a(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407554461")) {
            iSurgeon.surgeon$dispatch("407554461", new Object[]{this, canvas});
            return;
        }
        int i12 = 0;
        while (true) {
            c[][] cVarArr = this.f20853a;
            if (i12 >= cVarArr.length) {
                return;
            }
            int i13 = 0;
            while (true) {
                c[] cVarArr2 = cVarArr[i12];
                if (i13 < cVarArr2.length) {
                    cVarArr2[i13].a(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i13++;
                }
            }
            i12++;
        }
    }
}
