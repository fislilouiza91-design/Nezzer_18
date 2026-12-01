package qo1;

import android.text.Html;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ b a;

    public c(b bVar) {
        this.a = bVar;
    }

    public final void onResult(int i, Map<String, Object> map) {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251788122")) {
            iSurgeon.surgeon$dispatch("1251788122", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        b bVar = this.a;
        if (200 != i) {
            bVar.c.setText(bVar.getContext().getString(2131888755));
            return;
        }
        if (map == null || map.isEmpty() || (object = JSON.parseObject((String) map.get("responseData"))) == null) {
            return;
        }
        String string = object.getString("agreementText");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        bVar.c.setText(Html.fromHtml(string));
    }
}
