package c01;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.vm.AddressBaseUltronFloorVM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AddressBaseUltronFloorVM f6243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Intent f6244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6245c;

    public x(@NotNull AddressBaseUltronFloorVM addressBaseUltronFloorVM, @NotNull Intent intent, int i12) {
        kotlin.jvm.internal.i.f(intent, "intent");
        this.f6243a = addressBaseUltronFloorVM;
        this.f6244b = intent;
        this.f6245c = i12;
    }

    @NotNull
    public final Intent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "149770797") ? (Intent) iSurgeon.surgeon$dispatch("149770797", new Object[]{this}) : this.f6244b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1843256144") ? ((Integer) iSurgeon.surgeon$dispatch("-1843256144", new Object[]{this})).intValue() : this.f6245c;
    }

    @NotNull
    public final lt.d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1106171931") ? (lt.d) iSurgeon.surgeon$dispatch("1106171931", new Object[]{this}) : this.f6243a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875667411")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("875667411", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof x) {
                x xVar = (x) obj;
                if (!this.f6243a.equals(xVar.f6243a) || !kotlin.jvm.internal.i.a(this.f6244b, xVar.f6244b) || this.f6245c != xVar.f6245c) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447060362")) {
            return ((Integer) iSurgeon.surgeon$dispatch("447060362", new Object[]{this})).intValue();
        }
        int iHashCode = this.f6243a.hashCode() * 31;
        Intent intent = this.f6244b;
        return ((iHashCode + (intent != null ? intent.hashCode() : 0)) * 31) + this.f6245c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1807405126")) {
            return (String) iSurgeon.surgeon$dispatch("-1807405126", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StartActivityForResultInfo(viewModel=");
        sb2.append(this.f6243a);
        sb2.append(", intent=");
        sb2.append(this.f6244b);
        sb2.append(", reqCode=");
        return com.alibaba.fastjson.serializer.b.c(this.f6245c, ")", sb2);
    }
}
