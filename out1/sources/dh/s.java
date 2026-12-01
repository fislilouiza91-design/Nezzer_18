package dh;

import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final s f12946a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f12947b;

    @MainThread
    public final void a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373450698")) {
            iSurgeon.surgeon$dispatch("-373450698", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        qr0.l lVarO = tr0.a.a.o();
        if ((lVarO != null && lVarO.u()) || f12947b) {
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        if (z10) {
            try {
                new WebView(aEApp);
            } catch (RuntimeException unused) {
                return;
            }
        }
        try {
            wj1.a.e(aEApp, false);
        } catch (Exception unused2) {
        }
        f12947b = true;
    }
}
