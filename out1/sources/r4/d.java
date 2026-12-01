package r4;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends p4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d(long j10, int i10, int i11, JSONObject jSONObject, boolean z10, boolean z11) {
        super(j10);
        HashMap map = new HashMap();
        map.put("index", s4.d.G(i10));
        map.put("fromIndex", s4.d.G(i11));
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, s4.d.I(jSONObject));
        map.put("isFirstSelected", s4.d.C(z10));
        map.put("isTapEvent", s4.d.C(z11));
        d(map);
    }
}
