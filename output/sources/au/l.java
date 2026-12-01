package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.bucketing.expression.ExpressionException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class l extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.a
    public boolean a(Object obj, Object obj2) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1802478450") ? ((Boolean) iSurgeon.surgeon$dispatch("1802478450", new Object[]{this, obj, obj2})).booleanValue() : d.a(obj, obj2, this);
    }

    public abstract boolean c(double d12, double d13);

    public abstract boolean d(long j12, long j13);

    public abstract boolean e(String str, String str2);

    public abstract boolean f(BigDecimal bigDecimal, BigDecimal bigDecimal2);

    public abstract boolean g(BigInteger bigInteger, BigInteger bigInteger2);

    public final boolean h(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716371085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1716371085", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return i12 == 0;
    }

    public final boolean i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181484909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-181484909", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return i12 > 0;
    }

    public final boolean j(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "176891716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("176891716", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return i12 < 0;
    }
}
