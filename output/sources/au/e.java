package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.bucketing.expression.ExpressionException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.l, au.a
    public final boolean a(Object obj, Object obj2) throws ExpressionException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472460224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1472460224", new Object[]{this, obj, obj2})).booleanValue();
        }
        if (obj == obj2 || obj == null || obj2 == null) {
            return false;
        }
        return super.a(obj, obj2);
    }

    @Override // au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1280965632") ? (String) iSurgeon.surgeon$dispatch("-1280965632", new Object[]{this}) : "$gt";
    }

    @Override // au.l
    public final boolean c(double d12, double d13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854692424")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("854692424", new Object[]{this, Double.valueOf(d12), Double.valueOf(d13)})).booleanValue();
        }
        return d12 > d13;
    }

    @Override // au.l
    public final boolean d(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854876936")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("854876936", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)})).booleanValue();
        }
        return j12 > j13;
    }

    @Override // au.l
    public final boolean e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764302492")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1764302492", new Object[]{this, str, str2})).booleanValue();
        }
        return str.compareTo(str2) > 0;
    }

    @Override // au.l
    public final boolean f(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1280498160") ? ((Boolean) iSurgeon.surgeon$dispatch("-1280498160", new Object[]{this, bigDecimal, bigDecimal2})).booleanValue() : i(bigDecimal.compareTo(bigDecimal2));
    }

    @Override // au.l
    public final boolean g(BigInteger bigInteger, BigInteger bigInteger2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-827622474") ? ((Boolean) iSurgeon.surgeon$dispatch("-827622474", new Object[]{this, bigInteger, bigInteger2})).booleanValue() : i(bigInteger.compareTo(bigInteger2));
    }
}
