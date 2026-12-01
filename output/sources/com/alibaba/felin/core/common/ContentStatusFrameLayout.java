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
import com.aliexpress.app.d;
import com.aliexpress.module.feedback.service.R;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ContentStatusFrameLayout extends FrameLayout {
    public static int DEFAULT_TEXT_COLOR = 8421504;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f11548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f11549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f11550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FrameLayout f11551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public FrameLayout f11552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f11553o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f11554p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Button f11555q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f11556r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f11557s;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f11558a;

        public a(int i12) {
            this.f11558a = i12;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ContentStatusFrameLayout contentStatusFrameLayout = ContentStatusFrameLayout.this;
            contentStatusFrameLayout.setVisibility(contentStatusFrameLayout.f11552n, this.f11558a, true);
        }
    }

    public ContentStatusFrameLayout(Context context) {
        super(context);
        this.f11539a = 2131559032;
        this.f11540b = 2131231710;
        this.f11541c = R.string.text_error;
        int i12 = DEFAULT_TEXT_COLOR;
        this.f11542d = i12;
        this.f11543e = 2131559031;
        this.f11544f = 2131231709;
        this.f11545g = R.string.text_empty;
        this.f11546h = i12;
        this.f11547i = 2131559033;
        this.f11548j = context;
        b(null);
    }

    public static int getColorWrapper(Context context, int i12) {
        return Build.VERSION.SDK_INT >= 23 ? context.getColor(i12) : context.getResources().getColor(i12);
    }

    private void setContent(int i12) {
        setVisibility(this.f11549k, i12, true);
    }

    private void setEmpty(int i12) {
        setVisibility(this.f11550l, i12, true);
    }

    private void setError(int i12) {
        setVisibility(this.f11551m, i12, true);
    }

    private void setProgress(int i12) {
        postDelayed(new a(i12), 150L);
    }

    public final void a() {
        this.f11550l.removeAllViewsInLayout();
        LayoutInflater.from(this.f11548j).inflate(this.f11543e, this.f11550l);
        if (this.f11543e == 2131559031) {
            this.f11556r = (TextView) this.f11550l.findViewById(2131366763);
            this.f11553o = (ImageView) this.f11550l.findViewById(2131364205);
            resetEmptyImage();
            resetEmptyText();
            resetEmptyTextColor();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i12, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.f11549k;
        if (frameLayout == null) {
            super.addView(view, i12, layoutParams);
        } else {
            frameLayout.addView(view, i12, layoutParams);
        }
    }

    public final void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f25038j0);
        try {
            this.f11539a = typedArrayObtainStyledAttributes.getResourceId(2, this.f11539a);
            this.f11541c = typedArrayObtainStyledAttributes.getResourceId(6, this.f11541c);
            this.f11542d = typedArrayObtainStyledAttributes.getResourceId(3, this.f11542d);
            this.f11540b = typedArrayObtainStyledAttributes.getResourceId(4, this.f11540b);
            this.f11543e = typedArrayObtainStyledAttributes.getResourceId(1, this.f11543e);
            this.f11545g = typedArrayObtainStyledAttributes.getResourceId(2, this.f11545g);
            this.f11546h = typedArrayObtainStyledAttributes.getResourceId(3, this.f11546h);
            this.f11544f = typedArrayObtainStyledAttributes.getResourceId(0, this.f11544f);
            this.f11547i = typedArrayObtainStyledAttributes.getResourceId(7, this.f11547i);
            typedArrayObtainStyledAttributes.recycle();
            Context context = this.f11548j;
            LayoutInflater.from(context).inflate(2131559030, this);
            this.f11549k = (FrameLayout) findViewById(2131362951);
            this.f11550l = (FrameLayout) findViewById(2131363245);
            this.f11551m = (FrameLayout) findViewById(2131363270);
            this.f11552n = (FrameLayout) findViewById(2131365562);
            a();
            this.f11551m.removeAllViewsInLayout();
            LayoutInflater.from(context).inflate(this.f11539a, this.f11551m);
            if (this.f11539a == 2131559032) {
                this.f11557s = (TextView) this.f11551m.findViewById(2131368047);
                this.f11554p = (ImageView) this.f11551m.findViewById(2131364211);
                this.f11555q = (Button) this.f11551m.findViewById(2131362414);
                resetErrorImage();
                resetErrorText();
                resetErrorTextColor();
            }
            this.f11552n.removeAllViewsInLayout();
            LayoutInflater.from(context).inflate(this.f11547i, this.f11552n);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void resetEmptyImage() {
        int i12 = this.f11544f;
        if (i12 == 2131231709 || this.f11543e != 2131559031) {
            return;
        }
        this.f11553o.setImageResource(i12);
    }

    public void resetEmptyText() {
        int i12 = this.f11545g;
        if (i12 == 2131891272 || this.f11543e != 2131559031) {
            return;
        }
        this.f11556r.setText(i12);
    }

    public void resetEmptyTextColor() {
        int i12 = this.f11546h;
        if (i12 == DEFAULT_TEXT_COLOR || this.f11543e != 2131559031) {
            return;
        }
        this.f11556r.setTextColor(getColorWrapper(this.f11548j, i12));
    }

    public void resetErrorImage() {
        int i12 = this.f11540b;
        if (i12 == 2131231710 || this.f11539a != 2131559032) {
            return;
        }
        this.f11554p.setImageResource(i12);
    }

    public void resetErrorText() {
        int i12 = this.f11541c;
        if (i12 == 2131891273 || this.f11539a != 2131559032) {
            return;
        }
        this.f11557s.setText(i12);
    }

    public void resetErrorTextColor() {
        if (this.f11542d == DEFAULT_TEXT_COLOR || this.f11539a != 2131559032) {
            return;
        }
        this.f11557s.setTextColor(getColorWrapper(this.f11548j, this.f11546h));
    }

    public void setEmptyLayout(int i12) {
        this.f11543e = i12;
        a();
    }

    public void setEmptyText(int i12) {
        this.f11545g = i12;
        resetEmptyText();
    }

    public void setEmptyTextColor(int i12) {
        this.f11546h = i12;
        resetEmptyTextColor();
    }

    public void setMode(int i12) {
        if (i12 == 0) {
            setProgress(0);
            setEmpty(8);
            setError(8);
            setContent(8);
            return;
        }
        if (i12 == 1) {
            setProgress(8);
            setEmpty(0);
            setError(8);
            setContent(8);
            return;
        }
        if (i12 == 2) {
            setProgress(8);
            setEmpty(8);
            setError(0);
            setContent(8);
            return;
        }
        if (i12 != 3) {
            return;
        }
        setProgress(8);
        setEmpty(8);
        setError(8);
        setContent(0);
    }

    public void setTryAgainButtonListenerOnErrorMode(View.OnClickListener onClickListener) {
        Button button = this.f11555q;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    public void setVisibility(View view, int i12, boolean z12) {
        if (view == null || view.getVisibility() == i12) {
            return;
        }
        if (i12 == 0) {
            if (z12) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(350L);
                view.startAnimation(alphaAnimation);
            }
            view.setVisibility(0);
            return;
        }
        if (i12 == 8) {
            if (z12) {
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setDuration(350L);
                view.startAnimation(alphaAnimation2);
            }
            view.setVisibility(8);
        }
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11539a = 2131559032;
        this.f11540b = 2131231710;
        this.f11541c = R.string.text_error;
        int i12 = DEFAULT_TEXT_COLOR;
        this.f11542d = i12;
        this.f11543e = 2131559031;
        this.f11544f = 2131231709;
        this.f11545g = R.string.text_empty;
        this.f11546h = i12;
        this.f11547i = 2131559033;
        this.f11548j = context;
        b(attributeSet);
    }

    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11539a = 2131559032;
        this.f11540b = 2131231710;
        this.f11541c = R.string.text_error;
        int i13 = DEFAULT_TEXT_COLOR;
        this.f11542d = i13;
        this.f11543e = 2131559031;
        this.f11544f = 2131231709;
        this.f11545g = R.string.text_empty;
        this.f11546h = i13;
        this.f11547i = 2131559033;
        this.f11548j = context;
        b(attributeSet);
    }

    @TargetApi(21)
    public ContentStatusFrameLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f11539a = 2131559032;
        this.f11540b = 2131231710;
        this.f11541c = R.string.text_error;
        int i14 = DEFAULT_TEXT_COLOR;
        this.f11542d = i14;
        this.f11543e = 2131559031;
        this.f11544f = 2131231709;
        this.f11545g = R.string.text_empty;
        this.f11546h = i14;
        this.f11547i = 2131559033;
        this.f11548j = context;
        b(attributeSet);
    }
}
