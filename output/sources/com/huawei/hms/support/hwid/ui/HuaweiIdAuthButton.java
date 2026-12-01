package com.huawei.hms.support.hwid.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HuaweiIdAuthButton extends RelativeLayout {
    public static final int COLOR_POLICY_BLACK = 3;
    public static final int COLOR_POLICY_GRAY = 4;
    public static final int COLOR_POLICY_RED = 0;
    public static final int COLOR_POLICY_WHITE = 1;
    public static final int COLOR_POLICY_WHITE_WITH_BORDER = 2;
    public static final int CORNER_RADIUS_LARGE = -1;
    public static final int CORNER_RADIUS_MEDIUM = -2;
    public static final int CORNER_RADIUS_SMALL = -3;
    public static final int THEME_FULL_TITLE = 1;
    public static final int THEME_NO_TITLE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PorterDuffColorFilter f47659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuffColorFilter f47660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final PorterDuffColorFilter f47661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f47662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f47663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f47664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GradientDrawable f47665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Button f47666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f47667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private LinearLayout f47668j;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        f47659a = new PorterDuffColorFilter(218103808, mode);
        f47660b = new PorterDuffColorFilter(436207616, mode);
        f47661c = new PorterDuffColorFilter(872415231, mode);
    }

    public HuaweiIdAuthButton(Context context) {
        super(context);
        a((AttributeSet) null);
    }

    private void a(AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = (GradientDrawable) getResources().getDrawable(2131232149);
        this.f47665g = gradientDrawable;
        setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f47668j = linearLayout;
        int i12 = 0;
        linearLayout.setOrientation(0);
        this.f47668j.setGravity(17);
        b();
        a();
        addView(this.f47668j);
        int iA = a(8.0f);
        int i13 = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.E1);
            int i14 = typedArrayObtainStyledAttributes.getInt(0, 1);
            i12 = typedArrayObtainStyledAttributes.getInt(1, 0);
            int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(2, a(8.0f));
            typedArrayObtainStyledAttributes.recycle();
            i13 = i14;
            iA = layoutDimension;
        }
        setLayoutParams(generateDefaultLayoutParams());
        setUIMode(i13, i12, iA);
    }

    private void b() {
        if (this.f47666h == null) {
            this.f47666h = new Button(getContext());
        }
        this.f47666h.setStateListAnimator(null);
        this.f47666h.setBackground(null);
        int intrinsicWidth = a(2131232154).getIntrinsicWidth();
        int iA = a(8.0f);
        this.f47666h.setCompoundDrawablePadding(iA);
        a(intrinsicWidth, iA);
        this.f47666h.setLayoutParams(new ViewGroup.LayoutParams(-2, a(36.0f)));
        this.f47668j.addView(this.f47666h);
    }

    private void setBackgroundCornerRadius(int i12) {
        this.f47665g.mutate();
        this.f47665g.setCornerRadius(i12);
    }

    private void setBackgroundDrawableColor(int i12) {
        this.f47665g.mutate();
        this.f47665g.setColor(getResources().getColor(i12));
    }

    public int getColorPolicy() {
        return this.f47663e;
    }

    public int getCornerRadius() {
        return this.f47664f;
    }

    public int getTheme() {
        return this.f47662d;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GradientDrawable gradientDrawable;
        if (motionEvent.getAction() == 0) {
            if (this.f47665g != null && isEnabled()) {
                int i12 = this.f47663e;
                if (i12 == 0) {
                    this.f47665g.setColorFilter(f47660b);
                } else if (i12 == 1 || i12 == 2) {
                    this.f47665g.setColorFilter(f47659a);
                } else if (i12 == 3) {
                    this.f47665g.setColorFilter(f47661c);
                } else if (i12 == 4) {
                    this.f47665g.setColorFilter(f47659a);
                }
            }
        } else if (1 == motionEvent.getAction() && (gradientDrawable = this.f47665g) != null) {
            gradientDrawable.clearColorFilter();
        }
        if (hasOnClickListeners()) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setColorPolicy(int i12) {
        if (i12 == 0) {
            a(i12, 2131100380, 2131100382, 2131232154);
            this.f47667i.setImageDrawable(getResources().getDrawable(2131232153));
            return;
        }
        if (i12 == 1) {
            a(i12, 2131100383, 2131100381, 2131232150);
            this.f47667i.setImageDrawable(getResources().getDrawable(2131232152));
            return;
        }
        if (i12 == 2) {
            a(i12, 2131100383, 2131100381, 2131232150);
            if (this.f47662d == 1) {
                b(a(1.0f), getResources().getColor(2131100378));
                return;
            }
            return;
        }
        if (i12 == 3) {
            a(i12, 2131100377, 2131100382, 2131232154);
            this.f47667i.setImageDrawable(getResources().getDrawable(2131232153));
        } else {
            if (i12 != 4) {
                return;
            }
            a(i12, 2131100379, 2131100381, 2131232150);
        }
    }

    public void setCornerRadius(int i12) {
        if (i12 == -3) {
            i12 = a(3.0f);
        } else if (i12 == -2) {
            i12 = a(8.0f);
        } else if (i12 == -1) {
            i12 = a(24.0f);
        }
        if (i12 < 0) {
            return;
        }
        this.f47664f = i12;
        setBackgroundCornerRadius(i12);
    }

    @Override // android.view.View
    public void setEnabled(boolean z12) {
        super.setEnabled(z12);
        if (z12) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.38f);
        }
    }

    public void setTheme(int i12) {
        if (i12 == 0) {
            this.f47662d = i12;
            this.f47667i.setVisibility(0);
            this.f47666h.setVisibility(8);
            setMinimumWidth(a(48.0f));
            setMinimumHeight(a(48.0f));
            this.f47668j.setMinimumWidth(a(48.0f));
            this.f47668j.setMinimumHeight(a(48.0f));
            return;
        }
        if (i12 != 1) {
            return;
        }
        this.f47662d = i12;
        this.f47667i.setVisibility(8);
        this.f47666h.setVisibility(0);
        setMinimumWidth(a(200.0f));
        setMinimumHeight(a(36.0f));
        this.f47668j.setMinimumWidth(a(200.0f));
        this.f47668j.setMinimumHeight(a(36.0f));
    }

    public void setUIMode(int i12, int i13, int i14) {
        setTheme(i12);
        setColorPolicy(i13);
        setCornerRadius(i14);
    }

    public HuaweiIdAuthButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public HuaweiIdAuthButton(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(attributeSet);
    }

    private void b(int i12, int i13) {
        this.f47665g.mutate();
        this.f47665g.setStroke(i12, i13);
    }

    private void a() {
        if (this.f47667i == null) {
            this.f47667i = new ImageView(getContext());
        }
        this.f47667i.setImageDrawable(getResources().getDrawable(2131232152));
        setBackgroundDrawableColor(2131100383);
        this.f47668j.addView(this.f47667i);
    }

    private void a(int i12, int i13) {
        this.f47666h.setTextSize(16.0f);
        this.f47666h.setText(getResources().getText(2131888221));
        this.f47666h.setSingleLine();
        int i14 = getResources().getDisplayMetrics().widthPixels;
        int iA = a(16.0f);
        int i15 = iA + iA;
        int i16 = i14 - i15;
        this.f47666h.setMaxWidth(i16);
        float fMeasureText = this.f47666h.getPaint().measureText(this.f47666h.getText().toString());
        while (((int) fMeasureText) + i12 + i13 + i15 > i16 && this.f47666h.getTextSize() > a(9.0f)) {
            Button button = this.f47666h;
            button.setTextSize(0, button.getTextSize() - 1.0f);
            fMeasureText = this.f47666h.getPaint().measureText(this.f47666h.getText().toString());
        }
        this.f47666h.setEllipsize(TextUtils.TruncateAt.END);
        this.f47666h.setPadding(iA, 0, iA, 0);
    }

    private Drawable a(int i12) {
        Drawable drawable = getResources().getDrawable(i12);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f47666h.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        return drawable;
    }

    private void a(int i12, int i13, int i14, int i15) {
        this.f47663e = i12;
        if (this.f47662d != 1 && i12 != 0 && i12 != 3 && i12 != 1) {
            setBackgroundDrawableColor(2131100383);
            this.f47667i.setImageDrawable(getResources().getDrawable(2131232152));
        } else {
            setBackgroundDrawableColor(i13);
        }
        b(0, 0);
        this.f47666h.setTextColor(getResources().getColor(i14));
        a(i15);
    }

    private int a(float f12) {
        return (int) ((f12 * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
