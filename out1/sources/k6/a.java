package k6;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import java.util.HashMap;
import s4.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends p4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a(long j10, int i10, JSONObject jSONObject, long j11) {
        super(j10);
        HashMap map = new HashMap();
        map.put("index", d.G(i10));
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, d.I(jSONObject));
        map.put("duration", d.G(j11));
        d(map);
    }
}
