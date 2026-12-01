package mo1;

import android.content.Context;
import android.text.TextUtils;
import androidx.databinding.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.analysis.monitor.MultiPathTaskEntry;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static c b;
    public d a;

    public static void a(Context context, String str, String str2, String str3, c cVar, tm1.a.C0129a c0129a) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565681189")) {
            iSurgeon.surgeon$dispatch("1565681189", new Object[]{cVar, context, str, str2, str3, c0129a});
            return;
        }
        HashMap map = new HashMap();
        String str4 = (String) androidx.appcompat.graphics.drawable.a.b("qaanswer_answer_api_key");
        if (TextUtils.isEmpty(str4)) {
            str4 = "mtop.im.lzd.imcenter.seller.qa.answer";
        }
        map.put("apiName", str4);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sellerId", ConfigManager.getInstance().getLoginAdapter().getSellerId(str3));
            jSONObject.put("buyerUserId", str2);
            jSONObject.put("msg", str);
        } catch (Exception unused) {
        }
        map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new b(cVar, context, c0129a));
    }

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291700576")) {
            return (c) iSurgeon.surgeon$dispatch("1291700576", new Object[0]);
        }
        if (b == null) {
            synchronized (c.class) {
                b = new c();
            }
        }
        return b;
    }

    public final void b(Context context, String str, k kVar, String str2, String str3, tm1.a.C0129a c0129a) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1243300987")) {
            iSurgeon.surgeon$dispatch("-1243300987", new Object[]{this, context, str, kVar, str2, str3, c0129a});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1454580458")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1454580458", new Object[]{this, kVar})).booleanValue();
        } else if (kVar != null) {
            try {
                if (!kVar.isEmpty()) {
                    for (int i = 0; i < kVar.size(); i++) {
                        MessageDO messageDO = (MessageDO) kVar.get(i);
                        if (messageDO.messageDataType == 1) {
                            String str4 = messageDO.templateData;
                            if (!TextUtils.isEmpty(str4) && TextUtils.equals(new JSONObject(str4).optString(MultiPathTaskEntry.COLUMN_NAME_FLAG), "1")) {
                                zBooleanValue = true;
                                break;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (!zBooleanValue) {
            c0129a.c();
            return;
        }
        HashMap map = new HashMap();
        String str5 = (String) androidx.appcompat.graphics.drawable.a.b("qaanswer_needqadiv_api_key");
        if (TextUtils.isEmpty(str5)) {
            str5 = "mtop.im.lzd.imcenter.seller.qa.needQADiv";
        }
        map.put("apiName", str5);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sellerId", ConfigManager.getInstance().getLoginAdapter().getSellerId(str3));
            jSONObject.put("buyerUserId", str2);
            map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new a(context, str, str2, str3, this, c0129a));
        } catch (Exception unused2) {
            c0129a.c();
        }
    }
}
