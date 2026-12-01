package s20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final void a(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "950998519")) {
            iSurgeon.surgeon$dispatch("950998519", new Object[]{this, str, Integer.valueOf(i), str2, str3, str4});
            return;
        }
        i.f(str, "key");
        i.f(str4, "components");
        try {
            ke.i.u("components_cache", i0.k(new Pair[]{new Pair("biz_type", str), new Pair("hit_cache_type", String.valueOf(i)), new Pair("hash_local", str2), new Pair("hash_remote", str3), new Pair("components", str4)}));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
