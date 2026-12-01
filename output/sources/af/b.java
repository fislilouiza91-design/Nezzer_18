package af;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f519b = new b();

    @NonNull
    public static b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1902986748") ? (b) iSurgeon.surgeon$dispatch("-1902986748", new Object[0]) : f519b;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695896477") ? (String) iSurgeon.surgeon$dispatch("-695896477", new Object[]{this}) : "GifSignature";
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129696622")) {
            iSurgeon.surgeon$dispatch("-2129696622", new Object[]{this, messageDigest});
        }
    }
}
