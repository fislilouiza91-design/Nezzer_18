package bc0;

import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f5793a = new j();

    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Typeface a(@NotNull Context context, int i12, @NotNull String fontFamily) {
        int i13;
        String str;
        int i14 = 3;
        int i15 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602165558")) {
            return (Typeface) iSurgeon.surgeon$dispatch("602165558", new Object[]{this, context, fontFamily, Integer.valueOf(i12)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(fontFamily, "fontFamily");
        Typeface result = Typeface.defaultFromStyle(0);
        if (i12 == 0) {
            i13 = 0;
        } else if (i12 == 1) {
            i13 = 1;
        } else if (i12 == 2) {
            i13 = 2;
        } else if (i12 != 3) {
            i13 = 0;
        } else {
            i13 = 3;
        }
        if (i13 == 1) {
            str = AEFontType.FONT_FAMILY_BOLD;
        } else if (i13 != 3) {
            i15 = i13;
            str = fontFamily;
        } else {
            str = AEFontType.FONT_FAMILY_BOLD;
            i15 = 2;
        }
        Typeface typefaceC = c(context, i15, str);
        if (typefaceC != null) {
            return typefaceC;
        }
        switch (fontFamily.hashCode()) {
            case -1078030475:
                if (fontFamily.equals("medium")) {
                    result = Typeface.create("sans-serif-medium", i13);
                }
                break;
            case 3029637:
                if (fontFamily.equals(AEFontType.FONT_FAMILY_BOLD)) {
                    if (i13 != 2 && i13 != 3) {
                        i14 = 1;
                    }
                    result = Typeface.defaultFromStyle(i14);
                }
                break;
            case 3559065:
                if (fontFamily.equals(AEFontType.FONT_FAMILY_THIN)) {
                    result = Typeface.create("sans-serif-thin", i13);
                }
                break;
            case 93818879:
                if (fontFamily.equals(AEFontType.FONT_FAMILY_BLACK)) {
                    result = Typeface.create("sans-serif-black", i13);
                }
                break;
            case 102970646:
                if (fontFamily.equals("light")) {
                    result = Typeface.create("sans-serif-light", i13);
                }
                break;
            case 1086463900:
                if (fontFamily.equals(AEFontType.FONT_FAMILY_REGULAR)) {
                    result = Typeface.defaultFromStyle(i13);
                }
                break;
        }
        kotlin.jvm.internal.i.e(result, "result");
        return result;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Typeface b(@NotNull Context context, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672133986")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1672133986", new Object[]{this, context, str});
        }
        kotlin.jvm.internal.i.f(context, "context");
        boolean zEquals = AEFontType.FONT_FAMILY_BOLD.equals(str);
        if (str == null) {
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(zEquals ? 1 : 0);
            kotlin.jvm.internal.i.e(typefaceDefaultFromStyle, "defaultFromStyle(style)");
            return typefaceDefaultFromStyle;
        }
        v7.a.f71345c.getClass();
        Typeface typefaceD = v7.a.C1013a.d(context, zEquals ? 1 : 0, str);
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
                if (str.equals(AEFontType.FONT_FAMILY_THIN)) {
                    Typeface typefaceCreate2 = Typeface.create("sans-serif-thin", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate2, "create(\"sans-serif-thin\", style)");
                    return typefaceCreate2;
                }
                break;
            case 93818879:
                if (str.equals(AEFontType.FONT_FAMILY_BLACK)) {
                    Typeface typefaceCreate3 = Typeface.create("sans-serif-black", zEquals ? 1 : 0);
                    kotlin.jvm.internal.i.e(typefaceCreate3, "create(\"sans-serif-black\", style)");
                    return typefaceCreate3;
                }
                break;
            case 102970646:
                if (str.equals("light")) {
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
    public final Typeface c(@NotNull Context context, int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841416123")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-841416123", new Object[]{this, context, str, Integer.valueOf(i12)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        if (str == null) {
            return null;
        }
        if (i12 == 1) {
            str = AEFontType.FONT_FAMILY_BOLD;
            i12 = 0;
        } else if (i12 == 3) {
            str = AEFontType.FONT_FAMILY_BOLD;
            i12 = 2;
        }
        v7.a.f71345c.getClass();
        return v7.a.C1013a.d(context, i12, str);
    }
}
