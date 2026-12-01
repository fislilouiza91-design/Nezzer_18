package f6;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static StaticLayout a(CharSequence charSequence, int i12, TextPaint textPaint, int i13, Layout.Alignment alignment, float f12, boolean z12, TextUtils.TruncateAt truncateAt, int i14, int i15, u1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-276879932");
        Float fValueOf = Float.valueOf(1.0f);
        if (zSupport) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("-276879932", new Object[]{charSequence, 0, Integer.valueOf(i12), textPaint, Integer.valueOf(i13), alignment, fValueOf, Float.valueOf(f12), Boolean.valueOf(z12), truncateAt, Integer.valueOf(i14), Integer.valueOf(i15), iVar});
        }
        try {
            return m.a(charSequence, i12, textPaint, i13, alignment, f12, z12, truncateAt, i14, i15, iVar);
        } catch (Exception unused) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1419530783") ? (StaticLayout) iSurgeon2.surgeon$dispatch("1419530783", new Object[]{charSequence, 0, Integer.valueOf(i12), textPaint, Integer.valueOf(i13), alignment, fValueOf, Float.valueOf(f12), Boolean.valueOf(z12), truncateAt, Integer.valueOf(i14)}) : new StaticLayout(charSequence, 0, i12, textPaint, i13, alignment, 1.0f, f12, z12, truncateAt, i14);
        }
    }

    public static StaticLayout b(CharSequence charSequence, int i12, TextPaint textPaint, int i13, Layout.Alignment alignment, float f12, boolean z12, TextUtils.TruncateAt truncateAt, int i14, int i15, u1.i iVar) {
        boolean zBooleanValue;
        int lineStart;
        CharSequence charSequence2 = charSequence;
        Layout.Alignment alignment2 = alignment;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        int i16 = i15;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387938608")) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("1387938608", new Object[]{charSequence2, 0, Integer.valueOf(i12), textPaint, Integer.valueOf(i13), alignment2, Float.valueOf(1.0f), Float.valueOf(f12), Boolean.valueOf(z12), truncateAt2, Integer.valueOf(i14), Integer.valueOf(i16), iVar, 0, 0, 0, null, null});
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 23) {
            StaticLayout.Builder indents = StaticLayout.Builder.obtain(charSequence, 0, i12, textPaint, i13).setAlignment(alignment2).setLineSpacing(f12, 1.0f).setIncludePad(z12).setEllipsize(truncateAt2).setEllipsizedWidth(i14).setMaxLines(i16).setTextDirection(m.b(iVar)).setBreakStrategy(0).setHyphenationFrequency(0).setIndents(null, null);
            if (i17 >= 26) {
                indents.setJustificationMode(0);
            }
            return indents.build();
        }
        StaticLayout staticLayoutA = a(charSequence, i12, textPaint, i13, alignment, f12, z12, truncateAt, i14, i15, iVar);
        if (i16 > 0) {
            StaticLayout staticLayoutA2 = staticLayoutA;
            int i18 = i12;
            while (staticLayoutA2.getLineCount() > i16 && (lineStart = staticLayoutA2.getLineStart(i16)) < i18) {
                int i19 = lineStart;
                while (i19 > 0 && Character.isSpace(charSequence2.charAt(i19 - 1))) {
                    i19--;
                }
                StaticLayout staticLayoutA3 = a(charSequence2, i19, textPaint, i13, alignment2, f12, z12, truncateAt2, i14, i16, iVar);
                int i22 = i19;
                CharSequence charSequence3 = charSequence2;
                if (staticLayoutA3.getLineCount() < i16 || staticLayoutA3.getEllipsisCount(i16 - 1) != 0) {
                    staticLayoutA2 = staticLayoutA3;
                } else {
                    String str = ((Object) charSequence3.subSequence(0, i22)) + " …";
                    staticLayoutA2 = a(str, str.length(), textPaint, i13, alignment, f12, z12, truncateAt, i14, i16, iVar);
                }
                charSequence2 = charSequence;
                alignment2 = alignment;
                truncateAt2 = truncateAt;
                i16 = i15;
                i18 = i22;
            }
            staticLayoutA = staticLayoutA2;
        }
        do {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "1796058062")) {
                int lineStart2 = staticLayoutA.getLineStart(0);
                int lineCount = staticLayoutA.getLineCount();
                int i23 = 0;
                while (true) {
                    if (i23 < lineCount) {
                        int lineEnd = staticLayoutA.getLineEnd(i23);
                        if (lineEnd < lineStart2) {
                            try {
                                Field declaredField = StaticLayout.class.getDeclaredField("mLines");
                                declaredField.setAccessible(true);
                                Field declaredField2 = StaticLayout.class.getDeclaredField("mColumns");
                                declaredField2.setAccessible(true);
                                int[] iArr = (int[]) declaredField.get(staticLayoutA);
                                int i24 = declaredField2.getInt(staticLayoutA);
                                for (int i25 = 0; i25 < i24; i25++) {
                                    int i26 = (i24 * i23) + i25;
                                    int i27 = i26 + i24;
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "244793737")) {
                                        iSurgeon3.surgeon$dispatch("244793737", new Object[]{iArr, Integer.valueOf(i26), Integer.valueOf(i27)});
                                    } else {
                                        int i28 = iArr[i26];
                                        iArr[i26] = iArr[i27];
                                        iArr[i27] = i28;
                                    }
                                }
                                zBooleanValue = false;
                                break;
                            } catch (Exception unused) {
                                zBooleanValue = true;
                                break;
                            }
                        }
                        i23++;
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
