package ts;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.g;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends gb0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;
    public String c;
    public g d;

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471330964")) {
            iSurgeon.surgeon$dispatch("-471330964", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }

    public final String getCombineRequestKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927116399")) {
            return (String) iSurgeon.surgeon$dispatch("-1927116399", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-1800491210") ? (Class) iSurgeon.surgeon$dispatch("-1800491210", new Object[]{this}) : String.class;
    }

    public final g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-24269452") ? (g) iSurgeon.surgeon$dispatch("-24269452", new Object[]{this}) : this.d;
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1153814321") ? ((Boolean) iSurgeon.surgeon$dispatch("1153814321", new Object[]{this})).booleanValue() : this.b;
    }
}
