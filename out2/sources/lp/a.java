package lp;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.alivfssdk.cache.IAVFSCache;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements qr.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0159a b = new C0159a();

    @Nullable
    public IAVFSCache a;

    /* JADX INFO: renamed from: lp.a$a, reason: collision with other inner class name */
    public static final class C0159a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1223257931")) {
                return (String) iSurgeon.surgeon$dispatch("-1223257931", new Object[]{this, uri});
            }
            String scheme = uri.getScheme();
            String host = uri.getHost();
            int port = uri.getPort();
            if (scheme == null) {
                scheme = InitSecurityBridge.BLANK_STRING;
            }
            if (host == null) {
                host = InitSecurityBridge.BLANK_STRING;
            }
            String lowerCase = scheme.toLowerCase();
            i.e(lowerCase, "this as java.lang.String).toLowerCase()");
            String lowerCase2 = host.toLowerCase();
            i.e(lowerCase2, "this as java.lang.String).toLowerCase()");
            if (port == -1) {
                if ("http".equals(lowerCase)) {
                    port = 80;
                } else if ("https".equals(lowerCase)) {
                    port = 443;
                }
            }
            return "pha" + com.aliexpress.adc.utils.i.a(String.format("%s/%s/%s", Arrays.copyOf(new Object[]{lowerCase, lowerCase2, Integer.valueOf(port)}, 3)));
        }
    }

    @Override // qr.a
    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145839505")) {
            return (String) iSurgeon.surgeon$dispatch("-2145839505", new Object[]{this, str});
        }
        if (d()) {
            IAVFSCache iAVFSCache = this.a;
            Object objObjectForKey = iAVFSCache != null ? iAVFSCache.objectForKey(str) : null;
            if (objObjectForKey instanceof String) {
                return (String) objObjectForKey;
            }
        }
        return null;
    }

    @Override // qr.a
    public final boolean b(@NotNull String str, @NotNull String str2) {
        IAVFSCache iAVFSCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647699117")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-647699117", new Object[]{this, str, str2})).booleanValue();
        }
        if (!d() || (iAVFSCache = this.a) == null) {
            return false;
        }
        return iAVFSCache.setObjectForKey(str, str2);
    }

    @Override // qr.a
    public final boolean c(@NotNull String str) {
        IAVFSCache iAVFSCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654480751")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-654480751", new Object[]{this, str})).booleanValue();
        }
        if (!d() || (iAVFSCache = this.a) == null) {
            return false;
        }
        return iAVFSCache.removeObjectForKey(str);
    }

    @Override // qr.a
    public final boolean clear() {
        IAVFSCache iAVFSCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578855879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1578855879", new Object[]{this})).booleanValue();
        }
        return d() && (iAVFSCache = this.a) != null && iAVFSCache.removeAllObject();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467527474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1467527474", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
