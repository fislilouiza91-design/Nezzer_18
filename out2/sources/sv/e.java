package sv;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.getcoupon.CouponCodeMsgMergeResult;
import com.aliexpress.service.utils.x;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(JSONObject jSONObject, String str, String str2, HashMap<String, String> map, AHERuntimeContext aHERuntimeContext, WeakReference<f> weakReference, CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782857641")) {
            iSurgeon.surgeon$dispatch("-1782857641", new Object[]{jSONObject, str, str2, map, aHERuntimeContext, weakReference, couponCodeMsgMergeResult});
        } else if (x.f(str)) {
            new b(str, weakReference, map, aHERuntimeContext, couponCodeMsgMergeResult, c.a, str2).getResult();
        }
    }

    public static void b(JSONObject jSONObject, String str, String str2, HashMap<String, String> map, AHERuntimeContext aHERuntimeContext, WeakReference<f> weakReference, CouponCodeMsgMergeResult couponCodeMsgMergeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159387161")) {
            iSurgeon.surgeon$dispatch("1159387161", new Object[]{jSONObject, str, str2, map, aHERuntimeContext, weakReference, couponCodeMsgMergeResult});
        } else if (x.f(str)) {
            new b(str, weakReference, map, aHERuntimeContext, couponCodeMsgMergeResult, c.b, str2).getResult();
        }
    }
}
