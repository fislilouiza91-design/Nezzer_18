package ra;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa.f;
import qa.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f15635a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable Map map, @Nullable oa.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1367286544")) {
                iSurgeon.surgeon$dispatch("1367286544", new Object[]{this, map, null, aVar});
                return;
            }
            qa.b bVar = new qa.b(g.f15443a.c("31908", map), new ra.a(aVar));
            bVar.b(map);
            f.a().b(bVar);
        }
    }
}
