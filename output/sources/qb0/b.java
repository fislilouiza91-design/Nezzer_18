package qb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import java.util.LinkedList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f66373a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static LinkedList<String> f66374b;

    public final void a(@Nullable String str) {
        LinkedList<String> linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495959797")) {
            iSurgeon.surgeon$dispatch("-495959797", new Object[]{this, str});
            return;
        }
        IAppConfig iAppConfigA = c.b().a();
        if (iAppConfigA == null || !iAppConfigA.isDebug() || str == null) {
            return;
        }
        if (f66374b == null) {
            f66374b = new LinkedList<>();
        }
        LinkedList<String> linkedList2 = f66374b;
        if ((linkedList2 != null ? linkedList2.size() : 0) > 10 && (linkedList = f66374b) != null) {
            linkedList.removeFirst();
        }
        LinkedList<String> linkedList3 = f66374b;
        if (linkedList3 == null) {
            return;
        }
        linkedList3.add(str);
    }
}
