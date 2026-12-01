package h6;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends CharacterStyle implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13684c;

    public i(int i10, int i11, int i12) {
        this.f13682a = i10;
        this.f13683b = i11;
        this.f13684c = i12;
    }

    public final int a(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554883300")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1554883300", new Object[]{this, paint})).intValue();
        }
        int i10 = this.f13682a;
        int i11 = this.f13683b;
        int i12 = (((i11 - i10) / 2) - i11) + this.f13684c;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (int) ((((fontMetrics.descent - fontMetrics.ascent) / 2.0f) - fontMetrics.bottom) - i12);
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927449312")) {
            return iSurgeon.surgeon$dispatch("-1927449312", new Object[]{this});
        }
        i iVar = new i();
        iVar.f13682a = this.f13682a;
        iVar.f13683b = this.f13683b;
        return iVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112923371")) {
            iSurgeon.surgeon$dispatch("2112923371", new Object[]{this, textPaint});
        } else {
            textPaint.baselineShift = a(textPaint);
        }
    }
}
