package kt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import wt.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(long j, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539922862")) {
            iSurgeon.surgeon$dispatch("539922862", new Object[]{this, str, str2, Long.valueOf(j)});
            return;
        }
        i.f(str, "biz");
        i.f(str2, "protocol");
        try {
            if (d.a.k() && !str.equals(ManifestProperty.FetchType.DEFAULT)) {
                ke.i.u("anc_parse", i0.k(new Pair[]{new Pair("bizType", str), new Pair("parseTime", String.valueOf(j / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC))), new Pair("protocol", str2)}));
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
