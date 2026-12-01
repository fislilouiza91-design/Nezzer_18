package com.etao.feimagesearch.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.play.core.splitinstall.internal.p;
import com.google.android.play.core.splitinstall.internal.q;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NewDotAnimView extends FrameLayout {
    public static final int MODE_BLINK = 1;
    public static final int MODE_HINT = 3;
    public static final int MODE_LINEUP = 2;
    public static final Random v = new Random(32234);
    public static final int w = p.b(37.5f);
    public static final int x = p.b(48.0f);
    public final LinkedList a;
    public final Paint b;
    public final Paint c;
    public long d;
    public int e;
    public long f;
    public int g;
    public RectF h;
    public final TextView i;
    public final View j;
    public final View k;
    public final ViewGroup l;
    public final View m;
    public final RelativeLayout n;
    public final View o;
    public final TextView p;
    public long q;
    public int r;
    public AnimatorSet s;
    public boolean t;
    public String u;

    public static class a extends d {
        public static final int i = p.b(5.0f);
        public static final int j = p.b(3.0f);
        public int f;
        public int g;
        public int h;

        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            int i2 = (int) (this.e * 255.0f);
            int i3 = 255;
            if (i2 >= 127) {
                i2 = 255 - i2;
            }
            int i4 = i2 * 2;
            if (i4 < 0) {
                i3 = 0;
            } else if (i4 <= 255) {
                i3 = i4;
            }
            Paint dotPaint = this.a.getDotPaint();
            dotPaint.setAlpha(i3);
            canvas.drawCircle(this.f, this.g, this.h, dotPaint);
        }
    }

    public static class b extends d {
        public static final int l = p.b(6.0f);
        public static final int m = p.b(3.0f);
        public static final int n = p.b(100.0f);
        public static final int o = p.b(25.0f);
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public boolean k;

        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            float fC;
            if (this.k) {
                Paint dotPaint = this.a.getDotPaint();
                dotPaint.setAlpha(255);
                float fD = (d() * this.h) + this.f;
                float fD2 = (d() * this.i) + this.g;
                long jA = a();
                if (jA < 300) {
                    fC = c(0L, 300L);
                } else {
                    fC = jA < 700 ? 1.0f : 1.0f - c(700L, 1000L);
                }
                canvas.drawCircle(fD, fD2, this.j * fC, dotPaint);
            }
        }

        public final float d() {
            long jA = a();
            if (jA < 300) {
                return BitmapDescriptorFactory.HUE_RED;
            }
            if (jA < 700) {
                return ((float) (Math.cos(((double) (c(300L, 700L) + 1.0f)) * 3.141592653589793d) / 2.0d)) + 0.5f;
            }
            return 1.0f;
        }
    }

    public static class c extends d {
        public static final int m = p.b(6.0f);
        public static final int n = p.b(2.0f);
        public static final int o = p.b(100.0f);
        public static final int p = p.b(25.0f);
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public boolean l;

        /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            float fC;
            float fC2;
            if (this.l) {
                NewDotAnimView newDotAnimView = this.a;
                Paint linePaint = newDotAnimView.getLinePaint();
                int i = this.f;
                float f = i;
                int i2 = this.h;
                float f2 = i2 - i;
                long j = 426;
                long j2 = 852;
                int iC = (int) (((a() < j ? BitmapDescriptorFactory.HUE_RED : c(j, j2)) * f2) + f);
                int i3 = this.g;
                float f3 = i3;
                int i4 = this.i;
                float f4 = i4 - i3;
                long j3 = 0;
                canvas.drawLine(iC, (int) (((a() < j ? BitmapDescriptorFactory.HUE_RED : c(j, j2)) * f4) + f3), (int) (((a() < j ? c(j3, j) : 1.0f) * f2) + f), (int) (((a() < j ? c(j3, j) : 1.0f) * f4) + f3), linePaint);
                Paint dotPaint = newDotAnimView.getDotPaint();
                dotPaint.setAlpha(255);
                long j4 = 284;
                long j5 = 568;
                long jA = a();
                if (jA > j3 && jA < j4) {
                    fC = c(j3, j4);
                } else if (jA < j4 || jA > j5) {
                    fC = (jA <= j5 || jA >= j2) ? BitmapDescriptorFactory.HUE_RED : 1.0f - c(j5, j2);
                } else {
                    fC = 1.0f;
                }
                canvas.drawCircle(f, f3, this.j * fC, dotPaint);
                float f5 = i2;
                float f6 = i4;
                long j6 = 142;
                long j7 = 710;
                long j8 = 994;
                long jA2 = a();
                if (jA2 <= j6) {
                    fC2 = BitmapDescriptorFactory.HUE_RED;
                } else if (jA2 > j6 && jA2 < j) {
                    fC2 = c(j6, j);
                } else if (jA2 >= j && jA2 <= j7) {
                    fC2 = 1.0f;
                } else if (jA2 <= j7 || jA2 >= j8) {
                    fC2 = BitmapDescriptorFactory.HUE_RED;
                } else {
                    fC2 = 1.0f - c(j7, j8);
                }
                canvas.drawCircle(f5, f6, this.k * fC2, dotPaint);
            }
        }
    }

    public static abstract class d {
        public final NewDotAnimView a;
        public final long b;
        public long c;
        public long d = 300;
        public float e = BitmapDescriptorFactory.HUE_RED;

        public d(NewDotAnimView newDotAnimView, long j) {
            this.a = newDotAnimView;
            this.b = j;
            this.c = j;
        }

        public final long a() {
            return this.c - this.b;
        }

        public abstract void b(Canvas canvas);

        public final float c(long j, long j2) {
            return (a() - j) / (j2 - j);
        }
    }

    public NewDotAnimView(Context context) {
        this(context, null);
    }

    private long getBatchTime() {
        return this.g == 1 ? 1400L : 4000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Paint getDotPaint() {
        return this.b;
    }

    private long getFireInterval() {
        return this.g == 2 ? 16L : 100L;
    }

    private int getFireNumber() {
        return this.g == 2 ? 8 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Paint getLinePaint() {
        return this.c;
    }

    public static int randomInt(int i, int i2) {
        return v.nextInt(i2 - i) + i;
    }

    public int getMode() {
        return this.g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iNextInt;
        super.onDraw(canvas);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (this.d == 0) {
            this.d = jCurrentTimeMillis;
        }
        int i = this.g;
        LinkedList linkedList = this.a;
        if (i == 1 || i == 3) {
            long j2 = jCurrentTimeMillis - this.d;
            if (j2 >= getBatchTime()) {
                this.d = jCurrentTimeMillis;
                this.e = -1;
            } else {
                j = j2;
            }
            int iMin = Math.min(getFireNumber() - 1, (int) (j / getFireInterval()));
            if (iMin != this.e) {
                this.e = iMin;
                int width = getWidth();
                int height = getHeight();
                a aVar = new a(this, jCurrentTimeMillis);
                aVar.d = 1000L;
                aVar.f = width > 0 ? v.nextInt(width) : 0;
                int i2 = (height * 4) / 6;
                if (i2 > 0) {
                    iNextInt = v.nextInt(i2) + (height / 6);
                } else {
                    iNextInt = 0;
                }
                aVar.g = iNextInt;
                Random random = v;
                int i3 = a.i;
                int i4 = a.j;
                aVar.h = random.nextInt(i3 - i4) + i4;
                linkedList.add(aVar);
            }
        } else {
            float fHeight = this.h.height() * this.h.width();
            if (jCurrentTimeMillis - this.f > ((fHeight * (((double) fHeight) > 0.8d ? 6.5f : 5.5f)) + 8.0f) * getFireInterval()) {
                this.f = jCurrentTimeMillis;
                int width2 = getWidth();
                int height2 = getHeight();
                RectF rectF = this.h;
                c cVar = new c(this, jCurrentTimeMillis);
                cVar.l = true;
                cVar.d = 1000L;
                float f = width2;
                int iNextInt2 = (int) ((rectF.left * f) + v.nextInt((int) (rectF.width() * f)));
                cVar.f = iNextInt2;
                float f2 = height2;
                int iNextInt3 = (int) ((rectF.top * f2) + v.nextInt((int) (rectF.height() * f2)));
                cVar.g = iNextInt3;
                int iRandomInt = randomInt(c.p, c.o);
                int iRandomInt2 = randomInt(-1, 2) * iRandomInt;
                int iRandomInt3 = randomInt(-1, 2) * iRandomInt;
                int i5 = iNextInt2 + iRandomInt2;
                cVar.h = i5;
                int i6 = iNextInt3 + iRandomInt3;
                cVar.i = i6;
                RectF rectF2 = new RectF();
                q.f(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2), rectF, rectF2);
                if (!rectF2.contains(i5, i6)) {
                    cVar.l = false;
                }
                int i7 = c.n;
                int i8 = c.m;
                cVar.j = randomInt(i7, i8);
                cVar.k = randomInt(i7, i8);
                linkedList.add(cVar);
                RectF rectF3 = this.h;
                b bVar = new b(this, jCurrentTimeMillis);
                bVar.k = true;
                bVar.d = 1000L;
                int iNextInt4 = (int) ((rectF3.left * f) + v.nextInt((int) (rectF3.width() * f)));
                bVar.f = iNextInt4;
                int iNextInt5 = (int) ((rectF3.top * f2) + v.nextInt((int) (rectF3.height() * f2)));
                bVar.g = iNextInt5;
                int iRandomInt4 = randomInt(b.o, b.n);
                int iRandomInt5 = randomInt(-1, 2) * iRandomInt4;
                bVar.h = iRandomInt5;
                int iRandomInt6 = randomInt(-1, 2) * iRandomInt4;
                bVar.i = iRandomInt6;
                RectF rectF4 = new RectF();
                q.f(new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f, f2), rectF3, rectF4);
                if (!rectF4.contains(iNextInt4 + iRandomInt5, iNextInt5 + iRandomInt6)) {
                    bVar.k = false;
                }
                bVar.j = randomInt(b.m, b.l);
                linkedList.add(bVar);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            float fA = dVar.a() / dVar.d;
            dVar.e = fA;
            dVar.c = jCurrentTimeMillis;
            if (fA >= 1.0f) {
                it.remove();
            } else {
                dVar.b(canvas);
            }
        }
        TextView textView = this.p;
        textView.setVisibility(4);
        int i9 = this.g;
        TextView textView2 = this.i;
        View view = this.o;
        RelativeLayout relativeLayout = this.n;
        if (i9 == 2 && this.r != 255) {
            int i10 = (int) (((jCurrentTimeMillis - this.q) / 600.0f) * 255.0f);
            this.r = i10;
            if (i10 < 0) {
                this.r = 0;
            }
            if (this.r > 255) {
                this.r = 255;
            }
            relativeLayout.setVisibility(0);
            view.setVisibility(0);
            textView2.setAlpha(this.r / 255.0f);
            relativeLayout.setAlpha(this.r / 255);
        } else if (i9 == 1 && this.r != 0) {
            int i11 = 255 - ((int) (((jCurrentTimeMillis - this.q) / 600.0f) * 255.0f));
            this.r = i11;
            if (i11 < 0) {
                this.r = 0;
                relativeLayout.setVisibility(4);
                view.setVisibility(4);
            }
            if (this.r > 255) {
                this.r = 255;
            }
            textView2.setAlpha(this.r / 255.0f);
            relativeLayout.setAlpha(this.r / 255.0f);
        } else if (i9 == 3) {
            relativeLayout.setVisibility(4);
            view.setVisibility(4);
            textView.setVisibility(0);
        }
        invalidate();
    }

    public void onParentDestroy() {
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            this.t = false;
            animatorSet.end();
            this.s = null;
        }
    }

    public void setHintText(String str) {
        this.u = str;
        this.p.setText(str);
    }

    public void setLabel(String str, boolean z) {
        View view = this.k;
        TextView textView = this.i;
        if (z) {
            textView.setBackgroundResource(2131231958);
            view.setBackgroundResource(2131231952);
        } else {
            textView.setBackgroundResource(2131231959);
            view.setBackgroundResource(2131231951);
        }
        textView.setText(str);
    }

    public void setOnLableClickedListener(View.OnClickListener onClickListener) {
        this.o.setOnClickListener(onClickListener);
        this.i.setOnClickListener(onClickListener);
    }

    public void setRegion(RectF rectF) {
        if (rectF != null) {
            this.h.set(rectF);
        } else {
            this.h.set(0.25f, 0.3f, 0.75f, 0.6f);
        }
    }

    public void switchMode(int i) {
        this.g = i;
        this.q = System.currentTimeMillis();
        this.f = 0L;
        if (this.g != 2) {
            AnimatorSet animatorSet = this.s;
            if (animatorSet != null) {
                this.t = false;
                animatorSet.end();
                return;
            }
            return;
        }
        this.r = 0;
        this.d = System.currentTimeMillis();
        this.e = -1;
        TextView textView = this.i;
        textView.setVisibility(0);
        View view = this.o;
        view.setVisibility(0);
        textView.setAlpha(BitmapDescriptorFactory.HUE_RED);
        Point point = new Point((int) (this.h.centerX() * getWidth()), (int) (this.h.centerY() * getHeight()));
        RelativeLayout relativeLayout = this.n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.topMargin = point.y - (layoutParams.height / 2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, p.b(37.5f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(p.b(19.0f), p.b(1.0f));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        int i2 = point.x;
        int width = getWidth() / 2;
        ViewGroup viewGroup = this.l;
        View view2 = this.m;
        if (i2 > width) {
            layoutParams.rightMargin = getWidth() - point.x;
            layoutParams.leftMargin = 0;
            layoutParams.gravity = 5;
            textView.setMaxWidth((getWidth() / 2) - p.b(26.0f));
            layoutParams2.addRule(13);
            layoutParams2.addRule(9);
            layoutParams3.addRule(13);
            layoutParams3.addRule(1, 2131363410);
            layoutParams4.addRule(13);
            layoutParams4.addRule(1, 2131363408);
            layoutParams4.leftMargin = p.b(-9.0f);
            textView.setLayoutParams(layoutParams2);
            view2.setLayoutParams(layoutParams3);
            viewGroup.setLayoutParams(layoutParams4);
        } else {
            layoutParams.leftMargin = point.x;
            layoutParams.rightMargin = 0;
            layoutParams.gravity = 3;
            layoutParams4.addRule(9);
            layoutParams4.addRule(13);
            layoutParams4.leftMargin = 0;
            layoutParams4.rightMargin = p.b(-9.0f);
            layoutParams3.addRule(13);
            layoutParams3.addRule(1, 2131363407);
            layoutParams2.addRule(13);
            layoutParams2.addRule(1, 2131363408);
            textView.setLayoutParams(layoutParams2);
            view2.setLayoutParams(layoutParams3);
            viewGroup.setLayoutParams(layoutParams4);
        }
        relativeLayout.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (this.h == null) {
            this.h = new RectF(0.25f, 0.3f, 0.75f, 0.7f);
        }
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        Rect rect2 = new Rect();
        q.e(rect, this.h, rect2);
        layoutParams5.width = rect2.width();
        layoutParams5.height = rect2.height();
        layoutParams5.leftMargin = rect2.left;
        layoutParams5.topMargin = rect2.top;
        view.setLayoutParams(layoutParams5);
        this.t = true;
        if (this.s == null) {
            this.s = new AnimatorSet();
            View view3 = this.j;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.6f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.6f, 1.0f);
            this.s.setDuration(1200L);
            this.s.setInterpolator(new LinearInterpolator());
            this.s.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            this.s.addListener(new f(this));
        }
        this.s.start();
    }

    public NewDotAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewDotAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new LinkedList();
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        this.d = 0L;
        this.e = -1;
        this.f = 0L;
        this.g = 1;
        this.h = new RectF(0.35f, 0.4f, 0.65f, 0.6f);
        this.q = 0L;
        this.r = 0;
        this.t = false;
        this.u = "对准物体识别更精准哦~";
        setWillNotDraw(false);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(-1426063361);
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(style);
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(context).inflate(2131559211, (ViewGroup) null);
        this.n = relativeLayout;
        TextView textView = (TextView) relativeLayout.findViewById(2131363410);
        this.i = textView;
        this.m = relativeLayout.findViewById(2131363408);
        this.l = (ViewGroup) relativeLayout.findViewById(2131363407);
        this.j = relativeLayout.findViewById(2131363406);
        this.k = relativeLayout.findViewById(2131363409);
        View view = new View(context);
        this.o = view;
        int i2 = w;
        addView(relativeLayout, -2, i2);
        addView(view, 0, 0);
        TextView textView2 = new TextView(context);
        this.p = textView2;
        addView(textView2, -1, x);
        relativeLayout.setVisibility(8);
        view.setVisibility(8);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(-1);
        int i3 = i2 / 2;
        textView.setPadding(i3, 0, i3, 0);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setBackgroundResource(2131231959);
        textView2.setVisibility(8);
        textView2.setLines(1);
        textView2.setText(this.u);
        textView2.setEllipsize(truncateAt);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setTextSize(1, 16.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        layoutParams.gravity = 17;
        textView2.setLayoutParams(layoutParams);
    }
}
