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
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ long b;
    public final /* synthetic */ AEUGLottie.a c;

    public c(HashMap map, long j, AEUGLottie.a aVar) {
        this.a = map;
        this.b = j;
        this.c = aVar;
    }

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754307905")) {
            iSurgeon.surgeon$dispatch("1754307905", new Object[]{this, str});
            return;
        }
        i.f(str, "reason");
        this.c.a(str);
        HashMap map = this.a;
        map.put("error", str);
        j.e("AEUGLottie_preload_failed", map);
    }

    public final void b(@Nullable LottieDrawable lottieDrawable, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1822843787")) {
            iSurgeon.surgeon$dispatch("1822843787", new Object[]{this, lottieDrawable, Boolean.valueOf(z)});
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - this.b);
        HashMap map = this.a;
        map.put("time_cost", strValueOf);
        this.c.b((Object) null);
        map.put("isCache", String.valueOf(z));
        j.e("AEUGLottie_preload_success", map);
    }
}
