package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.AddressNode;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final AddressNode f54591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f54592b;

    public k(@Nullable AddressNode addressNode, boolean z12) {
        this.f54591a = addressNode;
        this.f54592b = z12;
    }

    @Nullable
    public final AddressNode a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1252976039") ? (AddressNode) iSurgeon.surgeon$dispatch("-1252976039", new Object[]{this}) : this.f54591a;
    }

    public final boolean b() {
        AddressNode addressNode;
        List<AddressNode> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753761889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-753761889", new Object[]{this})).booleanValue();
        }
        if (this.f54592b && (addressNode = this.f54591a) != null && addressNode.hasChildren && (list = addressNode.children) != null) {
            kotlin.jvm.internal.i.b(list, "it.children");
            if (!list.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1602277124") ? ((Boolean) iSurgeon.surgeon$dispatch("1602277124", new Object[]{this})).booleanValue() : this.f54592b;
    }
}
