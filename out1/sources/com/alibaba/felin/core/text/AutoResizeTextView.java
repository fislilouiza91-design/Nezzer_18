package com.alibaba.felin.core.text;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoResizeTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f10201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f10202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextPaint f10210j;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f10211a = new RectF();

        public a() {
        }
    }

    public AutoResizeTextView(Context context) {
        this(context, null, R.attr.textViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0129  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f A[EDGE_INSN: B:53:0x012f->B:47:0x012f BREAK  A[LOOP:0: B:9:0x0047->B:46:0x012c], SYNTHETIC] */
    public final void a() {
        byte b10;
        if (this.f10209i) {
            int i10 = (int) this.f10206f;
            int measuredHeight = (getMeasuredHeight() - getCompoundPaddingBottom()) - getCompoundPaddingTop();
            int measuredWidth = (getMeasuredWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            this.f10207g = measuredWidth;
            if (measuredWidth <= 0) {
                return;
            }
            this.f10210j = new TextPaint(getPaint());
            RectF rectF = this.f10201a;
            rectF.right = this.f10207g;
            rectF.bottom = measuredHeight;
            int i11 = 1;
            int i12 = ((int) this.f10203c) - 1;
            int i13 = i10;
            while (i10 <= i12) {
                i13 = (i10 + i12) >>> i11;
                a aVar = this.f10202b;
                AutoResizeTextView autoResizeTextView = AutoResizeTextView.this;
                autoResizeTextView.f10210j.setTextSize(i13);
                TransformationMethod transformationMethod = autoResizeTextView.getTransformationMethod();
                String string = transformationMethod != null ? transformationMethod.getTransformation(autoResizeTextView.getText(), autoResizeTextView).toString() : autoResizeTextView.getText().toString();
                int maxLines = autoResizeTextView.getMaxLines();
                RectF rectF2 = aVar.f10211a;
                if (maxLines == i11) {
                    rectF2.bottom = autoResizeTextView.f10210j.getFontSpacing();
                    rectF2.right = autoResizeTextView.f10210j.measureText(string);
                } else {
                    StaticLayout staticLayout = new StaticLayout(string, autoResizeTextView.f10210j, autoResizeTextView.f10207g, Layout.Alignment.ALIGN_NORMAL, autoResizeTextView.f10204d, autoResizeTextView.f10205e, true);
                    if (autoResizeTextView.getMaxLines() == -1 || staticLayout.getLineCount() <= autoResizeTextView.getMaxLines()) {
                        rectF2.bottom = staticLayout.getHeight();
                        int lineCount = staticLayout.getLineCount();
                        int lineRight = -1;
                        int i14 = 0;
                        while (true) {
                            if (i14 < lineCount) {
                                int lineEnd = staticLayout.getLineEnd(i14);
                                if (i14 >= lineCount - 1 || lineEnd <= 0 || lineEnd > string.length() || autoResizeTextView.isValidWordWrap(string.charAt(lineEnd - 1), ' ')) {
                                    if (lineRight < staticLayout.getLineRight(i14) - staticLayout.getLineLeft(i14)) {
                                        lineRight = ((int) staticLayout.getLineRight(i14)) - ((int) staticLayout.getLineLeft(i14));
                                    }
                                    i14++;
                                }
                            } else {
                                rectF2.right = lineRight;
                            }
                        }
                    }
                    if (b10 < 0) {
                        if (b10 > 0) {
                            break;
                        }
                        i13--;
                        i12 = i13;
                    } else {
                        int i15 = i13 + 1;
                        i13 = i10;
                        i10 = i15;
                    }
                    i11 = 1;
                }
                rectF2.offsetTo(0.0f, 0.0f);
                b10 = rectF.contains(rectF2) ? (byte) -1 : (byte) 1;
                if (b10 < 0) {
                    if (b10 > 0) {
                        break;
                        break;
                    } else {
                        i13--;
                        i12 = i13;
                    }
                } else {
                    int i16 = i13 + 1;
                    i13 = i10;
                    i10 = i16;
                }
                i11 = 1;
            }
            float f10 = i13;
            float f11 = this.f10203c;
            if (f10 > f11) {
                i13 = (int) f11;
            }
            super.setTextSize(0, i13);
        }
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.f10208h;
    }

    public boolean isValidWordWrap(char c10, char c11) {
        return c10 == ' ' || c10 == '-';
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        a();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        a();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        a();
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f10, float f11) {
        super.setLineSpacing(f10, f11);
        this.f10204d = f11;
        this.f10205e = f10;
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        super.setLines(i10);
        this.f10208h = i10;
        a();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        super.setMaxLines(i10);
        this.f10208h = i10;
        a();
    }

    public void setMinTextSize(float f10) {
        this.f10206f = f10;
        a();
    }

    @Override // android.widget.TextView
    public void setSingleLine() {
        super.setSingleLine();
        this.f10208h = 1;
        a();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f10) {
        this.f10203c = f10;
        a();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        a();
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10201a = new RectF();
        this.f10204d = 1.0f;
        this.f10205e = 0.0f;
        this.f10209i = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.C);
        float dimension = 12.0f;
        if (typedArrayObtainStyledAttributes != null) {
            dimension = typedArrayObtainStyledAttributes.getDimension(0, 12.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f10206f = TypedValue.applyDimension(2, dimension, getResources().getDisplayMetrics());
        this.f10203c = getTextSize();
        this.f10210j = new TextPaint(getPaint());
        if (this.f10208h == 0) {
            this.f10208h = -1;
        }
        this.f10202b = new a();
        this.f10209i = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i10, float f10) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        this.f10203c = TypedValue.applyDimension(i10, f10, resources.getDisplayMetrics());
        a();
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        super.setSingleLine(z10);
        if (z10) {
            this.f10208h = 1;
        } else {
            this.f10208h = -1;
        }
        a();
    }
}
