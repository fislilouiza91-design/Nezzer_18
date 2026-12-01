package ix0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l implements androidx.core.util.h<OfficialTab> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Code f56716a;

    public l(@NotNull Code code) {
        this.f56716a = code;
    }

    @Override // androidx.core.util.h
    public final boolean a(OfficialTab t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17309886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-17309886", new Object[]{this, t7})).booleanValue();
        }
        kotlin.jvm.internal.i.f(t7, "t");
        Code code = t7.getCode();
        return kotlin.jvm.internal.i.a(code != null ? code.getId() : null, this.f56716a.getId());
    }
}
