package h6;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends CharacterStyle implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13681b;

    public h(int i10, int i11) {
        this.f13680a = i10;
        this.f13681b = i11;
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367446390") ? iSurgeon.surgeon$dispatch("-1367446390", new Object[]{this}) : new k(this.f13680a, this.f13681b);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847865537")) {
            iSurgeon.surgeon$dispatch("1847865537", new Object[]{this, textPaint});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            textPaint.baselineShift = InstrumentAPI.support(iSurgeon2, "-1181741562") ? ((Integer) iSurgeon2.surgeon$dispatch("-1181741562", new Object[]{this, textPaint})).intValue() : this.f13681b - textPaint.getFontMetricsInt().descent;
        }
    }
}
