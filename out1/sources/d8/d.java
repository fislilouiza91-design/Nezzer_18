package d8;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f12863a;

    public d(c cVar) {
        this.f12863a = cVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(@Nullable View view, @NotNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301725023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-301725023", new Object[]{this, view, motionEvent})).booleanValue();
        }
        kotlin.jvm.internal.i.f(motionEvent, "event");
        if (motionEvent.getAction() == 2) {
            Object systemService = com.aidc.immortal.a.f6247a.getSystemService("input_method");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            c cVar = this.f12863a;
            ((InputMethodManager) systemService).hideSoftInputFromWindow(cVar.f12848b.getWindowToken(), 0);
            c.a aVarH = cVar.h();
            if (aVarH != null) {
                aVarH.a();
            }
        }
        return false;
    }
}
