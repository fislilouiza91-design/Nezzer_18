package com.alibaba.felin.core.common;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ContentStatusFrameLayout extends FrameLayout {
    public static int DEFAULT_TEXT_COLOR = 8421504;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f9439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f9440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f9441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FrameLayout f9442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FrameLayout f9443n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f9444o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f9445p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Button f9446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f9447r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f9448s;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f9449a;

        public a(int i10) {
            this.f9449a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ContentStatusFrameLayout contentStatusFrameLayout = ContentStatusFrameLayout.this;
            contentStatusFrameLayout.setVisibility(contentStatusFrameLayout.f9443n, this.f9449a, true);
        }
    }

    public ContentStatusFrameLayout(Context context) {
        super(context);
        this.f9430a = 2131559032;
        this.f9431b = 2131231710;
        this.f9432c = 2131891273;
        int i10 = DEFAULT_TEXT_COLOR;
        this.f9433d = i10;
        this.f9434e = 2131559031;
        this.f9435f = 2131231709;
        this.f9436g = 2131891272;
        this.f9437h = i10;
        this.f9438i = 2131559033;
        this.f9439j = context;
        b(null);
    }

    public static int getColorWrapper(Context context, int i10) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i10) : context.getResources().getColor(i10);
    }

    private void setContent(int i10) {
        setVisibility(this.f9440k, i10, true);
    }

    private void setEmpty(int i10) {
        setVisibility(this.f9441l, i10, true);
    }

    private void setError(int i10) {
        setVisibility(this.f9442m, i10, true);
    }

    private void setProgress(int i10) {
        postDelayed(new a(i10), 150L);
    }

    public final void a() {
        this.f9441l.removeAllViewsInLayout();
        LayoutInflater.from(this.f9439j).inflate(this.f9434e, this.f9441l);
        if (this.f9434e == 2131559031) {
            this.f9447r = (TextView) this.f9441l.findViewById(2131366763);
            this.f9444o = (ImageView) this.f9441l.findViewById(2131364205);
            resetEmptyImage();
            resetEmptyText();
            resetEmptyTextColor();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f9440k;
        if (frameLayout == null) {
            super.addView(view, i10, layoutParams);
        } else {
            frameLayout.addView(view, i10, layoutParams);
        }
    }

    public final void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.j0);
        try {
            this.f9430a = typedArrayObtainStyledAttributes.getResourceId(2, this.f9430a);
            this.f9432c = typedArrayObtainStyledAttributes.getResourceId(6, this.f9432c);
            this.f9433d = typedArrayObtainStyledAttributes.getResourceId(3, this.f9433d);
            this.f9431b = typedArrayObtainStyledAttributes.getResourceId(4, this.f9431b);
            this.f9434e = typedArrayObtainStyledAttributes.getResourceId(1, this.f9434e);
            this.f9436g = typedArrayObtainStyledAttributes.getResourceId(2, this.f9436g);
            this.f9437h = typedArrayObtainStyledAttributes.getResourceId(3, this.f9437h);
            this.f9435f = typedArrayObtainStyledAttributes.getResourceId(0, this.f9435f);
            this.f9438i = typedArrayObtainStyledAttributes.getResourceId(7, this.f9438i);
            typedArrayObtainStyledAttributes.recycle();
            Context context = this.f9439j;
            LayoutInflater.from(context).inflate(2131559030, this);
            this.f9440k = (FrameLayout) findViewById(2131362951);
            this.f9441l = (FrameLayout) findViewById(2131363245);
            this.f9442m = (FrameLayout) findViewById(2131363270);
            this.f9443n = (FrameLayout) findViewById(2131365562);
            a();
            this.f9442m.removeAllViewsInLayout();
            LayoutInflater.from(context).inflate(this.f9430a, this.f9442m);
            if (this.f9430a == 2131559032) {
                this.f9448s = (TextView) this.f9442m.findViewById(2131368047);
                this.f9445p = (ImageView) this.f9442m.findViewById(2131364211);
                this.f9446q = (Button) this.f9442m.findViewById(2131362414);
                resetErrorImage();
                resetErrorText();
                resetErrorTextColor();
            }
            this.f9443n.removeAllViewsInLayout();
            LayoutInflater.from(context).inflate(this.f9438i, this.f9443n);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void resetEmptyImage() {
        int i10 = this.f9435f;
        if (i10 == 2131231709 || this.f9434e != 2131559031) {
            return;
        }
        this.f9444o.setImageResource(i10);
    }

    public void resetEmptyText() {
        int i10 = this.f9436g;
        if (i10 == 2131891272 || this.f9434e != 2131559031) {
            return;
        }
        this.f9447r.setText(i10);
    }

    public void resetEmptyTextColor() {
        int i10 = this.f9437h;
        if (i10 == DEFAULT_TEXT_COLOR || this.f9434e != 2131559031) {
            return;
        }
        this.f9447r.setTextColor(getColorWrapper(this.f9439j, i10));
    }

    public void resetErrorImage() {
        int i10 = this.f9431b;
        if (i10 == 2131231710 || this.f9430a != 2131559032) {
            return;
        }
        this.f9445p.setImageResource(i10);
    }

    public void resetErrorText() {
        int i10 = this.f9432c;
        if (i10 == 2131891273 || this.f9430a != 2131559032) {
            return;
        }
        this.f9448s.setText(i10);
    }

    public void resetErrorTextColor() {
        if (this.f9433d == DEFAULT_TEXT_COLOR || this.f9430a != 2131559032) {
            return;
        }
        this.f9448s.setTextColor(getColorWrapper(this.f9439j, this.f9437h));
    }

    public void setEmptyLayout(int i10) {
        this.f9434e = i10;
        a();
    }

    public void setEmptyText(int i10) {
        this.f9436g = i10;
        resetEmptyText();
    }

    public void setEmptyTextColor(int i10) {
        this.f9437h = i10;
        resetEmptyTextColor();
    }

    public void setMode(int i10) {
        if (i10 == 0) {
            setProgress(0);
            setEmpty(8);
            setError(8);
            setContent(8);
            return;
        }
        if (i10 == 1) {
            setProgress(8);
            setEmpty(0);
            setError(8);
            setContent(8);
            return;
        }
        if (i10 == 2) {
            setProgress(8);
            setEmpty(8);
            setError(0);
            setContent(8);
            return;
        }
        if (i10 != 3) {
            return;
        }
        setProgress(8);
        setEmpty(8);
        setError(8);
        setContent(0);
    }

    public void setTryAgainButtonListenerOnErrorMode(View.OnClickListener onClickListener) {
        Button button = this.f9446q;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void setVisibility(View view, int i10, boolean z10) {
        if (view == null || view.getVisibility() == i10) {
            return;
        }
        if (i10 == 0) {
            if (z10) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(350L);
                view.startAnimation(alphaAnimation);
            }
            view.setVisibility(0);
            return;
        }
        if (i10 == 8) {
            if (z10) {
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setDuration(350L);
                view.startAnimation(alphaAnimation2);
            }
            view.setVisibility(8);
        }
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9430a = 2131559032;
        this.f9431b = 2131231710;
        this.f9432c = 2131891273;
        int i10 = DEFAULT_TEXT_COLOR;
        this.f9433d = i10;
        this.f9434e = 2131559031;
        this.f9435f = 2131231709;
        this.f9436g = 2131891272;
        this.f9437h = i10;
        this.f9438i = 2131559033;
        this.f9439j = context;
        b(attributeSet);
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9430a = 2131559032;
        this.f9431b = 2131231710;
        this.f9432c = 2131891273;
        int i11 = DEFAULT_TEXT_COLOR;
        this.f9433d = i11;
        this.f9434e = 2131559031;
        this.f9435f = 2131231709;
        this.f9436g = 2131891272;
        this.f9437h = i11;
        this.f9438i = 2131559033;
        this.f9439j = context;
        b(attributeSet);
    }

    @TargetApi(JSONToken.SET)
    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f9430a = 2131559032;
        this.f9431b = 2131231710;
        this.f9432c = 2131891273;
        int i12 = DEFAULT_TEXT_COLOR;
        this.f9433d = i12;
        this.f9434e = 2131559031;
        this.f9435f = 2131231709;
        this.f9436g = 2131891272;
        this.f9437h = i12;
        this.f9438i = 2131559033;
        this.f9439j = context;
        b(attributeSet);
    }
}
