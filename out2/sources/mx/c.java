package mx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.couponfatigue.CouponFloorFatigueRepo;
import com.aliexpress.android.aesearch.common.couponfatigue.CouponFloorFatigueUseCase$1;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @NotNull
    public final kv1.a<String> b;

    public c(Object obj) {
        CouponFloorFatigueRepo couponFloorFatigueRepo = new CouponFloorFatigueRepo();
        CouponFloorFatigueUseCase$1 couponFloorFatigueUseCase$1 = new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.common.couponfatigue.CouponFloorFatigueUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-79979365")) {
                    return (String) iSurgeon.surgeon$dispatch("-79979365", new Object[]{this});
                }
                String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
                i.e(str, "SimpleDateFormat(DATE_FO…Locale.US).format(Date())");
                return str;
            }
        };
        i.f(couponFloorFatigueUseCase$1, "todayKeyProvider");
        this.a = couponFloorFatigueRepo;
        this.b = couponFloorFatigueUseCase$1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public final int a() {
        Object obj;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366501727")) {
            return ((Integer) iSurgeon.surgeon$dispatch("366501727", new Object[]{this})).intValue();
        }
        try {
            a aVarA = this.a.a();
            if (aVarA == null) {
                iIntValue = 0;
            } else {
                Integer numValueOf = Integer.valueOf(aVarA.a());
                if (!i.a(aVarA.b(), this.b.invoke())) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            obj = Result.constructor-impl(Integer.valueOf(iIntValue));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        return ((Number) obj).intValue();
    }

    public final void b() {
        d dVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386675749")) {
            iSurgeon.surgeon$dispatch("-1386675749", new Object[]{this});
            return;
        }
        try {
            String str = (String) this.b.invoke();
            a aVarA = dVar.a();
            if (aVarA == null) {
                aVarA = a.d.a();
            }
            int iA = i.a(aVarA.b(), str) ? 1 + aVarA.a() : 1;
            dVar.b(new a(iA, str, iA));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
