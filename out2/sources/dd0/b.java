package dd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static ed0.c b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-552603738")) {
                return (b) iSurgeon.surgeon$dispatch("-552603738", new Object[]{this});
            }
            ed0.c cVar = b.b;
            if (cVar != null) {
                return cVar;
            }
            throw new RuntimeException("BlockCanaryContext is not initialized");
        }

        @JvmStatic
        public final void b(@Nullable ed0.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-233451118")) {
                iSurgeon.surgeon$dispatch("-233451118", new Object[]{this, cVar});
            } else {
                b.b = cVar;
            }
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514038448")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-514038448", new Object[]{this})).booleanValue();
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        if (iAppConfigA == null) {
            return false;
        }
        return iAppConfigA.isDebug();
    }

    public boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546340529")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1546340529", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214757926")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("214757926", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549327622")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1549327622", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363683322")) {
            return ((Long) iSurgeon.surgeon$dispatch("-363683322", new Object[]{this})).longValue();
        }
        return 100L;
    }

    public long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685698188")) {
            return ((Long) iSurgeon.surgeon$dispatch("-685698188", new Object[]{this})).longValue();
        }
        return 300L;
    }

    public boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175537620")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("175537620", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967530435")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967530435", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
