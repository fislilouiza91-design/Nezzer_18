package n9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import l9.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xa.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0787a f62811c = new C0787a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f62812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public HashMap f62813b;

    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    public static final class C0787a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final synchronized a a(@NotNull String bizId, @Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1386510671")) {
                return (a) iSurgeon.surgeon$dispatch("-1386510671", new Object[]{this, bizId, map});
            }
            i.f(bizId, "bizId");
            a aVar = new a();
            aVar.f62812a = bizId;
            aVar.f62813b = map;
            return aVar;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594365021")) {
            iSurgeon.surgeon$dispatch("-1594365021", new Object[]{this});
        } else {
            String[] strArrA = b.a(this.f62813b);
            d.g("Page_ProductList", "Search-ItemExposure", this.f62812a, (String[]) Arrays.copyOf(strArrA, strArrA.length));
        }
    }
}
