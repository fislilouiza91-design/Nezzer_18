package ix0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k implements androidx.core.util.h<OfficialTab> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f56715a;

    public k(@NotNull String str) {
        this.f56715a = str;
    }

    @Override // androidx.core.util.h
    public final boolean a(OfficialTab t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721669764")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("721669764", new Object[]{this, t7})).booleanValue();
        }
        kotlin.jvm.internal.i.f(t7, "t");
        return kotlin.jvm.internal.i.a(t7.getPublicAccountId(), this.f56715a);
    }
}
