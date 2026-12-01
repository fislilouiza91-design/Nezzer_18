package com.alibaba.aliexpresshd.notification.headsup.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.wish.service.pojo.WishListGroupView;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import eu0.i;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomTextView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap<String, Float> f10698j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f10701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10707i;

    static {
        HashMap<String, Float> map = new HashMap<>();
        f10698j = map;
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
        map.put(WishListGroupView.TYPE_PRIVATE, fValueOf);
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
        map.put(WishListGroupView.TYPE_PUBLIC, fValueOf2);
        map.put("Z", fValueOf2);
        map.put("a", fValueOf2);
        map.put("b", fValueOf3);
        map.put("c", fValueOf2);
        map.put("d", fValueOf2);
        map.put("e", fValueOf3);
        map.put("f", fValueOf3);
        map.put("g", fValueOf2);
        map.put("h", fValueOf2);
        Float fValueOf5 = Float.valueOf(0.2f);
        map.put("i", fValueOf5);
        map.put("j", fValueOf3);
        map.put("k", fValueOf3);
        map.put(kg0.a.PARA_FROM_PACKAGEINFO_LENGTH, Float.valueOf(0.4f));
        Float fValueOf6 = Float.valueOf(0.8f);
        map.put("m", fValueOf6);
        map.put("n", fValueOf2);
        map.put("o", fValueOf2);
        map.put("p", fValueOf3);
        map.put("q", fValueOf2);
        map.put("r", fValueOf3);
        map.put("s", fValueOf3);
        map.put("t", fValueOf3);
        map.put("u", fValueOf3);
        map.put(MtopJSBridge.MtopJSParam.V, fValueOf3);
        map.put("w", fValueOf6);
        map.put("x", fValueOf3);
        map.put("y", fValueOf3);
        map.put("z", fValueOf3);
        map.put(" ", fValueOf5);
        map.put("-", fValueOf5);
    }

    public CustomTextView(Context context) {
        super(context);
        this.f10704f = " ";
        this.f10705g = " ";
        this.f10706h = null;
        a();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463956126")) {
            iSurgeon.surgeon$dispatch("-1463956126", new Object[]{this});
            return;
        }
        Paint paint = new Paint(1);
        this.f10701c = paint;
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
        if (this.f10705g != null) {
            float f12 = 0;
            float fAscent = (int) ((this.f10700b / (this.f10706h != null ? 4 : 2)) - ((this.f10701c.ascent() + this.f10701c.descent()) / 2.0f));
            canvas.drawText(this.f10705g, f12, fAscent, this.f10701c);
            String str = this.f10706h;
            if (str != null) {
                canvas.drawText(str, f12, (this.f10707i / 1.4f) + fAscent, this.f10701c);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        HashMap<String, Float> map;
        int i14 = -1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764437649")) {
            iSurgeon.surgeon$dispatch("1764437649", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        String str = this.f10704f;
        if (str == null || str.length() <= 0) {
            super.onMeasure(i12, i13);
            return;
        }
        int size = View.MeasureSpec.getSize(i12);
        char[] charArray = this.f10704f.toCharArray();
        int i15 = 0;
        int iFloatValue = 0;
        int i16 = -1;
        int i17 = -1;
        while (true) {
            int length = charArray.length;
            map = f10698j;
            if (i15 >= length) {
                break;
            }
            Float f12 = map.get(String.valueOf(charArray[i15]));
            iFloatValue = (int) ((this.f10703e * (f12 != null ? f12.floatValue() : 0.5f)) + iFloatValue);
            if (iFloatValue > size && i16 == -1) {
                i16 = i15;
                while (true) {
                    if (i16 < 0) {
                        i16 = i15;
                        i17 = i16;
                        break;
                    } else {
                        if (charArray[i16] == ' ') {
                            i17 = i15;
                            break;
                        }
                        i16--;
                    }
                }
            }
            i15++;
        }
        this.f10699a = iFloatValue;
        if (i16 <= 0 || i16 >= this.f10704f.length() - 1) {
            this.f10705g = this.f10704f;
        } else if (this.f10702d) {
            this.f10705g = this.f10704f.substring(0, i17 - 3) + "...";
        } else {
            String strTrim = this.f10704f.substring(i16).trim();
            this.f10706h = strTrim;
            if (strTrim.length() > 3) {
                char[] charArray2 = this.f10706h.toCharArray();
                int iFloatValue2 = 0;
                for (int i18 = 0; i18 < charArray2.length; i18++) {
                    Float f13 = map.get(String.valueOf(charArray2[i18]));
                    iFloatValue2 = (int) ((this.f10703e * (f13 != null ? f13.floatValue() : 0.5f)) + iFloatValue2);
                    if (iFloatValue2 > size) {
                        i14 = i18;
                        break;
                    }
                }
                if (i14 > 3) {
                    this.f10706h = this.f10706h.substring(0, i14 - 3) + "...";
                }
            }
            this.f10705g = this.f10704f.substring(0, i16);
            this.f10700b = this.f10707i * 2;
        }
        setMeasuredDimension(this.f10699a, this.f10700b);
    }

    public void setSingleLine(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515180958")) {
            iSurgeon.surgeon$dispatch("-1515180958", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f10702d = z12;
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
        this.f10704f = str;
        requestLayout();
        return this;
    }

    public CustomTextView setTextSize(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394724940")) {
            return (CustomTextView) iSurgeon.surgeon$dispatch("394724940", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 <= 0) {
            return this;
        }
        this.f10703e = i12;
        this.f10701c.setTextSize(i12);
        int i13 = (int) (this.f10703e * 1.6f);
        this.f10707i = i13;
        this.f10700b = i13;
        requestLayout();
        return this;
    }

    public CustomTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10704f = " ";
        this.f10705g = " ";
        this.f10706h = null;
        a();
        try {
            ISurgeon iSurgeon = $surgeonFlag;
            this.f10703e = InstrumentAPI.support(iSurgeon, "-502356320") ? ((Integer) iSurgeon.surgeon$dispatch("-502356320", new Object[]{this, Float.valueOf(16.0f)})).intValue() : (int) ((16.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textColor, R.attr.text, R.attr.singleLine}, 0, 0);
            this.f10701c.setColor(typedArrayObtainStyledAttributes.getColor(1, -16777216));
            setTextSize((int) typedArrayObtainStyledAttributes.getDimension(0, this.f10703e));
            setText(typedArrayObtainStyledAttributes.getString(2));
            setSingleLine(typedArrayObtainStyledAttributes.getBoolean(3, false));
        } catch (Throwable th2) {
            i.b("CustomTextView", th2);
            th2.printStackTrace();
        }
    }
}
