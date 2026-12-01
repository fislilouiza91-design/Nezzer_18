package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.bucketing.expression.ExpressionException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.l, au.a
    public final boolean a(Object obj, Object obj2) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725629241")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1725629241", new Object[]{this, obj, obj2})).booleanValue();
        }
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return super.a(obj, obj2);
    }

    @Override // au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-758658215") ? (String) iSurgeon.surgeon$dispatch("-758658215", new Object[]{this}) : "$lte";
    }

    @Override // au.l
    public final boolean c(double d12, double d13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777227407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1777227407", new Object[]{this, Double.valueOf(d12), Double.valueOf(d13)})).booleanValue();
        }
        return d12 <= d13;
    }

    @Override // au.l
    public final boolean d(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777411919")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1777411919", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)})).booleanValue();
        }
        return j12 <= j13;
    }

    @Override // au.l
    public final boolean e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511133475")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1511133475", new Object[]{this, str, str2})).booleanValue();
        }
        return str.compareTo(str2) <= 0;
    }

    @Override // au.l
    public final boolean f(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496673175")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("496673175", new Object[]{this, bigDecimal, bigDecimal2})).booleanValue();
        }
        return j(bigDecimal.compareTo(bigDecimal2)) || h(bigDecimal.compareTo(bigDecimal2));
    }

    @Override // au.l
    public final boolean g(BigInteger bigInteger, BigInteger bigInteger2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949548861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("949548861", new Object[]{this, bigInteger, bigInteger2})).booleanValue();
        }
        return j(bigInteger.compareTo(bigInteger2)) || h(bigInteger.compareTo(bigInteger2));
    }
}
