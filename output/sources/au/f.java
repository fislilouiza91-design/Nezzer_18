package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.bucketing.expression.ExpressionException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.l, au.a
    public final boolean a(Object obj, Object obj2) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002969502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2002969502", new Object[]{this, obj, obj2})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "1452422174") ? (String) iSurgeon.surgeon$dispatch("1452422174", new Object[]{this}) : "$gte";
    }

    @Override // au.l
    public final boolean c(double d12, double d13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271411478")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1271411478", new Object[]{this, Double.valueOf(d12), Double.valueOf(d13)})).booleanValue();
        }
        return d12 >= d13;
    }

    @Override // au.l
    public final boolean d(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271226966")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1271226966", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)})).booleanValue();
        }
        return j12 >= j13;
    }

    @Override // au.l
    public final boolean e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233793214")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1233793214", new Object[]{this, str, str2})).booleanValue();
        }
        return str.compareTo(str2) >= 0;
    }

    @Override // au.l
    public final boolean f(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603125298")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("603125298", new Object[]{this, bigDecimal, bigDecimal2})).booleanValue();
        }
        return i(bigDecimal.compareTo(bigDecimal2)) || h(bigDecimal.compareTo(bigDecimal2));
    }

    @Override // au.l
    public final boolean g(BigInteger bigInteger, BigInteger bigInteger2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056000984")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1056000984", new Object[]{this, bigInteger, bigInteger2})).booleanValue();
        }
        return i(bigInteger.compareTo(bigInteger2)) || h(bigInteger.compareTo(bigInteger2));
    }
}
