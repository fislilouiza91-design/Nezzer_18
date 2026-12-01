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
    public final float f13661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f13662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13664d;

    public d(float f10, float f11, float f12, int i10) {
        this.f13663c = f10;
        this.f13661a = f11;
        this.f13662b = f12;
        this.f13664d = i10;
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1914743172") ? iSurgeon.surgeon$dispatch("-1914743172", new Object[]{this}) : new d(this.f13663c, this.f13661a, this.f13662b, this.f13664d);
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746968817")) {
            iSurgeon.surgeon$dispatch("-746968817", new Object[]{this, textPaint});
        } else {
            textPaint.setShadowLayer(this.f13663c, this.f13661a, this.f13662b, this.f13664d);
        }
    }
}
