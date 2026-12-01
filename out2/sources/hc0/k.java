package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.AddressNode;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AddressNode a;
    public final boolean b;

    public k(@Nullable AddressNode addressNode, boolean z) {
        this.a = addressNode;
        this.b = z;
    }

    @Nullable
    public final AddressNode a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1252976039") ? (AddressNode) iSurgeon.surgeon$dispatch("-1252976039", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        AddressNode addressNode;
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753761889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-753761889", new Object[]{this})).booleanValue();
        }
        if (this.b && (addressNode = this.a) != null && addressNode.hasChildren && (list = addressNode.children) != null) {
            kotlin.jvm.internal.i.b(list, "it.children");
            if (!list.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1602277124") ? ((Boolean) iSurgeon.surgeon$dispatch("1602277124", new Object[]{this})).booleanValue() : this.b;
    }
}
