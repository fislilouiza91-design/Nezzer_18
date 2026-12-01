package h6;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends CharacterStyle implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13686b;

    public k(int i10, int i11) {
        this.f13685a = i10;
        this.f13686b = i11;
    }

    public final int a(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1291491152") ? ((Integer) iSurgeon.surgeon$dispatch("-1291491152", new Object[]{this, paint})).intValue() : -(paint.getFontMetricsInt().ascent - this.f13685a);
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1151205964") ? iSurgeon.surgeon$dispatch("-1151205964", new Object[]{this}) : new k(this.f13685a, this.f13686b);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151588567")) {
            iSurgeon.surgeon$dispatch("1151588567", new Object[]{this, textPaint});
        } else {
            textPaint.baselineShift = a(textPaint);
        }
    }
}
