package k6;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import java.util.HashMap;
import s4.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends p4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a(long j12, int i12, JSONObject jSONObject, long j13) {
        super(j12);
        HashMap map = new HashMap();
        map.put("index", d.G(i12));
        map.put("data", d.I(jSONObject));
        map.put("duration", d.G(j13));
        d(map);
    }
}
