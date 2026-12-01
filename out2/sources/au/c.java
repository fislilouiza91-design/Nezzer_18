package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.a
    public boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934556790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-934556790", new Object[]{this, obj, obj2})).booleanValue();
        }
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if (d.g(obj)) {
                return ((BigDecimal) d.d(obj, BigDecimal.class)).equals((BigDecimal) d.d(obj2, BigDecimal.class));
            }
            if (d.i(obj)) {
                return d.d(obj, Double.class).doubleValue() == d.d(obj2, Double.class).doubleValue();
            }
            if (d.h(obj)) {
                return ((BigInteger) d.d(obj, BigInteger.class)).equals((BigInteger) d.d(obj2, BigInteger.class));
            }
            if (d.j(obj)) {
                return d.d(obj, Long.class).longValue() == d.d(obj2, Long.class).longValue();
            }
            if (obj instanceof Boolean) {
                return d.b(obj).booleanValue() == d.b(obj2).booleanValue();
            }
            if (obj instanceof String) {
                return d.f(obj).equals(d.f(obj2));
            }
            try {
                return obj.equals(obj2);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // au.a
    public String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405224970") ? (String) iSurgeon.surgeon$dispatch("-405224970", new Object[]{this}) : "$eq";
    }
}
