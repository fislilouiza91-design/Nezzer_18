package qe1;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.utils.l;
import com.aliexpress.w.library.page.pad.HalfScreenWebViewActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z0.b;
import z0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ int a;
    public final /* synthetic */ HalfScreenWebViewActivity b;

    public a(int i, HalfScreenWebViewActivity halfScreenWebViewActivity) {
        this.a = i;
        this.b = halfScreenWebViewActivity;
    }

    @Nullable
    public final c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1556464918")) {
            return (c) iSurgeon.surgeon$dispatch("-1556464918", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i == 3005) {
            int i2 = this.a;
            try {
                Object obj = objArr[0];
                JSONObject object = JSON.parseObject(obj != null ? obj.toString() : null);
                String string = object != null ? object.getString("event") : null;
                l.a("HalfScreenWebViewActivity", "adc onEvent received, event=" + string + ", token=" + i2, new Object[0]);
                boolean zA = i.a(string, "po_pay_after_delivery_desc_close");
                AlgBaseActivity algBaseActivity = this.b;
                if (zA) {
                    JSONObject jSONObject = object != null ? object.getJSONObject(RemoteMessageConst.MessageBody.PARAM) : null;
                    Integer integer = jSONObject != null ? jSONObject.getInteger("halfDialogToken") : null;
                    if (integer == null || integer.intValue() == i2) {
                        algBaseActivity.finish();
                    }
                } else if (i.a(string, "w_h5_to_native_notification")) {
                    JSONObject jSONObject2 = object.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
                    HalfScreenWebViewActivity.access$notify(algBaseActivity, algBaseActivity, jSONObject2 != null ? jSONObject2.getString("eventName") : null, jSONObject2 != null ? jSONObject2.getJSONObject("data") : null);
                }
                Result.constructor-impl(kotlin.l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }
}
