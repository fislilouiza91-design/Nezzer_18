package ol0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ke.f f64892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final HashSet<String> f64893b = new HashSet<>(30);

    public b(@Nullable ke.f fVar) {
        this.f64892a = fVar;
    }

    public final void a(@NotNull String uniFloorKey, @NotNull String str, @Nullable String str2, @NotNull HashMap args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912963717")) {
            iSurgeon.surgeon$dispatch("912963717", new Object[]{this, uniFloorKey, str, str2, args});
            return;
        }
        kotlin.jvm.internal.i.f(uniFloorKey, "uniFloorKey");
        kotlin.jvm.internal.i.f(args, "args");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uniFloorKey);
        sb2.append(str);
        ke.f fVar = this.f64892a;
        sb2.append(fVar != null ? Integer.valueOf(fVar.hashCode()) : null);
        String string = sb2.toString();
        HashSet<String> hashSet = this.f64893b;
        if (hashSet.contains(string)) {
            return;
        }
        hashSet.add(string);
        c.c(this.f64892a, str, args, str2, null, 16);
    }
}
