package f6;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Constructor f13321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f13322b;

    public static StaticLayout a(CharSequence charSequence, int i10, TextPaint textPaint, int i11, Layout.Alignment alignment, float f10, boolean z10, TextUtils.TruncateAt truncateAt, int i12, int i13, u1.i iVar) throws Exception {
        char c10;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-523548933");
        Float fValueOf = Float.valueOf(1.0f);
        if (zSupport) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("-523548933", new Object[]{charSequence, 0, Integer.valueOf(i10), textPaint, Integer.valueOf(i11), alignment, fValueOf, Float.valueOf(f10), Boolean.valueOf(z10), truncateAt, Integer.valueOf(i12), Integer.valueOf(i13), iVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-834886622")) {
            c10 = '\f';
            iSurgeon2.surgeon$dispatch("-834886622", new Object[0]);
        } else {
            c10 = '\f';
            if (!f13322b) {
                f13322b = true;
                try {
                    Class cls = Integer.TYPE;
                    Class cls2 = Float.TYPE;
                    Constructor constructor = StaticLayout.class.getConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                    constructor.setAccessible(true);
                    f13321a = constructor;
                } catch (NoSuchMethodException unused) {
                }
            }
        }
        try {
            Constructor constructor2 = f13321a;
            if (constructor2 == null) {
                return new StaticLayout(charSequence, 0, i10, textPaint, i11, alignment, 1.0f, f10, z10, truncateAt, i12);
            }
            Integer numValueOf = Integer.valueOf(i10);
            Integer numValueOf2 = Integer.valueOf(i11);
            TextDirectionHeuristic textDirectionHeuristicB = b(iVar);
            Float fValueOf2 = Float.valueOf(f10);
            Boolean boolValueOf = Boolean.valueOf(z10);
            Integer numValueOf3 = Integer.valueOf(i12);
            Integer numValueOf4 = Integer.valueOf(i13);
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
            objArr[c10] = numValueOf4;
            return (StaticLayout) constructor2.newInstance(objArr);
        } catch (Exception e10) {
            if (e10.getMessage().contains("utext_close")) {
                return new StaticLayout(charSequence, 0, i10, textPaint, i11, alignment, 1.0f, f10, z10, truncateAt, i12);
            }
            throw e10;
        }
    }

    public static TextDirectionHeuristic b(u1.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099041098")) {
            return (TextDirectionHeuristic) iSurgeon.surgeon$dispatch("1099041098", new Object[]{iVar});
        }
        if (iVar == u1.j.f16301a) {
            return TextDirectionHeuristics.LTR;
        }
        if (iVar == u1.j.f16302b) {
            return TextDirectionHeuristics.RTL;
        }
        if (iVar == u1.j.f16303c) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (iVar == u1.j.f16304d) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (iVar == u1.j.f16305e) {
            return TextDirectionHeuristics.ANYRTL_LTR;
        }
        return iVar == u1.j.f.f16310b ? TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }
}
