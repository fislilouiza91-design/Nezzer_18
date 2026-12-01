package com.aliexpress.component.countrypickerv3.weight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AlphabetIndexView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a A;
    public List<String> a;
    public int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public int p;
    public boolean q;
    public boolean r;
    public final Paint s;
    public final Paint t;
    public final float u;
    public final int v;
    public final int w;
    public final int x;
    public final View y;
    public ViewGroup z;

    public interface a {
    }

    public AlphabetIndexView(Context context) {
        this(context, null);
    }

    public final int a(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "440692512") ? ((Integer) iSurgeon.surgeon$dispatch("440692512", new Object[]{this, Float.valueOf(f)})).intValue() : (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void b(float f) {
        List<String> list;
        int i;
        int i2 = this.k;
        int i3 = this.j;
        View view = this.y;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32758774")) {
            iSurgeon.surgeon$dispatch("32758774", new Object[]{this, Float.valueOf(f)});
            return;
        }
        List<String> list2 = this.a;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        getWidth();
        int height = getHeight();
        int iA = a(8.0f);
        float f2 = iA;
        int iA2 = a(16.0f);
        int iA3 = a(2.0f);
        float size = ((this.a.size() - 1) * iA3) + (this.a.size() * iA2);
        float f3 = ((((height - iA) - f2) - size) / 2.0f) + f2;
        int size2 = 0;
        while (true) {
            if (size2 >= this.a.size()) {
                size2 = -1;
                break;
            }
            float f4 = ((iA2 + iA3) * size2) + f3;
            float f5 = iA2 + f4;
            if (f >= f4 && f <= f5) {
                break;
            } else {
                size2++;
            }
        }
        if (size2 == -1) {
            if (f < f3) {
                size2 = 0;
            } else if (f > f3 + size) {
                size2 = this.a.size() - 1;
            }
        }
        if (size2 < 0 || size2 >= this.a.size() || size2 == this.p) {
            return;
        }
        this.p = size2;
        invalidate();
        String str = this.a.get(size2);
        a aVar = this.A;
        if (aVar != null) {
            lc0.a aVar2 = (lc0.a) aVar;
            com.aliexpress.component.countrypickerv3.weight.a.a(aVar2.a, aVar2.b, aVar2.c, aVar2.d, str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-511842823")) {
            iSurgeon2.surgeon$dispatch("-511842823", new Object[]{this, str, Integer.valueOf(size2)});
            return;
        }
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        ((TextView) view.findViewById(2131362567)).setText(str);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-932107344")) {
            iSurgeon3.surgeon$dispatch("-932107344", new Object[]{this});
        } else {
            if (this.z == null) {
                ViewParent parent = getParent();
                while (parent != null && !(parent instanceof ViewGroup)) {
                    parent = parent.getParent();
                }
                if (parent instanceof ViewGroup) {
                    this.z = (ViewGroup) parent;
                }
            }
            if (this.z != null) {
                if (view.getParent() == null) {
                    this.z.addView(view);
                }
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(new ViewGroup.MarginLayoutParams(i3, i2));
                } else {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.width = i3;
                    layoutParams.height = i2;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon4, "-1782447352")) {
            if (view != null && this.z != null && (list = this.a) != null && !list.isEmpty()) {
                int[] iArr = new int[2];
                getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                this.z.getLocationInWindow(iArr2);
                int i4 = iArr[0] - iArr2[0];
                int i5 = iArr[1] - iArr2[1];
                int iA4 = a(8.0f);
                int iA5 = a(16.0f);
                int iA6 = a(2.0f);
                float height2 = (((getHeight() - (iA4 * 2)) - (((this.a.size() - 1) * iA6) + (this.a.size() * iA5))) / 2.0f) + iA4 + ((iA6 + iA5) * size2);
                int iA7 = (i4 - i3) - a(4.0f);
                int i6 = (int) ((i5 + ((iA5 / 2.0f) + height2)) - (i2 / 2.0f));
                i = 0;
                int iMax = Math.max(0, iA7);
                int iMax2 = Math.max(0, i6);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.setMarginStart(iMax);
                marginLayoutParams.topMargin = iMax2;
                view.setLayoutParams(marginLayoutParams);
            }
            view.setVisibility(i);
            this.q = true;
        }
        iSurgeon4.surgeon$dispatch("-1782447352", new Object[]{this, Integer.valueOf(size2)});
        i = 0;
        view.setVisibility(i);
        this.q = true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1262155813")) {
            iSurgeon.surgeon$dispatch("-1262155813", new Object[]{this});
            return;
        }
        View view = this.y;
        if (view != null) {
            view.setVisibility(8);
            this.q = false;
        }
        invalidate();
    }

    public void clearSelection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590113002")) {
            iSurgeon.surgeon$dispatch("1590113002", new Object[]{this});
            return;
        }
        this.p = -1;
        c();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i = this.x;
        int i2 = this.w;
        Paint paint = this.m;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518863807")) {
            iSurgeon.surgeon$dispatch("1518863807", new Object[]{this, canvas});
            return;
        }
        List<String> list = this.a;
        if (list == null || list.isEmpty()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = width;
        float f2 = this.u;
        canvas.drawRoundRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f, height, f2, f2, this.s);
        int size = ((this.a.size() - 1) * i) + (this.a.size() * i2);
        int i3 = this.v;
        float f3 = i3;
        float f4 = ((((height - i3) - f3) - size) / 2.0f) + f3;
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            String str = this.a.get(i4);
            float f5 = f / 2.0f;
            float f6 = (i2 / 2.0f) + ((i2 + i) * i4) + f4;
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            if (i4 == this.p) {
                canvas.drawCircle(f5, f6, a(10.0f), this.t);
                paint.setColor(this.d);
            } else {
                paint.setColor(this.c);
            }
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.drawText(str, f5, f6 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iA = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774028386")) {
            iSurgeon.surgeon$dispatch("1774028386", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int iA2 = a(32.0f);
        List<String> list = this.a;
        if (list != null && !list.isEmpty()) {
            int iA3 = a(16.0f);
            iA = (a(8.0f) * 2) + ((this.a.size() - 1) * a(2.0f)) + (this.a.size() * iA3);
        }
        setMeasuredDimension(iA2, iA);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564973896")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1564973896", new Object[]{this, motionEvent})).booleanValue();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.r = true;
            b(motionEvent.getY());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                b(motionEvent.getY());
                return true;
            }
            if (action != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        this.r = false;
        if (!this.f) {
            c();
        }
        return true;
    }

    public void selectIndexSilently(String str) {
        List<String> list;
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756979443")) {
            iSurgeon.surgeon$dispatch("1756979443", new Object[]{this, str});
            return;
        }
        if (this.r || (list = this.a) == null || (iIndexOf = list.indexOf(str)) < 0 || iIndexOf == this.p) {
            return;
        }
        this.p = iIndexOf;
        invalidate();
    }

    public void setAlwaysShowBubble(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797225837")) {
            iSurgeon.surgeon$dispatch("1797225837", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.f = z;
        if (z || !this.q) {
            return;
        }
        c();
    }

    public void setIndexTextSize(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560205416")) {
            iSurgeon.surgeon$dispatch("-560205416", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.b = i;
        this.m.setTextSize(i);
        invalidate();
    }

    public void setIndexes(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42090756")) {
            iSurgeon.surgeon$dispatch("-42090756", new Object[]{this, list});
            return;
        }
        this.a = list;
        requestLayout();
        invalidate();
    }

    public void setOnIndexSelectedListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1785178398")) {
            iSurgeon.surgeon$dispatch("1785178398", new Object[]{this, aVar});
        } else {
            this.A = aVar;
        }
    }

    public AlphabetIndexView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlphabetIndexView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = -1;
        this.q = false;
        this.r = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31629195")) {
            iSurgeon.surgeon$dispatch("-31629195", new Object[]{this, context, attributeSet});
        } else {
            this.a = new ArrayList();
            this.b = a(12.0f);
            this.c = Color.parseColor("#191919");
            this.d = -1;
            this.e = a(2.0f);
            this.f = false;
            this.g = Color.parseColor("#000000");
            this.h = -1;
            this.i = a(18.0f);
            this.j = a(42.0f);
            this.k = a(42.0f);
            this.l = a(6.0f);
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.q0);
                this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, this.b);
                this.c = typedArrayObtainStyledAttributes.getColor(8, this.c);
                this.d = typedArrayObtainStyledAttributes.getColor(7, this.d);
                this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, this.e);
                this.f = typedArrayObtainStyledAttributes.getBoolean(0, this.f);
                this.g = typedArrayObtainStyledAttributes.getColor(1, this.g);
                this.h = typedArrayObtainStyledAttributes.getColor(4, this.h);
                this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.i);
                this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, this.j);
                this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.k);
                this.l = typedArrayObtainStyledAttributes.getDimension(3, this.l);
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2014783516")) {
            iSurgeon2.surgeon$dispatch("-2014783516", new Object[]{this});
        } else {
            Paint paint = new Paint(1);
            this.m = paint;
            paint.setTextSize(this.b);
            this.m.setColor(this.c);
            Paint paint2 = this.m;
            Paint.Align align = Paint.Align.CENTER;
            paint2.setTextAlign(align);
            this.m.setTypeface(Typeface.DEFAULT);
            Paint paint3 = new Paint(1);
            this.n = paint3;
            paint3.setColor(this.g);
            Paint paint4 = this.n;
            Paint.Style style = Paint.Style.FILL;
            paint4.setStyle(style);
            Paint paint5 = new Paint(1);
            this.o = paint5;
            paint5.setTextSize(this.i);
            this.o.setColor(this.h);
            this.o.setTextAlign(align);
            this.o.setTypeface(Typeface.DEFAULT_BOLD);
            Paint paint6 = new Paint(1);
            this.s = paint6;
            paint6.setColor(Color.parseColor("#F0F3F7"));
            this.s.setStyle(style);
            Paint paint7 = new Paint(1);
            this.t = paint7;
            paint7.setColor(Color.parseColor("#191919"));
            this.t.setStyle(style);
            this.u = a(16.0f);
            this.v = a(8.0f);
            this.w = a(16.0f);
            this.x = a(2.0f);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-564028696")) {
            iSurgeon3.surgeon$dispatch("-564028696", new Object[]{this});
            return;
        }
        View viewInflate = View.inflate(getContext(), 2131558773, null);
        this.y = viewInflate;
        viewInflate.setVisibility(8);
    }

    public void setIndexes(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566242508")) {
            iSurgeon.surgeon$dispatch("-566242508", new Object[]{this, strArr});
            return;
        }
        this.a = Arrays.asList(strArr);
        requestLayout();
        invalidate();
    }
}
