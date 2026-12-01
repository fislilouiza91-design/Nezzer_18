package com.alibaba.aliexpresshd.notification.headsup.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomTextView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap<String, Float> f8591j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f8594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8600i;

    static {
        HashMap<String, Float> map = new HashMap<>();
        f8591j = map;
        Float fValueOf = Float.valueOf(0.7f);
        map.put("A", fValueOf);
        Float fValueOf2 = Float.valueOf(0.6f);
        map.put("B", fValueOf2);
        map.put("C", fValueOf);
        map.put("D", fValueOf);
        map.put("E", fValueOf2);
        map.put("F", fValueOf2);
        map.put("G", fValueOf);
        map.put("H", fValueOf);
        map.put("I", Float.valueOf(0.3f));
        map.put("J", fValueOf2);
        map.put("K", fValueOf2);
        Float fValueOf3 = Float.valueOf(0.5f);
        map.put("L", fValueOf3);
        Float fValueOf4 = Float.valueOf(0.9f);
        map.put("M", fValueOf4);
        map.put("N", fValueOf);
        map.put("O", fValueOf);
        map.put("P", fValueOf2);
        map.put("Q", fValueOf);
        map.put("R", fValueOf2);
        map.put("S", fValueOf2);
        map.put("T", fValueOf2);
        map.put("U", fValueOf2);
        map.put("V", fValueOf2);
        map.put("W", fValueOf4);
        map.put("X", fValueOf2);
        map.put("Y", fValueOf2);
        map.put("Z", fValueOf2);
        map.put("a", fValueOf2);
        map.put("b", fValueOf3);
        map.put("c", fValueOf2);
        map.put("d", fValueOf2);
        map.put("e", fValueOf3);
        map.put("f", fValueOf3);
        map.put("g", fValueOf2);
        map.put(AHESnapshotModel.KEY_H, fValueOf2);
        Float fValueOf5 = Float.valueOf(0.2f);
        map.put("i", fValueOf5);
        map.put("j", fValueOf3);
        map.put("k", fValueOf3);
        map.put("l", Float.valueOf(0.4f));
        Float fValueOf6 = Float.valueOf(0.8f);
        map.put("m", fValueOf6);
        map.put("n", fValueOf2);
        map.put("o", fValueOf2);
        map.put("p", fValueOf3);
        map.put(SearchPageParams.KEY_QUERY, fValueOf2);
        map.put("r", fValueOf3);
        map.put("s", fValueOf3);
        map.put("t", fValueOf3);
        map.put("u", fValueOf3);
        map.put("v", fValueOf3);
        map.put(AHESnapshotModel.KEY_W, fValueOf6);
        map.put("x", fValueOf3);
        map.put("y", fValueOf3);
        map.put("z", fValueOf3);
        map.put(" ", fValueOf5);
        map.put("-", fValueOf5);
    }

    public CustomTextView(Context context) {
        super(context);
        this.f8597f = " ";
        this.f8598g = " ";
        this.f8599h = null;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463956126")) {
            iSurgeon.surgeon$dispatch("-1463956126", new Object[]{this});
            return;
        }
        Paint paint = new Paint(1);
        this.f8594c = paint;
        paint.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738216751")) {
            iSurgeon.surgeon$dispatch("1738216751", new Object[]{this, canvas});
            return;
        }
        super.draw(canvas);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2051595908")) {
            iSurgeon2.surgeon$dispatch("-2051595908", new Object[]{this, canvas});
            return;
        }
        if (this.f8598g != null) {
            float f10 = 0;
            float fAscent = (int) ((this.f8593b / (this.f8599h != null ? 4 : 2)) - ((this.f8594c.ascent() + this.f8594c.descent()) / 2.0f));
            canvas.drawText(this.f8598g, f10, fAscent, this.f8594c);
            String str = this.f8599h;
            if (str != null) {
                canvas.drawText(str, f10, (this.f8600i / 1.4f) + fAscent, this.f8594c);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        HashMap<String, Float> map;
        int i12 = -1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764437649")) {
            iSurgeon.surgeon$dispatch("1764437649", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        String str = this.f8597f;
        if (str == null || str.length() <= 0) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        char[] charArray = this.f8597f.toCharArray();
        int i13 = 0;
        int iFloatValue = 0;
        int i14 = -1;
        int i15 = -1;
        while (true) {
            int length = charArray.length;
            map = f8591j;
            if (i13 >= length) {
                break;
            }
            Float f10 = map.get(String.valueOf(charArray[i13]));
            iFloatValue = (int) ((this.f8596e * (f10 != null ? f10.floatValue() : 0.5f)) + iFloatValue);
            if (iFloatValue > size && i14 == -1) {
                i14 = i13;
                while (true) {
                    if (i14 < 0) {
                        i14 = i13;
                        i15 = i14;
                        break;
                    } else {
                        if (charArray[i14] == ' ') {
                            i15 = i13;
                            break;
                        }
                        i14--;
                    }
                }
            }
            i13++;
        }
        this.f8592a = iFloatValue;
        if (i14 <= 0 || i14 >= this.f8597f.length() - 1) {
            this.f8598g = this.f8597f;
        } else if (this.f8595d) {
            this.f8598g = this.f8597f.substring(0, i15 - 3) + "...";
        } else {
            String strTrim = this.f8597f.substring(i14).trim();
            this.f8599h = strTrim;
            if (strTrim.length() > 3) {
                char[] charArray2 = this.f8599h.toCharArray();
                int iFloatValue2 = 0;
                for (int i16 = 0; i16 < charArray2.length; i16++) {
                    Float f11 = map.get(String.valueOf(charArray2[i16]));
                    iFloatValue2 = (int) ((this.f8596e * (f11 != null ? f11.floatValue() : 0.5f)) + iFloatValue2);
                    if (iFloatValue2 > size) {
                        i12 = i16;
                        break;
                    }
                }
                if (i12 > 3) {
                    this.f8599h = this.f8599h.substring(0, i12 - 3) + "...";
                }
            }
            this.f8598g = this.f8597f.substring(0, i14);
            this.f8593b = this.f8600i * 2;
        }
        setMeasuredDimension(this.f8592a, this.f8593b);
    }

    public void setSingleLine(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515180958")) {
            iSurgeon.surgeon$dispatch("-1515180958", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f8595d = z10;
        }
    }

    public CustomTextView setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905456404")) {
            return (CustomTextView) iSurgeon.surgeon$dispatch("1905456404", new Object[]{this, str});
        }
        if (str == null) {
            str = " ";
        }
        this.f8597f = str;
        requestLayout();
        return this;
    }

    public CustomTextView setTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394724940")) {
            return (CustomTextView) iSurgeon.surgeon$dispatch("394724940", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 <= 0) {
            return this;
        }
        this.f8596e = i10;
        this.f8594c.setTextSize(i10);
        int i11 = (int) (this.f8596e * 1.6f);
        this.f8600i = i11;
        this.f8593b = i11;
        requestLayout();
        return this;
    }

    public CustomTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8597f = " ";
        this.f8598g = " ";
        this.f8599h = null;
        a();
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            this.f8596e = InstrumentAPI.support(iSurgeon, "-502356320") ? ((Integer) iSurgeon.surgeon$dispatch("-502356320", new Object[]{this, Float.valueOf(16.0f)})).intValue() : (int) ((16.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textColor, R.attr.text, R.attr.singleLine}, 0, 0);
            this.f8594c.setColor(typedArrayObtainStyledAttributes.getColor(1, -16777216));
            setTextSize((int) typedArrayObtainStyledAttributes.getDimension(0, this.f8596e));
            setText(typedArrayObtainStyledAttributes.getString(2));
            setSingleLine(typedArrayObtainStyledAttributes.getBoolean(3, false));
        } catch (Throwable th2) {
            i.b("CustomTextView", th2);
            th2.printStackTrace();
        }
    }
}
