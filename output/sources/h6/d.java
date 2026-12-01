package h6;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends CharacterStyle implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f54397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f54398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f54399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54400d;

    public d(float f12, float f13, float f14, int i12) {
        this.f54399c = f12;
        this.f54397a = f13;
        this.f54398b = f14;
        this.f54400d = i12;
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1914743172") ? iSurgeon.surgeon$dispatch("-1914743172", new Object[]{this}) : new d(this.f54399c, this.f54397a, this.f54398b, this.f54400d);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746968817")) {
            iSurgeon.surgeon$dispatch("-746968817", new Object[]{this, textPaint});
        } else {
            textPaint.setShadowLayer(this.f54399c, this.f54397a, this.f54398b, this.f54400d);
        }
    }
}
