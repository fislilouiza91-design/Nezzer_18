package um0;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o extends LinearLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f70817m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteImageView f70818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f70819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f70820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f70821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GradientDrawable f70822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f70824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f70825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f70826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f70827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f70828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f70829l;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f70831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f70832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f70833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f70834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f70835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f70836g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Typeface f70837h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f70838i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f70839j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f70840k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f70841l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f70842m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f70843n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f70844o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final Drawable f70845p;

        public a(int i12, int i13, boolean z12, String str, int i14, int i15, float f12, Typeface typeface, boolean z13, int i16, int i17, int i18, int i19, int i22, boolean z14, Drawable drawable) {
            this.f70830a = i12;
            this.f70831b = i13;
            this.f70832c = z12;
            this.f70833d = str;
            this.f70834e = i14;
            this.f70835f = i15;
            this.f70836g = f12;
            this.f70837h = typeface;
            this.f70838i = z13;
            this.f70839j = i16;
            this.f70840k = i17;
            this.f70841l = i18;
            this.f70842m = i19;
            this.f70843n = i22;
            this.f70844o = z14;
            this.f70845p = drawable;
        }
    }

    public o(Context context) {
        super(context);
        this.f70823f = -986121;
        this.f70829l = 28.0f;
        setOrientation(0);
        setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f70822e = gradientDrawable;
        gradientDrawable.setColor(-986121);
        gradientDrawable.setCornerRadius(b(60.0f));
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.f70818a = remoteImageView;
        remoteImageView.setContentDescription("Coins");
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Drawable drawableB = ContextCompat.c.b(context, 2131231579);
        remoteImageView.setImageDrawable(drawableB);
        remoteImageView.setDefaultDrawable(drawableB);
        remoteImageView.setErrorDrawable(drawableB);
        int iB = b(24.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f70820c = frameLayout;
        frameLayout.addView(remoteImageView, new FrameLayout.LayoutParams(iB, iB, 17));
        View view = new View(context);
        this.f70821d = view;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-47289);
        view.setBackground(gradientDrawable2);
        view.setVisibility(8);
        int iB2 = b(6.0f);
        frameLayout.addView(view, new FrameLayout.LayoutParams(iB2, iB2, 8388661));
        addView(frameLayout, new LinearLayout.LayoutParams(iB, iB));
        TextView textView = new TextView(context);
        this.f70819b = textView;
        textView.setTextSize(12.0f);
        textView.setTextColor(-15132391);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setSingleLine(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = b(3.0f);
        textView.setVisibility(8);
        addView(textView, layoutParams);
        d(24.0f);
        setBackground(null);
        setPadding(0, 0, 0, 0);
        setMinimumWidth(0);
        setMinimumHeight(0);
    }

    public final void a() {
        String str = this.f70825h;
        if (str == null) {
            str = this.f70826i;
        }
        if (str == null || str.equals(this.f70824g)) {
            return;
        }
        try {
            this.f70818a.load(str);
            this.f70824g = str;
        } catch (Throwable unused) {
        }
    }

    public final int b(float f12) {
        return (int) ((f12 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void c(@Nullable String str) {
        TextView textView = this.f70819b;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            d(24.0f);
            setBackground(null);
            setPadding(0, 0, 0, 0);
            setMinimumWidth(0);
            setMinimumHeight(0);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        d(21.0f);
        setBackground(this.f70822e);
        setPadding(b(4.0f), 0, b(4.0f), 0);
        setMinimumWidth(b(59.0f));
        setMinimumHeight(Math.max(b(this.f70829l), b(21.0f)));
    }

    public final void d(float f12) {
        int iB = b(f12);
        FrameLayout frameLayout = this.f70820c;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.width != iB || layoutParams.height != iB) {
            layoutParams.width = iB;
            layoutParams.height = iB;
            frameLayout.setLayoutParams(layoutParams);
        }
        RemoteImageView remoteImageView = this.f70818a;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) remoteImageView.getLayoutParams();
        if (layoutParams2.width == iB && layoutParams2.height == iB) {
            return;
        }
        layoutParams2.width = iB;
        layoutParams2.height = iB;
        remoteImageView.setLayoutParams(layoutParams2);
    }

    public final void e(float f12) {
        if (f12 <= 0.0f || f12 == this.f70829l) {
            return;
        }
        this.f70829l = f12;
        if (this.f70819b.getVisibility() == 0) {
            setMinimumHeight(Math.max(b(this.f70829l), b(21.0f)));
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        int iMax = this.f70819b.getVisibility() == 0 ? Math.max(b(this.f70829l), b(21.0f)) : b(24.0f);
        if (getMeasuredHeight() != iMax) {
            setMeasuredDimension(getMeasuredWidth(), iMax);
        }
    }
}
