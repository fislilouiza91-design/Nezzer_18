package pp;

import android.taobao.windvane.extra.uc.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.INetworkDelegate;
import com.uc.webview.export.extension.U4Engine;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @NotNull
        public static final LinkedHashMap b = new LinkedHashMap();

        /* JADX INFO: renamed from: pp.i$a$a, reason: collision with other inner class name */
        public static final class C0183a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final long a = System.currentTimeMillis();
            public long b;
            public long c;

            public final void a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1114625904")) {
                    iSurgeon.surgeon$dispatch("-1114625904", new Object[]{this});
                } else if (this.b <= 0) {
                    this.b = System.currentTimeMillis();
                }
            }

            public final long b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2034913016") ? ((Long) iSurgeon.surgeon$dispatch("2034913016", new Object[]{this})).longValue() : this.c - this.a;
            }

            public final void c(long j) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "313669120")) {
                    iSurgeon.surgeon$dispatch("313669120", new Object[]{this, Long.valueOf(j)});
                } else {
                    this.c = j;
                }
            }
        }

        @Nullable
        public final C0183a a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1452539463")) {
                return (C0183a) iSurgeon.surgeon$dispatch("1452539463", new Object[]{this, str});
            }
            LinkedHashMap linkedHashMap = b;
            C0183a c0183a = (C0183a) linkedHashMap.get(str);
            if (c0183a != null) {
                c0183a.c(System.currentTimeMillis());
            }
            linkedHashMap.remove(str);
            return c0183a;
        }

        public final void b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1541060513")) {
                iSurgeon.surgeon$dispatch("1541060513", new Object[]{this, str});
            } else {
                b.remove(str);
            }
        }

        public final void c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1342419924")) {
                iSurgeon.surgeon$dispatch("1342419924", new Object[]{this, str});
                return;
            }
            C0183a c0183a = (C0183a) b.get(str);
            if (c0183a != null) {
                c0183a.a();
            }
        }

        public final void d(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-115474680")) {
                iSurgeon.surgeon$dispatch("-115474680", new Object[]{this, str});
            } else {
                b.put(str, new C0183a());
            }
        }
    }

    public static final class b extends android.taobao.windvane.webview.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1887970823")) {
                iSurgeon.surgeon$dispatch("-1887970823", new Object[]{this});
            } else {
                i.a();
            }
        }
    }

    public static final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707285738")) {
            iSurgeon.surgeon$dispatch("707285738", new Object[]{a});
            return;
        }
        try {
            INetworkDelegate.Instance.set(7, new j());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290413879")) {
            iSurgeon.surgeon$dispatch("1290413879", new Object[]{this});
            return;
        }
        boolean zF = com.aliexpress.adc.utils.j.a.f();
        U4Engine.enableLog(zF, zF);
        o.b().h(new b());
    }
}
