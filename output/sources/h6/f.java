package h6;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements LineHeightSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54402a;

    public f(double d12) {
        this.f54402a = (int) d12;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i12, int i13, int i14, int i15, Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071428861")) {
            iSurgeon.surgeon$dispatch("-1071428861", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), fontMetricsInt});
            return;
        }
        int i16 = fontMetricsInt.descent;
        int i17 = i16 - fontMetricsInt.ascent;
        if (i17 <= 0) {
            return;
        }
        int i18 = this.f54402a;
        int iRound = Math.round(i16 * ((i18 * 1.0f) / i17));
        fontMetricsInt.descent = iRound;
        fontMetricsInt.ascent = iRound - i18;
    }
}
