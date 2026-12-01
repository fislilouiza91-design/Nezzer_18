package zq;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import ec.g;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d extends gb0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean b;
    public String c;
    public final g d;

    public d(String str, String str2, String str3, boolean z, boolean z2, HashMap map, g gVar) {
        super(str, str2, str3, map, z);
        this.b = false;
        this.c = null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262691281")) {
            gVar = (g) iSurgeon.surgeon$dispatch("1262691281", new Object[]{this, gVar});
        } else if (AdcConfigManager.a.e("enable_add_header_userid_algo", true)) {
            try {
                String strE = j61.a.b().e();
                if (!TextUtils.isEmpty(strE)) {
                    g.a aVarD = gVar != null ? gVar.d() : new g.a();
                    aVarD.a("userid-algo", strE);
                    gVar = aVarD.c();
                }
            } catch (Exception unused) {
            }
        }
        this.d = gVar;
        this.b = z2;
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627860306")) {
            iSurgeon.surgeon$dispatch("1627860306", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final String getCombineRequestKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885875051")) {
            return (String) iSurgeon.surgeon$dispatch("1885875051", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.c)) {
            return super.getCombineRequestKey();
        }
        HashMap map = new HashMap();
        map.put("key", this.c);
        return getCombineRequestKey(map);
    }

    public final Class<String> getEntityClass() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1431826788") ? (Class) iSurgeon.surgeon$dispatch("-1431826788", new Object[]{this}) : String.class;
    }

    public final g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881428686") ? (g) iSurgeon.surgeon$dispatch("1881428686", new Object[]{this}) : this.d;
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "573445003") ? ((Boolean) iSurgeon.surgeon$dispatch("573445003", new Object[]{this})).booleanValue() : this.b;
    }
}
