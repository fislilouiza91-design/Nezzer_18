package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.aliexpress.android.aeflash.health.u;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.framework.common.NetworkUtil;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StaticLayoutBuilderCompat {
    public static final int m;
    public static boolean n;

    @Nullable
    public static Constructor<StaticLayout> o;

    @Nullable
    public static TextDirectionHeuristic p;
    public CharSequence a;
    public final TextPaint b;
    public final int c;
    public int d;
    public boolean k;
    public Layout.Alignment e = Layout.Alignment.ALIGN_NORMAL;
    public int f = NetworkUtil.UNAVAILABLE;
    public float g = BitmapDescriptorFactory.HUE_RED;
    public float h = 1.0f;
    public int i = m;
    public boolean j = true;

    @Nullable
    public TextUtils.TruncateAt l = null;

    public static class StaticLayoutBuilderCompatException extends Exception {
        public StaticLayoutBuilderCompatException(Throwable th) {
            super(i.a.a(th, new StringBuilder("Error thrown initializing StaticLayout ")), th);
        }
    }

    static {
        m = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
        this.d = charSequence.length();
    }

    public final StaticLayout a() throws StaticLayoutBuilderCompatException {
        char c;
        if (this.a == null) {
            this.a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.a;
        int i = this.f;
        TextPaint textPaint = this.b;
        if (i == 1) {
            c = '\t';
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.l);
        } else {
            c = '\t';
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            if (this.k && this.f == 1) {
                this.e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderA = u.a(charSequenceEllipsize, iMin, textPaint, iMax);
            android.support.v4.media.a.b(builderA, this.e);
            android.support.v4.media.b.b(builderA, this.j);
            androidx.appcompat.widget.d.a(builderA, this.k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.l;
            if (truncateAt != null) {
                builderA.setEllipsize(truncateAt);
            }
            builderA.setMaxLines(this.f);
            float f = this.g;
            if (f != BitmapDescriptorFactory.HUE_RED || this.h != 1.0f) {
                com.aliexpress.module.addon.anc.biz.components.recommend.tab.c.b(builderA, f, this.h);
            }
            if (this.f > 1) {
                builderA.setHyphenationFrequency(this.i);
            }
            return androidx.browser.trusted.a.a(builderA);
        }
        if (!n) {
            try {
                p = this.k && i2 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class[] clsArr = new Class[13];
                clsArr[0] = CharSequence.class;
                Class cls = Integer.TYPE;
                clsArr[1] = cls;
                clsArr[2] = cls;
                clsArr[3] = TextPaint.class;
                clsArr[4] = cls;
                clsArr[5] = Layout.Alignment.class;
                clsArr[6] = TextDirectionHeuristic.class;
                Class cls2 = Float.TYPE;
                clsArr[7] = cls2;
                clsArr[8] = cls2;
                clsArr[c] = Boolean.TYPE;
                clsArr[10] = TextUtils.TruncateAt.class;
                clsArr[11] = cls;
                clsArr[12] = cls;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(clsArr);
                o = declaredConstructor;
                declaredConstructor.setAccessible(true);
                n = true;
            } catch (Exception e) {
                throw new StaticLayoutBuilderCompatException(e);
            }
        }
        try {
            Constructor<StaticLayout> constructor = o;
            constructor.getClass();
            Integer numValueOf = Integer.valueOf(this.d);
            Integer numValueOf2 = Integer.valueOf(iMax);
            Layout.Alignment alignment = this.e;
            TextDirectionHeuristic textDirectionHeuristic = p;
            textDirectionHeuristic.getClass();
            Float fValueOf = Float.valueOf(1.0f);
            Float fValueOf2 = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
            Boolean boolValueOf = Boolean.valueOf(this.j);
            Integer numValueOf3 = Integer.valueOf(iMax);
            Integer numValueOf4 = Integer.valueOf(this.f);
            Object[] objArr = new Object[13];
            objArr[0] = charSequenceEllipsize;
            objArr[1] = 0;
            objArr[2] = numValueOf;
            objArr[3] = textPaint;
            objArr[4] = numValueOf2;
            objArr[5] = alignment;
            objArr[6] = textDirectionHeuristic;
            objArr[7] = fValueOf;
            objArr[8] = fValueOf2;
            objArr[c] = boolValueOf;
            objArr[10] = null;
            objArr[11] = numValueOf3;
            objArr[12] = numValueOf4;
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            throw new StaticLayoutBuilderCompatException(e2);
        }
    }
}
