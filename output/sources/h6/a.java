package h6;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance, Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f6.d f54390a;

    public final f6.d a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-612915700") ? (f6.d) iSurgeon.surgeon$dispatch("-612915700", new Object[]{this}) : this.f54390a;
    }

    public final boolean b(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209187050")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1209187050", new Object[]{this, view})).booleanValue();
        }
        f6.d dVar = this.f54390a;
        if (dVar != null) {
            return dVar.onLongClick(view);
        }
        return false;
    }

    public final void c(f6.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769240602")) {
            iSurgeon.surgeon$dispatch("769240602", new Object[]{this, dVar});
        } else {
            this.f54390a = dVar;
        }
    }

    @NonNull
    public final Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443049642")) {
            return iSurgeon.surgeon$dispatch("-1443049642", new Object[]{this});
        }
        a aVar = new a();
        aVar.f54390a = this.f54390a;
        return aVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690943627")) {
            iSurgeon.surgeon$dispatch("-1690943627", new Object[]{this, textPaint});
        }
    }
}
