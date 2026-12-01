package jb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import x51.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static a b;

    static {
        new HashMap();
    }

    public static a t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1540554564")) {
            return (a) iSurgeon.surgeon$dispatch("-1540554564", new Object[0]);
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        a aVar = new a(com.aidc.immortal.a.a);
                        b = aVar;
                        u(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static void u(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392314980")) {
            iSurgeon.surgeon$dispatch("392314980", new Object[]{aVar});
            return;
        }
        aVar.i().b(604800L, "HOMEPAGE");
        aVar.i().b(604800L, "SUBVENUE");
        aVar.i().b(604800L, "CATEGORY");
        aVar.i().b(259200L, "SELLERSTOREPAGE");
        aVar.i().b(86400L, "SUPERDEAL");
        aVar.i().a();
        aVar.i().b(604800L, "SHOPCART");
        aVar.i().b(604800L, "WISHLIST");
        aVar.i().b(0L, "RECHARGE");
        aVar.i().b(86400L, "CURRENCY");
        aVar.i().b(432000L, "SELLER_COUPON");
        aVar.i().b(604800L, "ADDRESS");
        aVar.i().b(2592000L, "DEALS");
        aVar.i().b(2592000L, "PRE_LOAD_WEEX");
        aVar.i().b(2592000L, "WEEX_RULES");
        aVar.i().b(1800L, "H5UTPARAMS");
        aVar.i().b(2592000L, "WEEX_DATA_PREFETCH");
        aVar.i().b(2592000L, "ORDER_LIST");
        aVar.i().b(2592000L, "SEARCH");
    }
}
