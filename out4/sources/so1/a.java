package so1;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import com.taobao.message.kit.network.JsonObjectConvert2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends JsonObjectConvert2<List<? extends QuickReplyInfo>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Object convert(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81143020")) {
            return (List) iSurgeon.surgeon$dispatch("-81143020", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            List list = Collections.EMPTY_LIST;
            i.e(list, "emptyList()");
            return list;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("result");
        if (jSONArray == null || jSONArray.isEmpty()) {
            List list2 = Collections.EMPTY_LIST;
            i.e(list2, "emptyList()");
            return list2;
        }
        ArrayList arrayList = new ArrayList(jSONArray.size());
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new QuickReplyInfo(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }
}
