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
    public int f54418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54420c;

    public i(int i12, int i13, int i14) {
        this.f54418a = i12;
        this.f54419b = i13;
        this.f54420c = i14;
    }

    public final int a(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554883300")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1554883300", new Object[]{this, paint})).intValue();
        }
        int i12 = this.f54418a;
        int i13 = this.f54419b;
        int i14 = (((i13 - i12) / 2) - i13) + this.f54420c;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (int) ((((fontMetrics.descent - fontMetrics.ascent) / 2.0f) - fontMetrics.bottom) - i14);
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927449312")) {
            return iSurgeon.surgeon$dispatch("-1927449312", new Object[]{this});
        }
        i iVar = new i();
        iVar.f54418a = this.f54418a;
        iVar.f54419b = this.f54419b;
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
