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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f52138a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, String> f52139b = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final ConcurrentHashMap<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1335029571") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("1335029571", new Object[]{this}) : g.f52139b;
        }

        @JvmStatic
        public final void b(@NotNull String str, @NotNull String value) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "595707286")) {
                iSurgeon.surgeon$dispatch("595707286", new Object[]{this, str, value});
                return;
            }
            i.f(value, "value");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(value)) {
                return;
            }
            g.f52139b.put(str, value);
        }
    }

    @JvmStatic
    public static final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141365090")) {
            iSurgeon.surgeon$dispatch("-141365090", new Object[]{"urlConvertOpt", str});
        } else {
            f52138a.b("urlConvertOpt", str);
        }
    }
}
