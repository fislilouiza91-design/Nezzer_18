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
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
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

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Random f42116v = new Random(32234);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f42117w = p.b(37.5f);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f42118x = p.b(48.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f42119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f42120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f42121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f42122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f42124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f42126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f42127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f42128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f42129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewGroup f42130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f42131m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RelativeLayout f42132n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f42133o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f42134p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f42135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f42136r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public AnimatorSet f42137s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f42138t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f42139u;

    public static class a extends d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f42140i = p.b(5.0f);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f42141j = p.b(3.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f42142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f42143g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f42144h;

        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            int i12 = (int) (this.f42170e * 255.0f);
            int i13 = CommonSearchBar.STROKE_ALPHA_OPAQUE;
            if (i12 >= 127) {
                i12 = 255 - i12;
            }
            int i14 = i12 * 2;
            if (i14 < 0) {
                i13 = 0;
            } else if (i14 <= 255) {
                i13 = i14;
            }
            Paint dotPaint = this.f42166a.getDotPaint();
            dotPaint.setAlpha(i13);
            canvas.drawCircle(this.f42142f, this.f42143g, this.f42144h, dotPaint);
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f42145l = p.b(6.0f);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f42146m = p.b(3.0f);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f42147n = p.b(100.0f);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f42148o = p.b(25.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f42149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f42150g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f42151h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f42152i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f42153j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f42154k;

        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            float fC;
            if (this.f42154k) {
                Paint dotPaint = this.f42166a.getDotPaint();
                dotPaint.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
                float fD = (d() * this.f42151h) + this.f42149f;
                float fD2 = (d() * this.f42152i) + this.f42150g;
                long jA = a();
                if (jA < 300) {
                    fC = c(0L, 300L);
                } else {
                    fC = jA < 700 ? 1.0f : 1.0f - c(700L, 1000L);
                }
                canvas.drawCircle(fD, fD2, this.f42153j * fC, dotPaint);
            }
        }

        public final float d() {
            long jA = a();
            if (jA < 300) {
                return 0.0f;
            }
            if (jA < 700) {
                return ((float) (Math.cos(((double) (c(300L, 700L) + 1.0f)) * 3.141592653589793d) / 2.0d)) + 0.5f;
            }
            return 1.0f;
        }
    }

    public static class c extends d {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f42155m = p.b(6.0f);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f42156n = p.b(2.0f);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f42157o = p.b(100.0f);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f42158p = p.b(25.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f42159f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f42160g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f42161h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f42162i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f42163j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f42164k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f42165l;

        /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
        @Override // com.etao.feimagesearch.ui.NewDotAnimView.d
        public final void b(Canvas canvas) {
            float fC;
            float fC2;
            if (this.f42165l) {
                NewDotAnimView newDotAnimView = this.f42166a;
                Paint linePaint = newDotAnimView.getLinePaint();
                int i12 = this.f42159f;
                float f12 = i12;
                int i13 = this.f42161h;
                float f13 = i13 - i12;
                long j12 = 426;
                long j13 = 852;
                int iC = (int) (((a() < j12 ? 0.0f : c(j12, j13)) * f13) + f12);
                int i14 = this.f42160g;
                float f14 = i14;
                int i15 = this.f42162i;
                float f15 = i15 - i14;
                long j14 = 0;
                canvas.drawLine(iC, (int) (((a() < j12 ? 0.0f : c(j12, j13)) * f15) + f14), (int) (((a() < j12 ? c(j14, j12) : 1.0f) * f13) + f12), (int) (((a() < j12 ? c(j14, j12) : 1.0f) * f15) + f14), linePaint);
                Paint dotPaint = newDotAnimView.getDotPaint();
                dotPaint.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
                long j15 = 284;
                long j16 = 568;
                long jA = a();
                if (jA > j14 && jA < j15) {
                    fC = c(j14, j15);
                } else if (jA < j15 || jA > j16) {
                    fC = (jA <= j16 || jA >= j13) ? 0.0f : 1.0f - c(j16, j13);
                } else {
                    fC = 1.0f;
                }
                canvas.drawCircle(f12, f14, this.f42163j * fC, dotPaint);
                float f16 = i13;
                float f17 = i15;
                long j17 = SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_MIDDLE_TIER_ERROR;
                long j18 = 710;
                long j19 = 994;
                long jA2 = a();
                if (jA2 <= j17) {
                    fC2 = 0.0f;
                } else if (jA2 > j17 && jA2 < j12) {
                    fC2 = c(j17, j12);
                } else if (jA2 >= j12 && jA2 <= j18) {
                    fC2 = 1.0f;
                } else if (jA2 <= j18 || jA2 >= j19) {
                    fC2 = 0.0f;
                } else {
                    fC2 = 1.0f - c(j18, j19);
                }
                canvas.drawCircle(f16, f17, this.f42164k * fC2, dotPaint);
            }
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final NewDotAnimView f42166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f42167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f42168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f42169d = 300;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f42170e = 0.0f;

        public d(NewDotAnimView newDotAnimView, long j12) {
            this.f42166a = newDotAnimView;
            this.f42167b = j12;
            this.f42168c = j12;
        }

        public final long a() {
            return this.f42168c - this.f42167b;
        }

        public abstract void b(Canvas canvas);

        public final float c(long j12, long j13) {
            return (a() - j12) / (j13 - j12);
        }
    }

    public NewDotAnimView(Context context) {
        this(context, null);
    }

    private long getBatchTime() {
        if (this.f42125g == 1) {
            return 1400L;
        }
        return AEDetailVideoControllerView.ControllAutoHideDuration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Paint getDotPaint() {
        return this.f42120b;
    }

    private long getFireInterval() {
        return this.f42125g == 2 ? 16L : 100L;
    }

    private int getFireNumber() {
        return this.f42125g == 2 ? 8 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Paint getLinePaint() {
        return this.f42121c;
    }

    public static int randomInt(int i12, int i13) {
        return f42116v.nextInt(i13 - i12) + i12;
    }

    public int getMode() {
        return this.f42125g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iNextInt;
        super.onDraw(canvas);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = 0;
        if (this.f42122d == 0) {
            this.f42122d = jCurrentTimeMillis;
        }
        int i12 = this.f42125g;
        LinkedList linkedList = this.f42119a;
        if (i12 == 1 || i12 == 3) {
            long j13 = jCurrentTimeMillis - this.f42122d;
            if (j13 >= getBatchTime()) {
                this.f42122d = jCurrentTimeMillis;
                this.f42123e = -1;
            } else {
                j12 = j13;
            }
            int iMin = Math.min(getFireNumber() - 1, (int) (j12 / getFireInterval()));
            if (iMin != this.f42123e) {
                this.f42123e = iMin;
                int width = getWidth();
                int height = getHeight();
                a aVar = new a(this, jCurrentTimeMillis);
                aVar.f42169d = 1000L;
                aVar.f42142f = width > 0 ? f42116v.nextInt(width) : 0;
                int i13 = (height * 4) / 6;
                if (i13 > 0) {
                    iNextInt = f42116v.nextInt(i13) + (height / 6);
                } else {
                    iNextInt = 0;
                }
                aVar.f42143g = iNextInt;
                Random random = f42116v;
                int i14 = a.f42140i;
                int i15 = a.f42141j;
                aVar.f42144h = random.nextInt(i14 - i15) + i15;
                linkedList.add(aVar);
            }
        } else {
            float fHeight = this.f42126h.height() * this.f42126h.width();
            if (jCurrentTimeMillis - this.f42124f > ((fHeight * (((double) fHeight) > 0.8d ? 6.5f : 5.5f)) + 8.0f) * getFireInterval()) {
                this.f42124f = jCurrentTimeMillis;
                int width2 = getWidth();
                int height2 = getHeight();
                RectF rectF = this.f42126h;
                c cVar = new c(this, jCurrentTimeMillis);
                cVar.f42165l = true;
                cVar.f42169d = 1000L;
                float f12 = width2;
                int iNextInt2 = (int) ((rectF.left * f12) + f42116v.nextInt((int) (rectF.width() * f12)));
                cVar.f42159f = iNextInt2;
                float f13 = height2;
                int iNextInt3 = (int) ((rectF.top * f13) + f42116v.nextInt((int) (rectF.height() * f13)));
                cVar.f42160g = iNextInt3;
                int iRandomInt = randomInt(c.f42158p, c.f42157o);
                int iRandomInt2 = randomInt(-1, 2) * iRandomInt;
                int iRandomInt3 = randomInt(-1, 2) * iRandomInt;
                int i16 = iNextInt2 + iRandomInt2;
                cVar.f42161h = i16;
                int i17 = iNextInt3 + iRandomInt3;
                cVar.f42162i = i17;
                RectF rectF2 = new RectF();
                q.f(new RectF(0.0f, 0.0f, f12, f13), rectF, rectF2);
                if (!rectF2.contains(i16, i17)) {
                    cVar.f42165l = false;
                }
                int i18 = c.f42156n;
                int i19 = c.f42155m;
                cVar.f42163j = randomInt(i18, i19);
                cVar.f42164k = randomInt(i18, i19);
                linkedList.add(cVar);
                RectF rectF3 = this.f42126h;
                b bVar = new b(this, jCurrentTimeMillis);
                bVar.f42154k = true;
                bVar.f42169d = 1000L;
                int iNextInt4 = (int) ((rectF3.left * f12) + f42116v.nextInt((int) (rectF3.width() * f12)));
                bVar.f42149f = iNextInt4;
                int iNextInt5 = (int) ((rectF3.top * f13) + f42116v.nextInt((int) (rectF3.height() * f13)));
                bVar.f42150g = iNextInt5;
                int iRandomInt4 = randomInt(b.f42148o, b.f42147n);
                int iRandomInt5 = randomInt(-1, 2) * iRandomInt4;
                bVar.f42151h = iRandomInt5;
                int iRandomInt6 = randomInt(-1, 2) * iRandomInt4;
                bVar.f42152i = iRandomInt6;
                RectF rectF4 = new RectF();
                q.f(new RectF(0.0f, 0.0f, f12, f13), rectF3, rectF4);
                if (!rectF4.contains(iNextInt4 + iRandomInt5, iNextInt5 + iRandomInt6)) {
                    bVar.f42154k = false;
                }
                bVar.f42153j = randomInt(b.f42146m, b.f42145l);
                linkedList.add(bVar);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            float fA = dVar.a() / dVar.f42169d;
            dVar.f42170e = fA;
            dVar.f42168c = jCurrentTimeMillis;
            if (fA >= 1.0f) {
                it.remove();
            } else {
                dVar.b(canvas);
            }
        }
        TextView textView = this.f42134p;
        textView.setVisibility(4);
        int i22 = this.f42125g;
        TextView textView2 = this.f42127i;
        View view = this.f42133o;
        RelativeLayout relativeLayout = this.f42132n;
        if (i22 == 2 && this.f42136r != 255) {
            int i23 = (int) (((jCurrentTimeMillis - this.f42135q) / 600.0f) * 255.0f);
            this.f42136r = i23;
            if (i23 < 0) {
                this.f42136r = 0;
            }
            if (this.f42136r > 255) {
                this.f42136r = CommonSearchBar.STROKE_ALPHA_OPAQUE;
            }
            relativeLayout.setVisibility(0);
            view.setVisibility(0);
            textView2.setAlpha(this.f42136r / 255.0f);
            relativeLayout.setAlpha(this.f42136r / CommonSearchBar.STROKE_ALPHA_OPAQUE);
        } else if (i22 == 1 && this.f42136r != 0) {
            int i24 = 255 - ((int) (((jCurrentTimeMillis - this.f42135q) / 600.0f) * 255.0f));
            this.f42136r = i24;
            if (i24 < 0) {
                this.f42136r = 0;
                relativeLayout.setVisibility(4);
                view.setVisibility(4);
            }
            if (this.f42136r > 255) {
                this.f42136r = CommonSearchBar.STROKE_ALPHA_OPAQUE;
            }
            textView2.setAlpha(this.f42136r / 255.0f);
            relativeLayout.setAlpha(this.f42136r / 255.0f);
        } else if (i22 == 3) {
            relativeLayout.setVisibility(4);
            view.setVisibility(4);
            textView.setVisibility(0);
        }
        invalidate();
    }

    public void onParentDestroy() {
        AnimatorSet animatorSet = this.f42137s;
        if (animatorSet != null) {
            this.f42138t = false;
            animatorSet.end();
            this.f42137s = null;
        }
    }

    public void setHintText(String str) {
        this.f42139u = str;
        this.f42134p.setText(str);
    }

    public void setLabel(String str, boolean z12) {
        View view = this.f42129k;
        TextView textView = this.f42127i;
        if (z12) {
            textView.setBackgroundResource(2131231958);
            view.setBackgroundResource(2131231952);
        } else {
            textView.setBackgroundResource(2131231959);
            view.setBackgroundResource(2131231951);
        }
        textView.setText(str);
    }

    public void setOnLableClickedListener(View.OnClickListener onClickListener) {
        this.f42133o.setOnClickListener(onClickListener);
        this.f42127i.setOnClickListener(onClickListener);
    }

    public void setRegion(RectF rectF) {
        if (rectF != null) {
            this.f42126h.set(rectF);
        } else {
            this.f42126h.set(0.25f, 0.3f, 0.75f, 0.6f);
        }
    }

    public void switchMode(int i12) {
        this.f42125g = i12;
        this.f42135q = System.currentTimeMillis();
        this.f42124f = 0L;
        if (this.f42125g != 2) {
            AnimatorSet animatorSet = this.f42137s;
            if (animatorSet != null) {
                this.f42138t = false;
                animatorSet.end();
                return;
            }
            return;
        }
        this.f42136r = 0;
        this.f42122d = System.currentTimeMillis();
        this.f42123e = -1;
        TextView textView = this.f42127i;
        textView.setVisibility(0);
        View view = this.f42133o;
        view.setVisibility(0);
        textView.setAlpha(0.0f);
        Point point = new Point((int) (this.f42126h.centerX() * getWidth()), (int) (this.f42126h.centerY() * getHeight()));
        RelativeLayout relativeLayout = this.f42132n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.topMargin = point.y - (layoutParams.height / 2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, p.b(37.5f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(p.b(19.0f), p.b(1.0f));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        int i13 = point.x;
        int width = getWidth() / 2;
        ViewGroup viewGroup = this.f42130l;
        View view2 = this.f42131m;
        if (i13 > width) {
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
        if (this.f42126h == null) {
            this.f42126h = new RectF(0.25f, 0.3f, 0.75f, 0.7f);
        }
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        Rect rect2 = new Rect();
        q.e(rect, this.f42126h, rect2);
        layoutParams5.width = rect2.width();
        layoutParams5.height = rect2.height();
        layoutParams5.leftMargin = rect2.left;
        layoutParams5.topMargin = rect2.top;
        view.setLayoutParams(layoutParams5);
        this.f42138t = true;
        if (this.f42137s == null) {
            this.f42137s = new AnimatorSet();
            View view3 = this.f42128j;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.6f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.6f, 1.0f);
            this.f42137s.setDuration(1200L);
            this.f42137s.setInterpolator(new LinearInterpolator());
            this.f42137s.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            this.f42137s.addListener(new f(this));
        }
        this.f42137s.start();
    }

    public NewDotAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NewDotAnimView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f42119a = new LinkedList();
        Paint paint = new Paint();
        this.f42120b = paint;
        Paint paint2 = new Paint();
        this.f42121c = paint2;
        this.f42122d = 0L;
        this.f42123e = -1;
        this.f42124f = 0L;
        this.f42125g = 1;
        this.f42126h = new RectF(0.35f, 0.4f, 0.65f, 0.6f);
        this.f42135q = 0L;
        this.f42136r = 0;
        this.f42138t = false;
        this.f42139u = "对准物体识别更精准哦~";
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
        this.f42132n = relativeLayout;
        TextView textView = (TextView) relativeLayout.findViewById(2131363410);
        this.f42127i = textView;
        this.f42131m = relativeLayout.findViewById(2131363408);
        this.f42130l = (ViewGroup) relativeLayout.findViewById(2131363407);
        this.f42128j = relativeLayout.findViewById(2131363406);
        this.f42129k = relativeLayout.findViewById(2131363409);
        View view = new View(context);
        this.f42133o = view;
        int i13 = f42117w;
        addView(relativeLayout, -2, i13);
        addView(view, 0, 0);
        TextView textView2 = new TextView(context);
        this.f42134p = textView2;
        addView(textView2, -1, f42118x);
        relativeLayout.setVisibility(8);
        view.setVisibility(8);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(-1);
        int i14 = i13 / 2;
        textView.setPadding(i14, 0, i14, 0);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setBackgroundResource(2131231959);
        textView2.setVisibility(8);
        textView2.setLines(1);
        textView2.setText(this.f42139u);
        textView2.setEllipsize(truncateAt);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setTextSize(1, 16.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        layoutParams.gravity = 17;
        textView2.setLayoutParams(layoutParams);
    }
}
