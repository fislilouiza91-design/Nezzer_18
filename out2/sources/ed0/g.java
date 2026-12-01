package ed0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final ConcurrentHashMap<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1335029571") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("1335029571", new Object[]{this}) : g.b;
        }

        @JvmStatic
        public final void b(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "595707286")) {
                iSurgeon.surgeon$dispatch("595707286", new Object[]{this, str, str2});
                return;
            }
            i.f(str2, "value");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            g.b.put(str, str2);
        }
    }

    @JvmStatic
    public static final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141365090")) {
            iSurgeon.surgeon$dispatch("-141365090", new Object[]{"urlConvertOpt", str});
        } else {
            a.b("urlConvertOpt", str);
        }
    }
}
