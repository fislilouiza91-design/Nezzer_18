package bc0;

import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Typeface a(@NotNull Context context, int i, @NotNull String str) {
        int i2;
        String str2;
        int i3 = 3;
        int i4 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602165558")) {
            return (Typeface) iSurgeon.surgeon$dispatch("602165558", new Object[]{this, context, str, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(str, "fontFamily");
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        if (i == 0) {
            i2 = 0;
        } else if (i == 1) {
            i2 = 1;
        } else if (i == 2) {
            i2 = 2;
        } else if (i != 3) {
            i2 = 0;
        } else {
            i2 = 3;
        }
        if (i2 == 1) {
            str2 = "bold";
        } else if (i2 != 3) {
            i4 = i2;
            str2 = str;
        } else {
            str2 = "bold";
            i4 = 2;
        }
        Typeface typefaceC = c(context, i4, str2);
        if (typefaceC != null) {
            return typefaceC;
        }
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    typefaceDefaultFromStyle = Typeface.create("sans-serif-medium", i2);
                }
                break;
            case 3029637:
                if (str.equals("bold")) {
                    if (i2 != 2 && i2 != 3) {
                        i3 = 1;
                    }
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(i3);
                }
                break;
            case 3559065:
                if (str.equals("thin")) {
                    typefaceDefaultFromStyle = Typeface.create("sans-serif-thin", i2);
                }
                break;
            case 93818879:
                if (str.equals("black")) {
                    typefaceDefaultFromStyle = Typeface.create("sans-serif-black", i2);
                }
                break;
            case 102970646:
                if (str.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT)) {
                    typefaceDefaultFromStyle = Typeface.create("sans-serif-light", i2);
                }
                break;
            case 1086463900:
                if (str.equals("regular")) {
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(i2);
                }
                break;
        }
        kotlin.jvm.internal.i.e(typefaceDefaultFromStyle, "result");
        return typefaceDefaultFromStyle;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Typeface b(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672133986")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1672133986", new Object[]{this, context, str});
        }
        kotlin.jvm.internal.i.f(context, "context");
        boolean zEquals = "bold".equals(str);
        if (str == null) {
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(zEquals ? 1 : 0);
            kotlin.jvm.internal.i.e(typefaceDefaultFromStyle, "defaultFromStyle(style)");
            return typefaceDefaultFromStyle;
        }
        v7.a.c.getClass();
        Typeface typefaceD = v7.a.a.d(context, zEquals ? 1 : 0, str);
        if (typefaceD != null) {
            return typefaceD;
        }
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals("medium")) {
                    Typeface typefaceCreate = Typeface.create("sans-serif-medium", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate, "create(\"sans-serif-medium\", style)");
                    return typefaceCreate;
                }
                break;
            case 3559065:
                if (str.equals("thin")) {
                    Typeface typefaceCreate2 = Typeface.create("sans-serif-thin", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate2, "create(\"sans-serif-thin\", style)");
                    return typefaceCreate2;
                }
                break;
            case 93818879:
                if (str.equals("black")) {
                    Typeface typefaceCreate3 = Typeface.create("sans-serif-black", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate3, "create(\"sans-serif-black\", style)");
                    return typefaceCreate3;
                }
                break;
            case 102970646:
                if (str.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT)) {
                    Typeface typefaceCreate4 = Typeface.create("sans-serif-light", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate4, "create(\"sans-serif-light\", style)");
                    return typefaceCreate4;
                }
                break;
        }
        Typeface typefaceDefaultFromStyle2 = Typeface.defaultFromStyle(zEquals ? 1 : 0);
        kotlin.jvm.internal.i.e(typefaceDefaultFromStyle2, "defaultFromStyle(style)");
        return typefaceDefaultFromStyle2;
    }

    @Nullable
    public final Typeface c(@NotNull Context context, int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841416123")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-841416123", new Object[]{this, context, str, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        if (str == null) {
            return null;
        }
        if (i == 1) {
            str = "bold";
            i = 0;
        } else if (i == 3) {
            str = "bold";
            i = 2;
        }
        v7.a.c.getClass();
        return v7.a.a.d(context, i, str);
    }
}
