package ht;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ht.b.InterfaceC0138b
    @Nullable
    public final List<lt.d> a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553500869")) {
            return (List) iSurgeon.surgeon$dispatch("-1553500869", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "component");
        String containerType = iDMComponent.getContainerType();
        if (i.a(containerType, IGlobalHouyiService.Constant.TYPE_AHE) ? true : i.a(containerType, "native")) {
            return q.b(new lt.d(iDMComponent, null, null, null, 14, null));
        }
        return null;
    }
}
