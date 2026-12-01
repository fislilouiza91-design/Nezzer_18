package af;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f520b = new c();

    @NonNull
    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "623916690") ? (c) iSurgeon.surgeon$dispatch("623916690", new Object[0]) : f520b;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-947173256") ? (String) iSurgeon.surgeon$dispatch("-947173256", new Object[]{this}) : "HomePageLaunchSignature";
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981631719")) {
            iSurgeon.surgeon$dispatch("1981631719", new Object[]{this, messageDigest});
        }
    }
}
