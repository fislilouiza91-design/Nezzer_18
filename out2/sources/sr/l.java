package sr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final boolean a(@NotNull Uri uri) {
        boolean zEquals = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96587272")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-96587272", new Object[]{uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        try {
            zEquals = "ssr".equals(er.a.a.j(uri));
            Result.constructor-impl(kotlin.l.a);
            return zEquals;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return zEquals;
        }
    }
}
