package um0;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u extends FrameLayout {
    public static final PathInterpolator I = new PathInterpolator(0.36f, 0.0f, 0.63f, 1.0f);
    public ValueAnimator A;
    public q B;
    public final com.airbnb.lottie.p<com.airbnb.lottie.d> C;
    public final com.airbnb.lottie.p<com.airbnb.lottie.d> D;
    public final r E;
    public final s F;
    public com.aliexpress.sky.user.ui.fragments.cpf.a G;
    public com.aliexpress.adc.adapter.prerender.i H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.a f70855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f70856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f70857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f70858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LottieDrawable f70859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f70860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LottieDrawable f70861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f70862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f70863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f70864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f70865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f70866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f70867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f70868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f70869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f70870p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f70871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f70872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f70873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f70874t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f70875u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f70876v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f70877w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f70878x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f70879y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f70880z;

    /* JADX WARN: Type inference failed for: r15v0, types: [com.airbnb.lottie.k, um0.r] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.airbnb.lottie.k, um0.s] */
    public u(Activity activity, o.a aVar, long j12, long j13, long j14) {
        super(activity);
        this.f70870p = 1870;
        this.f70855a = aVar;
        this.f70866l = j12;
        this.f70867m = j13;
        this.f70868n = j12;
        this.f70869o = j12;
        int i12 = aVar.f70830a;
        this.f70873s = i12;
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setClipChildren(false);
        setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f70856b = frameLayout;
        frameLayout.setClipChildren(true);
        int i13 = aVar.f70831b;
        boolean z12 = aVar.f70832c;
        if (z12) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(aVar.f70834e);
            gradientDrawable.setCornerRadius(i13 / 2.0f);
            frameLayout.setBackground(gradientDrawable);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(i12, i13));
        int i14 = aVar.f70841l;
        int iMax = Math.max(0, (i13 - i14) / 2);
        ImageView imageView = new ImageView(activity);
        this.f70857c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageDrawable(aVar.f70845p);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i14, i14);
        int i15 = aVar.f70839j;
        layoutParams.leftMargin = i15;
        layoutParams.topMargin = iMax;
        frameLayout.addView(imageView, layoutParams);
        LottieDrawable lottieDrawable = new LottieDrawable();
        this.f70859e = lottieDrawable;
        ImageView imageView2 = new ImageView(activity);
        this.f70858d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(lottieDrawable);
        imageView2.setVisibility(4);
        ?? r15 = new com.airbnb.lottie.k() { // from class: um0.r
            @Override // com.airbnb.lottie.k
            public final void onResult(Object obj) {
                com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) obj;
                u uVar = this.f70852a;
                if (uVar.f70880z) {
                    return;
                }
                LottieDrawable lottieDrawable2 = uVar.f70859e;
                lottieDrawable2.l(dVar);
                uVar.f70878x = true;
                uVar.f70858d.setVisibility(0);
                uVar.f70857c.setVisibility(4);
                if (uVar.f70878x) {
                    lottieDrawable2.setProgress(u.c(uVar.f70875u, 0.0f, 1370.0f));
                }
                uVar.e(uVar.f70875u);
            }
        };
        this.E = r15;
        com.airbnb.lottie.p<com.airbnb.lottie.d> pVarE = com.airbnb.lottie.e.e(activity, "https://ae-pic-a1.aliexpress-media.com/kf/Sff7839c8b90c45ad9ace8f561deb6c41R.json");
        this.C = pVarE;
        pVarE.c(r15);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i14, i14);
        layoutParams2.leftMargin = i15;
        layoutParams2.topMargin = iMax;
        frameLayout.addView(imageView2, layoutParams2);
        if (aVar.f70844o) {
            View view = new View(activity);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-47289);
            view.setBackground(gradientDrawable2);
            int i16 = aVar.f70843n;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i16, i16);
            layoutParams3.leftMargin = (i15 + i14) - i16;
            layoutParams3.topMargin = iMax;
            frameLayout.addView(view, layoutParams3);
        }
        int i17 = i15 + i14 + aVar.f70842m;
        this.f70865k = i17;
        TextView textViewA = a();
        this.f70862h = textViewA;
        textViewA.setText(aVar.f70833d);
        textViewA.setVisibility(z12 ? 0 : 8);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams4.leftMargin = i17;
        frameLayout.addView(textViewA, layoutParams4);
        TextView textViewA2 = a();
        this.f70863i = textViewA2;
        textViewA2.setText(String.valueOf(j12));
        textViewA2.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams5.leftMargin = i17;
        frameLayout.addView(textViewA2, layoutParams5);
        LottieDrawable lottieDrawable2 = new LottieDrawable();
        this.f70861g = lottieDrawable2;
        ImageView imageView3 = new ImageView(activity);
        this.f70860f = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageDrawable(lottieDrawable2);
        imageView3.setVisibility(4);
        ?? r6 = new com.airbnb.lottie.k() { // from class: um0.s
            @Override // com.airbnb.lottie.k
            public final void onResult(Object obj) {
                com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) obj;
                u uVar = this.f70853a;
                if (uVar.f70880z) {
                    return;
                }
                uVar.f70861g.l(dVar);
                uVar.f70879y = true;
                if (uVar.f70878x) {
                    uVar.f70859e.setProgress(u.c(uVar.f70875u, 0.0f, 1370.0f));
                }
                uVar.e(uVar.f70875u);
            }
        };
        this.F = r6;
        com.airbnb.lottie.p<com.airbnb.lottie.d> pVarE2 = com.airbnb.lottie.e.e(activity, "https://ae-pic-a1.aliexpress-media.com/kf/Sdf7dd22015f94b4bac2e08b88cac97ba9.json");
        this.D = pVarE2;
        pVarE2.c(r6);
        addView(imageView3, new FrameLayout.LayoutParams(b(36.0f), b(24.0f)));
        TextView textViewA3 = a();
        this.f70864j = textViewA3;
        textViewA3.setTextColor(-47289);
        textViewA3.setText("+" + j14);
        textViewA3.setAlpha(0.0f);
        addView(textViewA3, new FrameLayout.LayoutParams(-2, -2));
        f();
    }

    public static float c(float f12, float f13, float f14) {
        if (f12 <= f13) {
            return 0.0f;
        }
        if (f12 >= f14) {
            return 1.0f;
        }
        return (f12 - f13) / (f14 - f13);
    }

    public final TextView a() {
        TextView textView = new TextView(getContext());
        o.a aVar = this.f70855a;
        textView.setTextColor(aVar.f70835f);
        textView.setTextSize(0, aVar.f70836g);
        textView.setTypeface(aVar.f70837h);
        textView.setIncludeFontPadding(aVar.f70838i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        return textView;
    }

    public final int b(float f12) {
        return (int) ((f12 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void d(int i12) {
        long jRound;
        float f12 = i12;
        float fC = c(f12, 0.0f, 1370.0f);
        if (this.f70878x) {
            this.f70859e.setProgress(fC);
        } else {
            this.f70857c.setRotation(fC * 360.0f);
        }
        e(i12);
        PathInterpolator pathInterpolator = I;
        float interpolation = pathInterpolator.getInterpolation(c(f12, 1270.0f, 1770.0f));
        float interpolation2 = pathInterpolator.getInterpolation(c(f12, 3270.0f, 3700.0f));
        int i13 = this.f70873s;
        int iRound = Math.round(((this.f70874t - i13) * interpolation) + i13);
        FrameLayout frameLayout = this.f70856b;
        if (i12 >= 3270) {
            int i14 = this.f70874t;
            iRound = Math.round(i14 - ((i14 - i13) * interpolation2));
            frameLayout.setAlpha(1.0f - interpolation2);
        } else {
            frameLayout.setAlpha(1.0f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.width != iRound) {
            layoutParams.width = iRound;
            frameLayout.setLayoutParams(layoutParams);
        }
        float interpolation3 = pathInterpolator.getInterpolation(c(f12, 1270.0f, 1770.0f));
        this.f70862h.setAlpha(1.0f - interpolation3);
        TextView textView = this.f70863i;
        textView.setAlpha(interpolation3);
        if (i12 < 1870) {
            jRound = this.f70866l;
        } else if (i12 < 2670) {
            float interpolation4 = pathInterpolator.getInterpolation(c(f12, this.f70870p, 2670.0f));
            double d12 = this.f70868n;
            double d13 = ((this.f70867m - d12) * ((double) interpolation4)) + d12;
            if (d13 >= 9.223372036854776E18d) {
                jRound = Long.MAX_VALUE;
            } else {
                jRound = d13 <= -9.223372036854776E18d ? Long.MIN_VALUE : Math.round(d13);
            }
        } else {
            jRound = this.f70867m;
        }
        this.f70869o = jRound;
        if (!this.f70877w || this.f70876v != jRound) {
            this.f70876v = jRound;
            this.f70877w = true;
            textView.setText(String.valueOf(jRound));
        }
        TextView textView2 = this.f70864j;
        if (i12 < 1870 || i12 > 3270) {
            textView2.setAlpha(0.0f);
            textView2.setTranslationY(0.0f);
        } else {
            float fC2 = c(f12, 1870.0f, 3270.0f);
            float interpolation5 = pathInterpolator.getInterpolation(fC2);
            textView2.setAlpha(fC2 <= 0.6f ? 1.0f : 1.0f - c(fC2, 0.6f, 1.0f));
            textView2.setTranslationY((-b(7.0f)) * interpolation5);
        }
    }

    public final void e(int i12) {
        boolean z12 = i12 >= 330 && i12 <= 1300 && this.f70879y;
        int i13 = z12 ? 0 : 4;
        ImageView imageView = this.f70860f;
        imageView.setVisibility(i13);
        if (z12) {
            imageView.setAlpha(1.0f);
            this.f70861g.setProgress(I.getInterpolation(c(i12, 330.0f, 1300.0f)));
        }
    }

    public final void f() {
        TextView textView = this.f70863i;
        int iCeil = (int) Math.ceil(Math.max(textView.getPaint().measureText(String.valueOf(this.f70866l)), textView.getPaint().measureText(String.valueOf(this.f70867m))));
        int i12 = this.f70865k;
        o.a aVar = this.f70855a;
        this.f70874t = Math.max(this.f70873s, Math.min(iCeil + i12 + aVar.f70840k, getWidth() > 0 ? getWidth() - this.f70871q : Integer.MAX_VALUE));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        TextView textView2 = this.f70864j;
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        layoutParams.leftMargin = Math.max(i12, (this.f70874t - aVar.f70840k) - textView2.getMeasuredWidth()) + this.f70871q;
        layoutParams.topMargin = Math.max(0, ((aVar.f70831b - textView2.getMeasuredHeight()) / 2) + this.f70872r);
        textView2.setLayoutParams(layoutParams);
    }
}
