package q9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0181a f15425b = new C0181a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static a f15426c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f15427a;

    /* JADX INFO: renamed from: q9.a$a, reason: collision with other inner class name */
    public static final class C0181a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final a a() {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1568547315")) {
                return (a) iSurgeon.surgeon$dispatch("1568547315", new Object[]{this});
            }
            a aVar2 = a.f15426c;
            if (aVar2 != null) {
                return aVar2;
            }
            synchronized (this) {
                aVar = a.f15426c;
                if (aVar == null) {
                    aVar = new a();
                    a.f15426c = aVar;
                }
            }
            return aVar;
        }
    }

    public a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690369534")) {
            iSurgeon.surgeon$dispatch("1690369534", new Object[]{this});
        }
    }

    @JvmStatic
    @NotNull
    public static final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975179733") ? (a) iSurgeon.surgeon$dispatch("-975179733", new Object[0]) : f15425b.a();
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683186788")) {
            iSurgeon.surgeon$dispatch("-683186788", new Object[]{this, 10008, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1117968911")) {
            iSurgeon2.surgeon$dispatch("-1117968911", new Object[]{this});
        } else if (!this.f15427a) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1690369534")) {
                iSurgeon3.surgeon$dispatch("1690369534", new Object[]{this});
            }
            this.f15427a = true;
        }
        try {
            b.a aVar = b.f15428a;
            aVar.b(aVar.a(str));
        } catch (Throwable th2) {
            l.d("DataMonitorManager", th2, new Object[0]);
        }
    }
}
