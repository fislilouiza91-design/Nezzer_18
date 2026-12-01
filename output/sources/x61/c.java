package x61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f72836a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, String> f72837b = new ConcurrentHashMap<>();

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1747239187") ? (String) iSurgeon.surgeon$dispatch("1747239187", new Object[]{this, "userAdsPermission"}) : f72837b.get("userAdsPermission");
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221343957")) {
            iSurgeon.surgeon$dispatch("-221343957", new Object[]{this, "userAdsPermission", str});
        } else {
            f72837b.put("userAdsPermission", str);
        }
    }
}
