package f6;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.csv.CsvReader;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Constructor f52710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f52711b;

    public static StaticLayout a(CharSequence charSequence, int i12, TextPaint textPaint, int i13, Layout.Alignment alignment, float f12, boolean z12, TextUtils.TruncateAt truncateAt, int i14, int i15, u1.i iVar) throws Exception {
        char c12;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-523548933");
        Float fValueOf = Float.valueOf(1.0f);
        if (zSupport) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("-523548933", new Object[]{charSequence, 0, Integer.valueOf(i12), textPaint, Integer.valueOf(i13), alignment, fValueOf, Float.valueOf(f12), Boolean.valueOf(z12), truncateAt, Integer.valueOf(i14), Integer.valueOf(i15), iVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-834886622")) {
            c12 = CsvReader.Letters.FORM_FEED;
            iSurgeon2.surgeon$dispatch("-834886622", new Object[0]);
        } else {
            c12 = CsvReader.Letters.FORM_FEED;
            if (!f52711b) {
                f52711b = true;
                try {
                    Class cls = Integer.TYPE;
                    Class cls2 = Float.TYPE;
                    Constructor constructor = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                    constructor.setAccessible(true);
                    f52710a = constructor;
                } catch (NoSuchMethodException unused) {
                }
            }
        }
        try {
            Constructor constructor2 = f52710a;
            if (constructor2 == null) {
                return new StaticLayout(charSequence, 0, i12, textPaint, i13, alignment, 1.0f, f12, z12, truncateAt, i14);
            }
            Integer numValueOf = Integer.valueOf(i12);
            Integer numValueOf2 = Integer.valueOf(i13);
            TextDirectionHeuristic textDirectionHeuristicB = b(iVar);
            Float fValueOf2 = Float.valueOf(f12);
            Boolean boolValueOf = Boolean.valueOf(z12);
            Integer numValueOf3 = Integer.valueOf(i14);
            Integer numValueOf4 = Integer.valueOf(i15);
            Object[] objArr = new Object[13];
            objArr[0] = charSequence;
            objArr[1] = 0;
            objArr[2] = numValueOf;
            objArr[3] = textPaint;
            objArr[4] = numValueOf2;
            objArr[5] = alignment;
            objArr[6] = textDirectionHeuristicB;
            objArr[7] = fValueOf;
            objArr[8] = fValueOf2;
            objArr[9] = boolValueOf;
            objArr[10] = truncateAt;
            objArr[11] = numValueOf3;
            objArr[c12] = numValueOf4;
            return (StaticLayout) constructor2.newInstance(objArr);
        } catch (Exception e12) {
            if (e12.getMessage().contains("utext_close")) {
                return new StaticLayout(charSequence, 0, i12, textPaint, i13, alignment, 1.0f, f12, z12, truncateAt, i14);
            }
            throw e12;
        }
    }

    public static TextDirectionHeuristic b(u1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099041098")) {
            return (TextDirectionHeuristic) iSurgeon.surgeon$dispatch("1099041098", new Object[]{iVar});
        }
        if (iVar == u1.j.f70204a) {
            return TextDirectionHeuristics.LTR;
        }
        if (iVar == u1.j.f70205b) {
            return TextDirectionHeuristics.RTL;
        }
        if (iVar == u1.j.f70206c) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (iVar == u1.j.f70207d) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (iVar == u1.j.f70208e) {
            return TextDirectionHeuristics.ANYRTL_LTR;
        }
        return iVar == u1.j.f.f70213b ? TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }
}
