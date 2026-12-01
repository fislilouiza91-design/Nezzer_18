package ed0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import com.aliexpress.component.monitor.business.AEPageProcessExtension;
import com.aliexpress.service.utils.u;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: ed0.d$a$a, reason: collision with other inner class name */
        public static final class C0109a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ AEPageProcessExtension a;

            public C0109a(AEPageProcessExtension aEPageProcessExtension) {
                this.a = aEPageProcessExtension;
            }

            @Nullable
            public final Map<String, String> a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "65307780")) {
                    return (Map) iSurgeon.surgeon$dispatch("65307780", new Object[]{this});
                }
                HashMap map = new HashMap();
                AEPageProcessExtension aEPageProcessExtension = this.a;
                String strB = aEPageProcessExtension.b();
                String strC = aEPageProcessExtension.c();
                if (strB != null) {
                    map.put("page", strB);
                }
                if (strC != null) {
                    map.put("pageStage", strC);
                }
                return map;
            }
        }

        public static final class b implements dd0.e {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // dd0.e
            public final void a(@NotNull dd0.d dVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "387266362")) {
                    iSurgeon.surgeon$dispatch("387266362", new Object[]{this, dVar});
                } else if (dVar.d() == LooperMonitor.SamplerType.APM) {
                    ed0.a.a.a(dVar);
                } else {
                    e.a.a(dVar);
                }
            }
        }

        @JvmStatic
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-552106593")) {
                iSurgeon.surgeon$dispatch("-552106593", new Object[]{this});
                return;
            }
            if (u.a(com.aidc.immortal.a.a)) {
                dd0.a.C0098a c0098a = dd0.a.a;
                c0098a.c(new c());
                AEPageProcessExtension aEPageProcessExtension = new AEPageProcessExtension();
                ProcessExtensionManager processExtensionManager = ProcessExtensionManager.getInstance();
                processExtensionManager.setPageProcessExtension(aEPageProcessExtension);
                processExtensionManager.setLaunchProcessExtension(new f());
                if (dd0.b.a.a().g()) {
                    c0098a.a(new C0109a(aEPageProcessExtension));
                    c0098a.b(new b());
                }
            }
        }
    }
}
