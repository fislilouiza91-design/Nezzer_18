package h40;

import ah.g;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEApp a;

    @Nullable
    public Vibrator b;

    public f(@NotNull AEApp aEApp) {
        i.f(aEApp, "context");
        this.a = aEApp;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315188757")) {
            iSurgeon.surgeon$dispatch("1315188757", new Object[]{this});
            return;
        }
        try {
            l lVar = null;
            if (this.b == null) {
                Object systemService = this.a.getSystemService("vibrator");
                this.b = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                long[] jArr = {600, 200, 100};
                Vibrator vibrator = this.b;
                if (vibrator != null) {
                    g.c(vibrator, VibrationEffect.createWaveform(jArr, -1));
                    lVar = l.a;
                }
            } else {
                Vibrator vibrator2 = this.b;
                if (vibrator2 != null) {
                    vibrator2.vibrate(600L);
                    lVar = l.a;
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
