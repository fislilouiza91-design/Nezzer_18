package hr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import dr.g;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145845833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1145845833", new Object[]{this, gVar})).booleanValue();
        }
        return j.a.g(true) && w.u(gVar.f(), "www.aliexpress.com/ssr", false) && i.a(gVar.e().getHost(), "www.aliexpress.com");
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051767343") ? (String) iSurgeon.surgeon$dispatch("-1051767343", new Object[]{this}) : "pre_env_host";
    }

    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        Uri uriBuild;
        Throwable th;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268523519")) {
            return (Uri) iSurgeon.surgeon$dispatch("-1268523519", new Object[]{this, gVar});
        }
        Uri uriE = gVar.e();
        try {
            uriBuild = uriE.buildUpon().authority("pre-www.aliexpress.com").build();
            i.e(uriBuild, "uri.buildUpon()\n        …\n                .build()");
            try {
                Result.constructor-impl(l.a);
                return uriBuild;
            } catch (Throwable th2) {
                th = th2;
                Result.constructor-impl(kotlin.g.a(th));
                return uriBuild;
            }
        } catch (Throwable th3) {
            uriBuild = uriE;
            th = th3;
        }
    }
}
