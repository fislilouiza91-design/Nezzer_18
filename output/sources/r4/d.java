package r4;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends p4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d(long j12, int i12, int i13, JSONObject jSONObject, boolean z12, boolean z13) {
        super(j12);
        HashMap map = new HashMap();
        map.put("index", s4.d.G(i12));
        map.put("fromIndex", s4.d.G(i13));
        map.put("data", s4.d.I(jSONObject));
        map.put("isFirstSelected", s4.d.C(z12));
        map.put("isTapEvent", s4.d.C(z13));
        d(map);
    }
}
