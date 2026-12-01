package sf;

import aj1.j;
import android.app.Application;
import com.alibaba.aliexpress.featuremanager.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements com.alibaba.aliexpress.featuremanager.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f15813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f15814b;

    public h(Application application, long j10) {
        this.f15813a = application;
        this.f15814b = j10;
    }

    @Override // com.alibaba.aliexpress.featuremanager.g
    public final void onInstalled(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-732455566")) {
            iSurgeon.surgeon$dispatch("-732455566", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "features");
        if (list.isEmpty() || !((ArrayList) list).contains("push")) {
            return;
        }
        p.f7672n.a(this.f15813a).n(this);
        a.a("PushInitManager", "listenPushModuleDownloadStatus end,cost:" + (System.currentTimeMillis() - this.f15814b) + "ms");
        j.d("Page_Push", "Push_Module_Installed", (Map) null);
    }
}
