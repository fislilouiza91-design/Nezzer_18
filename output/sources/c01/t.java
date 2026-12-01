package c01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.vm.AddressBaseUltronFloorVM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final AddressBaseUltronFloorVM f6235b;

    public t(@NotNull String str, @Nullable AddressBaseUltronFloorVM addressBaseUltronFloorVM) {
        this.f6234a = str;
        this.f6235b = addressBaseUltronFloorVM;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727666563") ? (String) iSurgeon.surgeon$dispatch("1727666563", new Object[]{this}) : this.f6234a;
    }

    @Nullable
    public final lt.d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746055773") ? (lt.d) iSurgeon.surgeon$dispatch("-1746055773", new Object[]{this}) : this.f6235b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172023989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-172023989", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                if (!this.f6234a.equals(tVar.f6234a) || !kotlin.jvm.internal.i.a(this.f6235b, tVar.f6235b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "458295554")) {
            return ((Integer) iSurgeon.surgeon$dispatch("458295554", new Object[]{this})).intValue();
        }
        int iHashCode = this.f6234a.hashCode() * 31;
        AddressBaseUltronFloorVM addressBaseUltronFloorVM = this.f6235b;
        return iHashCode + (addressBaseUltronFloorVM != null ? addressBaseUltronFloorVM.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73899842")) {
            return (String) iSurgeon.surgeon$dispatch("73899842", new Object[]{this});
        }
        return "HintTextUpdateInfo(text=" + this.f6234a + ", viewModel=" + this.f6235b + ")";
    }
}
