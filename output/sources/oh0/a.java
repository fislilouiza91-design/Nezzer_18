package oh0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends MetricAffectingSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Typeface f64306a;

    public a(@NotNull Typeface typeface) {
        this.f64306a = typeface;
    }

    public final void a(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461745225")) {
            iSurgeon.surgeon$dispatch("1461745225", new Object[]{this, textPaint});
            return;
        }
        textPaint.setTypeface(this.f64306a);
        textPaint.setFakeBoldText(false);
        textPaint.setTextSkewX(0.0f);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517495878")) {
            iSurgeon.surgeon$dispatch("1517495878", new Object[]{this, textPaint});
        } else {
            i.f(textPaint, "textPaint");
            a(textPaint);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457795684")) {
            iSurgeon.surgeon$dispatch("457795684", new Object[]{this, textPaint});
        } else {
            i.f(textPaint, "textPaint");
            a(textPaint);
        }
    }
}
