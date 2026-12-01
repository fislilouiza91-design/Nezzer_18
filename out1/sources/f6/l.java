package f6;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.v;
import com.aliexpress.android.aeflash.health.w;
import com.aliexpress.android.aeflash.health.x;
import com.google.android.gms.internal.auth.u;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static StaticLayout a(CharSequence charSequence, int i10, TextPaint textPaint, int i11, Layout.Alignment alignment, float f10, boolean z10, TextUtils.TruncateAt truncateAt, int i12, int i13, u1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-276879932");
        Float fValueOf = Float.valueOf(1.0f);
        if (zSupport) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("-276879932", new Object[]{charSequence, 0, Integer.valueOf(i10), textPaint, Integer.valueOf(i11), alignment, fValueOf, Float.valueOf(f10), Boolean.valueOf(z10), truncateAt, Integer.valueOf(i12), Integer.valueOf(i13), iVar});
        }
        try {
            return m.a(charSequence, i10, textPaint, i11, alignment, f10, z10, truncateAt, i12, i13, iVar);
        } catch (Exception unused) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1419530783") ? (StaticLayout) iSurgeon2.surgeon$dispatch("1419530783", new Object[]{charSequence, 0, Integer.valueOf(i10), textPaint, Integer.valueOf(i11), alignment, fValueOf, Float.valueOf(f10), Boolean.valueOf(z10), truncateAt, Integer.valueOf(i12)}) : new StaticLayout(charSequence, 0, i10, textPaint, i11, alignment, 1.0f, f10, z10, truncateAt, i12);
        }
    }

    public static StaticLayout b(CharSequence charSequence, int i10, TextPaint textPaint, int i11, Layout.Alignment alignment, float f10, boolean z10, TextUtils.TruncateAt truncateAt, int i12, int i13, u1.i iVar) {
        boolean zBooleanValue;
        int lineStart;
        CharSequence charSequence2 = charSequence;
        Layout.Alignment alignment2 = alignment;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        int i14 = i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387938608")) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("1387938608", new Object[]{charSequence2, 0, Integer.valueOf(i10), textPaint, Integer.valueOf(i11), alignment2, Float.valueOf(1.0f), Float.valueOf(f10), Boolean.valueOf(z10), truncateAt2, Integer.valueOf(i12), Integer.valueOf(i14), iVar, 0, 0, 0, null, null});
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 23) {
            StaticLayout.Builder indents = x.a(w.a(v.a(u.a(com.aliexpress.android.aeflash.health.u.a(charSequence, i10, textPaint, i11).setAlignment(alignment2).setLineSpacing(f10, 1.0f).setIncludePad(z10), truncateAt2).setEllipsizedWidth(i12).setMaxLines(i14), m.b(iVar)))).setIndents(null, null);
            if (i15 >= 26) {
                indents.setJustificationMode(0);
            }
            return indents.build();
        }
        StaticLayout staticLayoutA = a(charSequence, i10, textPaint, i11, alignment, f10, z10, truncateAt, i12, i13, iVar);
        if (i14 > 0) {
            StaticLayout staticLayoutA2 = staticLayoutA;
            int i16 = i10;
            while (staticLayoutA2.getLineCount() > i14 && (lineStart = staticLayoutA2.getLineStart(i14)) < i16) {
                int i17 = lineStart;
                while (i17 > 0 && Character.isSpace(charSequence2.charAt(i17 - 1))) {
                    i17--;
                }
                StaticLayout staticLayoutA3 = a(charSequence2, i17, textPaint, i11, alignment2, f10, z10, truncateAt2, i12, i14, iVar);
                int i18 = i17;
                CharSequence charSequence3 = charSequence2;
                if (staticLayoutA3.getLineCount() < i14 || staticLayoutA3.getEllipsisCount(i14 - 1) != 0) {
                    staticLayoutA2 = staticLayoutA3;
                } else {
                    String str = ((Object) charSequence3.subSequence(0, i18)) + " …";
                    staticLayoutA2 = a(str, str.length(), textPaint, i11, alignment, f10, z10, truncateAt, i12, i14, iVar);
                }
                charSequence2 = charSequence;
                alignment2 = alignment;
                truncateAt2 = truncateAt;
                i14 = i13;
                i16 = i18;
            }
            staticLayoutA = staticLayoutA2;
        }
        do {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "1796058062")) {
                int lineStart2 = staticLayoutA.getLineStart(0);
                int lineCount = staticLayoutA.getLineCount();
                int i19 = 0;
                while (true) {
                    if (i19 < lineCount) {
                        int lineEnd = staticLayoutA.getLineEnd(i19);
                        if (lineEnd < lineStart2) {
                            try {
                                Field declaredField = StaticLayout.class.getDeclaredField("mLines");
                                declaredField.setAccessible(true);
                                Field declaredField2 = StaticLayout.class.getDeclaredField("mColumns");
                                declaredField2.setAccessible(true);
                                int[] iArr = (int[]) declaredField.get(staticLayoutA);
                                int i20 = declaredField2.getInt(staticLayoutA);
                                for (int i21 = 0; i21 < i20; i21++) {
                                    int i22 = (i20 * i19) + i21;
                                    int i23 = i22 + i20;
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "244793737")) {
                                        iSurgeon3.surgeon$dispatch("244793737", new Object[]{iArr, Integer.valueOf(i22), Integer.valueOf(i23)});
                                    } else {
                                        int i24 = iArr[i22];
                                        iArr[i22] = iArr[i23];
                                        iArr[i23] = i24;
                                    }
                                }
                                zBooleanValue = false;
                                break;
                            } catch (Exception unused) {
                                zBooleanValue = true;
                                break;
                            }
                        }
                        i19++;
                        lineStart2 = lineEnd;
                    }
                    zBooleanValue = true;
                    break;
                    break;
                }
            } else {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1796058062", new Object[]{staticLayoutA})).booleanValue();
            }
        } while (!zBooleanValue);
        return staticLayoutA;
    }
}
