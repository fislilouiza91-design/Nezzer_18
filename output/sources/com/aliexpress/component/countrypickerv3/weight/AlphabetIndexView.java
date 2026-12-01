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
import com.aliexpress.app.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AlphabetIndexView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<String> f26120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f26130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f26131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f26132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f26133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f26134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26136q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f26137r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f26138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f26139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f26140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f26141v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f26142w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f26143x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f26144y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ViewGroup f26145z;

    public interface a {
    }

    public AlphabetIndexView(Context context) {
        this(context, null);
    }

    public final int a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "440692512") ? ((Integer) iSurgeon.surgeon$dispatch("440692512", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) ((f12 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void b(float f12) {
        List<String> list;
        int i12;
        int i13 = this.f26130k;
        int i14 = this.f26129j;
        View view = this.f26144y;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32758774")) {
            iSurgeon.surgeon$dispatch("32758774", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        List<String> list2 = this.f26120a;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        getWidth();
        int height = getHeight();
        int iA = a(8.0f);
        float f13 = iA;
        int iA2 = a(16.0f);
        int iA3 = a(2.0f);
        float size = ((this.f26120a.size() - 1) * iA3) + (this.f26120a.size() * iA2);
        float f14 = ((((height - iA) - f13) - size) / 2.0f) + f13;
        int size2 = 0;
        while (true) {
            if (size2 >= this.f26120a.size()) {
                size2 = -1;
                break;
            }
            float f15 = ((iA2 + iA3) * size2) + f14;
            float f16 = iA2 + f15;
            if (f12 >= f15 && f12 <= f16) {
                break;
            } else {
                size2++;
            }
        }
        if (size2 == -1) {
            if (f12 < f14) {
                size2 = 0;
            } else if (f12 > f14 + size) {
                size2 = this.f26120a.size() - 1;
            }
        }
        if (size2 < 0 || size2 >= this.f26120a.size() || size2 == this.f26135p) {
            return;
        }
        this.f26135p = size2;
        invalidate();
        String str = this.f26120a.get(size2);
        a aVar = this.A;
        if (aVar != null) {
            lc0.a aVar2 = (lc0.a) aVar;
            com.aliexpress.component.countrypickerv3.weight.a.a(aVar2.f60648a, aVar2.f60649b, aVar2.f60650c, aVar2.f60651d, str);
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
            if (this.f26145z == null) {
                ViewParent parent = getParent();
                while (parent != null && !(parent instanceof ViewGroup)) {
                    parent = parent.getParent();
                }
                if (parent instanceof ViewGroup) {
                    this.f26145z = (ViewGroup) parent;
                }
            }
            if (this.f26145z != null) {
                if (view.getParent() == null) {
                    this.f26145z.addView(view);
                }
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(new ViewGroup.MarginLayoutParams(i14, i13));
                } else {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.width = i14;
                    layoutParams.height = i13;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon4, "-1782447352")) {
            if (view != null && this.f26145z != null && (list = this.f26120a) != null && !list.isEmpty()) {
                int[] iArr = new int[2];
                getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                this.f26145z.getLocationInWindow(iArr2);
                int i15 = iArr[0] - iArr2[0];
                int i16 = iArr[1] - iArr2[1];
                int iA4 = a(8.0f);
                int iA5 = a(16.0f);
                int iA6 = a(2.0f);
                float height2 = (((getHeight() - (iA4 * 2)) - (((this.f26120a.size() - 1) * iA6) + (this.f26120a.size() * iA5))) / 2.0f) + iA4 + ((iA6 + iA5) * size2);
                int iA7 = (i15 - i14) - a(4.0f);
                int i17 = (int) ((i16 + ((iA5 / 2.0f) + height2)) - (i13 / 2.0f));
                i12 = 0;
                int iMax = Math.max(0, iA7);
                int iMax2 = Math.max(0, i17);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.setMarginStart(iMax);
                marginLayoutParams.topMargin = iMax2;
                view.setLayoutParams(marginLayoutParams);
            }
            view.setVisibility(i12);
            this.f26136q = true;
        }
        iSurgeon4.surgeon$dispatch("-1782447352", new Object[]{this, Integer.valueOf(size2)});
        i12 = 0;
        view.setVisibility(i12);
        this.f26136q = true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1262155813")) {
            iSurgeon.surgeon$dispatch("-1262155813", new Object[]{this});
            return;
        }
        View view = this.f26144y;
        if (view != null) {
            view.setVisibility(8);
            this.f26136q = false;
        }
        invalidate();
    }

    public void clearSelection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590113002")) {
            iSurgeon.surgeon$dispatch("1590113002", new Object[]{this});
            return;
        }
        this.f26135p = -1;
        c();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i12 = this.f26143x;
        int i13 = this.f26142w;
        Paint paint = this.f26132m;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518863807")) {
            iSurgeon.surgeon$dispatch("1518863807", new Object[]{this, canvas});
            return;
        }
        List<String> list = this.f26120a;
        if (list == null || list.isEmpty()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f12 = width;
        float f13 = this.f26140u;
        canvas.drawRoundRect(0.0f, 0.0f, f12, height, f13, f13, this.f26138s);
        int size = ((this.f26120a.size() - 1) * i12) + (this.f26120a.size() * i13);
        int i14 = this.f26141v;
        float f14 = i14;
        float f15 = ((((height - i14) - f14) - size) / 2.0f) + f14;
        for (int i15 = 0; i15 < this.f26120a.size(); i15++) {
            String str = this.f26120a.get(i15);
            float f16 = f12 / 2.0f;
            float f17 = (i13 / 2.0f) + ((i13 + i12) * i15) + f15;
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            if (i15 == this.f26135p) {
                canvas.drawCircle(f16, f17, a(10.0f), this.f26139t);
                paint.setColor(this.f26123d);
            } else {
                paint.setColor(this.f26122c);
            }
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            canvas.drawText(str, f16, f17 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int iA = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774028386")) {
            iSurgeon.surgeon$dispatch("1774028386", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int iA2 = a(32.0f);
        List<String> list = this.f26120a;
        if (list != null && !list.isEmpty()) {
            int iA3 = a(16.0f);
            iA = (a(8.0f) * 2) + ((this.f26120a.size() - 1) * a(2.0f)) + (this.f26120a.size() * iA3);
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
            this.f26137r = true;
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
        this.f26137r = false;
        if (!this.f26125f) {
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
        if (this.f26137r || (list = this.f26120a) == null || (iIndexOf = list.indexOf(str)) < 0 || iIndexOf == this.f26135p) {
            return;
        }
        this.f26135p = iIndexOf;
        invalidate();
    }

    public void setAlwaysShowBubble(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1797225837")) {
            iSurgeon.surgeon$dispatch("1797225837", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f26125f = z12;
        if (z12 || !this.f26136q) {
            return;
        }
        c();
    }

    public void setIndexTextSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560205416")) {
            iSurgeon.surgeon$dispatch("-560205416", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f26121b = i12;
        this.f26132m.setTextSize(i12);
        invalidate();
    }

    public void setIndexes(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42090756")) {
            iSurgeon.surgeon$dispatch("-42090756", new Object[]{this, list});
            return;
        }
        this.f26120a = list;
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

    public AlphabetIndexView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26135p = -1;
        this.f26136q = false;
        this.f26137r = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31629195")) {
            iSurgeon.surgeon$dispatch("-31629195", new Object[]{this, context, attributeSet});
        } else {
            this.f26120a = new ArrayList();
            this.f26121b = a(12.0f);
            this.f26122c = Color.parseColor("#191919");
            this.f26123d = -1;
            this.f26124e = a(2.0f);
            this.f26125f = false;
            this.f26126g = Color.parseColor("#000000");
            this.f26127h = -1;
            this.f26128i = a(18.0f);
            this.f26129j = a(42.0f);
            this.f26130k = a(42.0f);
            this.f26131l = a(6.0f);
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25073q0);
                this.f26121b = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, this.f26121b);
                this.f26122c = typedArrayObtainStyledAttributes.getColor(8, this.f26122c);
                this.f26123d = typedArrayObtainStyledAttributes.getColor(7, this.f26123d);
                this.f26124e = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, this.f26124e);
                this.f26125f = typedArrayObtainStyledAttributes.getBoolean(0, this.f26125f);
                this.f26126g = typedArrayObtainStyledAttributes.getColor(1, this.f26126g);
                this.f26127h = typedArrayObtainStyledAttributes.getColor(4, this.f26127h);
                this.f26128i = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.f26128i);
                this.f26129j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, this.f26129j);
                this.f26130k = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.f26130k);
                this.f26131l = typedArrayObtainStyledAttributes.getDimension(3, this.f26131l);
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2014783516")) {
            iSurgeon2.surgeon$dispatch("-2014783516", new Object[]{this});
        } else {
            Paint paint = new Paint(1);
            this.f26132m = paint;
            paint.setTextSize(this.f26121b);
            this.f26132m.setColor(this.f26122c);
            Paint paint2 = this.f26132m;
            Paint.Align align = Paint.Align.CENTER;
            paint2.setTextAlign(align);
            this.f26132m.setTypeface(Typeface.DEFAULT);
            Paint paint3 = new Paint(1);
            this.f26133n = paint3;
            paint3.setColor(this.f26126g);
            Paint paint4 = this.f26133n;
            Paint.Style style = Paint.Style.FILL;
            paint4.setStyle(style);
            Paint paint5 = new Paint(1);
            this.f26134o = paint5;
            paint5.setTextSize(this.f26128i);
            this.f26134o.setColor(this.f26127h);
            this.f26134o.setTextAlign(align);
            this.f26134o.setTypeface(Typeface.DEFAULT_BOLD);
            Paint paint6 = new Paint(1);
            this.f26138s = paint6;
            paint6.setColor(Color.parseColor("#F0F3F7"));
            this.f26138s.setStyle(style);
            Paint paint7 = new Paint(1);
            this.f26139t = paint7;
            paint7.setColor(Color.parseColor("#191919"));
            this.f26139t.setStyle(style);
            this.f26140u = a(16.0f);
            this.f26141v = a(8.0f);
            this.f26142w = a(16.0f);
            this.f26143x = a(2.0f);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-564028696")) {
            iSurgeon3.surgeon$dispatch("-564028696", new Object[]{this});
            return;
        }
        View viewInflate = View.inflate(getContext(), 2131558773, null);
        this.f26144y = viewInflate;
        viewInflate.setVisibility(8);
    }

    public void setIndexes(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566242508")) {
            iSurgeon.surgeon$dispatch("-566242508", new Object[]{this, strArr});
            return;
        }
        this.f26120a = Arrays.asList(strArr);
        requestLayout();
        invalidate();
    }
}
