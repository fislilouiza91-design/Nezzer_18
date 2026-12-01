package c00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo.CouponFloorFatigueRepoImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CouponFloorFatigueRepoImpl a;

    @NotNull
    public final Lambda b;

    public b(@NotNull CouponFloorFatigueRepoImpl couponFloorFatigueRepoImpl, @NotNull kv1.a aVar) {
        i.f(aVar, "todayKeyProvider");
        this.a = couponFloorFatigueRepoImpl;
        this.b = (Lambda) aVar;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822252813")) {
            return ((Integer) iSurgeon.surgeon$dispatch("822252813", new Object[]{this})).intValue();
        }
        b00.a aVarA = this.a.a();
        if (aVarA == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(aVarA.a());
        if (!i.a(aVarA.b(), this.b.invoke())) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "401911945")) {
            iSurgeon.surgeon$dispatch("401911945", new Object[]{this});
            return;
        }
        String str = (String) this.b.invoke();
        CouponFloorFatigueRepoImpl couponFloorFatigueRepoImpl = this.a;
        b00.a aVarA = couponFloorFatigueRepoImpl.a();
        if (aVarA == null) {
            aVarA = b00.a.d.a();
        }
        int iA = i.a(aVarA.b(), str) ? 1 + aVarA.a() : 1;
        couponFloorFatigueRepoImpl.c(new b00.a(iA, str, iA));
    }
}
