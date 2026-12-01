package qs;

import aj1.j;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.windvane.plugin.AEUGLottie;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f66729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f66730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AEUGLottie.a f66731c;

    public c(HashMap map, long j12, AEUGLottie.a aVar) {
        this.f66729a = map;
        this.f66730b = j12;
        this.f66731c = aVar;
    }

    public final void a(@NotNull String reason) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754307905")) {
            iSurgeon.surgeon$dispatch("1754307905", new Object[]{this, reason});
            return;
        }
        i.f(reason, "reason");
        this.f66731c.a(reason);
        HashMap map = this.f66729a;
        map.put("error", reason);
        j.e("AEUGLottie_preload_failed", map);
    }

    public final void b(@Nullable LottieDrawable lottieDrawable, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822843787")) {
            iSurgeon.surgeon$dispatch("1822843787", new Object[]{this, lottieDrawable, Boolean.valueOf(z12)});
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - this.f66730b);
        HashMap map = this.f66729a;
        map.put("time_cost", strValueOf);
        this.f66731c.b(null);
        map.put("isCache", String.valueOf(z12));
        j.e("AEUGLottie_preload_success", map);
    }
}
