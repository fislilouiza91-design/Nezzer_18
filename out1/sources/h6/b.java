package h6;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends ClickableSpan implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f6.b f13655a;

    public final f6.b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1775376428") ? (f6.b) iSurgeon.surgeon$dispatch("-1775376428", new Object[]{this}) : this.f13655a;
    }

    public final void b(f6.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483597542")) {
            iSurgeon.surgeon$dispatch("-1483597542", new Object[]{this, bVar});
        } else {
            this.f13655a = bVar;
        }
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383197212")) {
            return iSurgeon.surgeon$dispatch("-383197212", new Object[]{this});
        }
        b bVar = new b();
        bVar.f13655a = this.f13655a;
        return bVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433106672")) {
            iSurgeon.surgeon$dispatch("-1433106672", new Object[]{this, view});
            return;
        }
        f6.b bVar = this.f13655a;
        if (bVar != null) {
            bVar.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083677863")) {
            iSurgeon.surgeon$dispatch("1083677863", new Object[]{this, textPaint});
        }
    }
}
