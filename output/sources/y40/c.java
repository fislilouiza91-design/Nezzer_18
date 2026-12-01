package y40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.windvane.plugin.AEWVVideo;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEWVVideo.b f73749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f73750b;

    public c(AEWVVideo.b bVar, String str) {
        this.f73749a = bVar;
        this.f73750b = str;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334312859")) {
            iSurgeon.surgeon$dispatch("334312859", new Object[]{this});
        } else {
            this.f73749a.d(this.f73750b);
        }
    }

    public final void b(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284310945")) {
            iSurgeon.surgeon$dispatch("-1284310945", new Object[]{this, Float.valueOf(f12)});
        } else {
            i.l(Float.valueOf(f12), "VideoCompress progress: ");
            this.f73749a.c(f12);
        }
    }
}
