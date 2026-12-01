package h6;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements LineHeightSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13666a;

    public f(double d10) {
        this.f13666a = (int) d10;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071428861")) {
            iSurgeon.surgeon$dispatch("-1071428861", new Object[]{this, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), fontMetricsInt});
            return;
        }
        int i14 = fontMetricsInt.descent;
        int i15 = i14 - fontMetricsInt.ascent;
        if (i15 <= 0) {
            return;
        }
        int i16 = this.f13666a;
        int iRound = Math.round(i14 * ((i16 * 1.0f) / i15));
        fontMetricsInt.descent = iRound;
        fontMetricsInt.ascent = iRound - i16;
    }
}
