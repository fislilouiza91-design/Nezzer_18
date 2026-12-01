package com.alibaba.felin.core.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.app.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialBadgeTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9403f;

    public class a extends OvalShape {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f9404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9405b;

        public a(int i10, int i11) {
            Paint paint = new Paint();
            this.f9404a = paint;
            MaterialBadgeTextView.this.f9399b = i10;
            this.f9405b = i11;
            float f10 = i11 / 2;
            paint.setShader(new RadialGradient(f10, f10, MaterialBadgeTextView.this.f9399b, new int[]{1426063360, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public final void draw(Canvas canvas, Paint paint) {
            MaterialBadgeTextView materialBadgeTextView = MaterialBadgeTextView.this;
            float width = materialBadgeTextView.getWidth() / 2;
            float height = materialBadgeTextView.getHeight() / 2;
            int i10 = this.f9405b;
            canvas.drawCircle(width, height, materialBadgeTextView.f9399b + (i10 / 2), this.f9404a);
            canvas.drawCircle(width, height, i10 / 2, paint);
        }
    }

    public class b extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f9407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RectF f9408b;

        public b() {
            Paint paint = new Paint();
            this.f9407a = paint;
            paint.setAntiAlias(true);
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            RectF rectF = this.f9408b;
            float f10 = rectF.bottom;
            float f11 = (float) (((double) f10) * 0.4d);
            float f12 = rectF.right;
            if (f12 < f10) {
                f11 = (float) (((double) f12) * 0.4d);
            }
            if (canvas != null) {
                canvas.drawRoundRect(rectF, f11, f11, this.f9407a);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i10) {
            this.f9407a.setAlpha(i10);
        }

        @Override // android.graphics.drawable.Drawable
        public final void setBounds(int i10, int i11, int i12, int i13) {
            super.setBounds(i10, i11, i12, i13);
            RectF rectF = this.f9408b;
            MaterialBadgeTextView materialBadgeTextView = MaterialBadgeTextView.this;
            if (rectF == null) {
                this.f9408b = new RectF(materialBadgeTextView.f9402e + i10, materialBadgeTextView.f9399b + i11 + 4, i12 - materialBadgeTextView.f9402e, (i13 - materialBadgeTextView.f9399b) - 4);
            } else {
                rectF.set(materialBadgeTextView.f9402e + i10, materialBadgeTextView.f9399b + i11 + 4, i12 - materialBadgeTextView.f9402e, (i13 - materialBadgeTextView.f9399b) - 4);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
            this.f9407a.setColorFilter(colorFilter);
        }
    }

    public MaterialBadgeTextView(Context context) {
        this(context, null);
    }

    public static int a(Context context) {
        try {
            return (int) ((8.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) 8.5f;
        }
    }

    public final void b(int i10, int i11) {
        CharSequence text;
        int i12 = this.f9400c;
        int i13 = this.f9401d;
        if (i10 <= 0 || i11 <= 0 || (text = getText()) == null) {
            return;
        }
        if (text.length() == 1) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new a(this.f9399b, Math.max(i10, i11) - (this.f9399b * 2)));
            Paint paint = shapeDrawable.getPaint();
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            setLayerType(1, paint);
            shapeDrawable.getPaint().setShadowLayer(this.f9399b, i13, i12, 1426063360);
            shapeDrawable.getPaint().setColor(this.f9398a);
            setBackground(shapeDrawable);
            return;
        }
        if (text.length() > 1) {
            b bVar = new b();
            Paint paint2 = bVar.f9407a;
            WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
            setLayerType(1, paint2);
            paint2.setShadowLayer(this.f9399b, i13, i12, 1426063360);
            paint2.setColor(this.f9398a);
            setBackground(bVar);
        }
    }

    public void clearHighLightMode() {
        this.f9403f = false;
        setBadgeCount(0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        b(i10, i11);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        String strTrim = charSequence == null ? CodeInputView.EMPTY_TEXT : charSequence.toString().trim();
        if (!this.f9403f || CodeInputView.EMPTY_TEXT.equals(strTrim)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        setLayoutParams(layoutParams);
        this.f9403f = false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f9398a = i10;
        b(getWidth(), getHeight());
    }

    public void setBadgeCount(String str) {
        setBadgeCount(str, false);
    }

    public void setHighLightMode() {
        setHighLightMode(false);
    }

    public MaterialBadgeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setBadgeCount(String str, boolean z10) {
        int i10;
        try {
            i10 = Integer.parseInt(str);
        } catch (Exception unused) {
            i10 = -1;
        }
        if (i10 != -1) {
            setBadgeCount(i10, z10);
        }
    }

    public void setHighLightMode(boolean z10) {
        this.f9403f = true;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int iA = a(getContext());
        layoutParams.width = iA;
        layoutParams.height = iA;
        if (z10 && (layoutParams instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = a(getContext());
            layoutParams2.rightMargin = a(getContext());
        }
        setLayoutParams(layoutParams);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        setLayerType(1, paint);
        shapeDrawable.getPaint().setColor(this.f9398a);
        shapeDrawable.getPaint().setAntiAlias(true);
        setBackground(shapeDrawable);
        setText(CodeInputView.EMPTY_TEXT);
        setVisibility(0);
    }

    public MaterialBadgeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setGravity(17);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i11 = (int) (3.5f * f10);
        this.f9399b = i11;
        this.f9400c = (int) (1.75f * f10);
        this.f9401d = (int) (f10 * 0.0f);
        int i12 = i11 * 2;
        float textSize = getTextSize();
        int iAbs = (int) (Math.abs(textSize - (textSize / 4.0f)) / 2.0f);
        this.f9402e = iAbs;
        int i13 = iAbs + i12;
        setPadding(i13, i12, i13, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f2);
        this.f9398a = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.getColor(2, 0);
        typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.getInt(4, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setBadgeCount(int i10) {
        setBadgeCount(i10, true);
    }

    public void setBadgeCount(int i10, boolean z10) {
        if (i10 > 0 && i10 <= 99) {
            setText(String.valueOf(i10));
            setVisibility(0);
            return;
        }
        if (i10 > 99) {
            setText("99+");
            setVisibility(0);
        } else if (i10 <= 0) {
            setText(SplashScreen.track.spmD);
            if (z10) {
                setVisibility(8);
            } else {
                setVisibility(0);
            }
        }
    }
}
