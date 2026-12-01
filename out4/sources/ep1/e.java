package ep1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.message.kit.OpenKVStore;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static e c;
    public final ArrayList a = new ArrayList();
    public final Handler b = new Handler(Looper.getMainLooper());

    public class a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "610804377")) {
                iSurgeon.surgeon$dispatch("610804377", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            new ArrayList();
            if (200 != i || map == null || map.isEmpty()) {
                return;
            }
            String str = (String) map.get("responseData");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                e.this.d(this.a, new JSONObject(str).toString(), true);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public class b extends BaseMsgRunnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ c c;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ List a;

            public a(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1967554810")) {
                    iSurgeon.surgeon$dispatch("1967554810", new Object[]{this});
                } else {
                    b.this.c.a(this.a);
                }
            }
        }

        public b(boolean z, String str, c cVar) {
            this.a = z;
            this.b = str;
            this.c = cVar;
        }

        public final void execute() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "733218627")) {
                iSurgeon.surgeon$dispatch("733218627", new Object[]{this});
                return;
            }
            boolean z = this.a;
            String str = this.b;
            if (z) {
                OpenKVStore.addStringKV("quickreply_item_clicked_value_new", str);
            }
            e eVar = e.this;
            List listA = e.a(eVar, str);
            if (this.c != null) {
                eVar.b.post(new a(listA));
            }
        }
    }

    public interface c {
        void a(List<SellerQuickReplyInfo> list);
    }

    public static List a(e eVar, String str) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854726128")) {
            return (List) iSurgeon.surgeon$dispatch("1854726128", new Object[]{eVar, str});
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = eVar.a;
        if (zIsEmpty) {
            arrayList.clear();
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.KEY_MODEL);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = jSONObject.getJSONArray("result");
            }
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    SellerQuickReplyInfo sellerQuickReplyInfo = new SellerQuickReplyInfo();
                    sellerQuickReplyInfo.id = jSONObjectOptJSONObject.optString(ProtocolConst.KEY_ID);
                    String strOptString = jSONObjectOptJSONObject.optString("value");
                    sellerQuickReplyInfo.value = strOptString;
                    if (!TextUtils.isEmpty(strOptString)) {
                        arrayList2.add(sellerQuickReplyInfo);
                    }
                }
            }
            arrayList.clear();
            arrayList.addAll(arrayList2);
            return arrayList2;
        } catch (JSONException e) {
            e.printStackTrace();
            return arrayList2;
        }
    }

    public static e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388808877")) {
            return (e) iSurgeon.surgeon$dispatch("1388808877", new Object[0]);
        }
        if (c == null) {
            synchronized (e.class) {
                c = new e();
            }
        }
        return c;
    }

    public final List<SellerQuickReplyInfo> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1194034535") ? (List) iSurgeon.surgeon$dispatch("-1194034535", new Object[]{this}) : this.a;
    }

    public final void d(c cVar, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228008199")) {
            iSurgeon.surgeon$dispatch("1228008199", new Object[]{this, cVar, str, Boolean.valueOf(z)});
        } else if (TextUtils.isEmpty(str)) {
            this.a.clear();
        } else {
            Coordinator.doBackGroundTask(new b(z, str, cVar));
        }
    }

    public final void e(c cVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913607771")) {
            iSurgeon.surgeon$dispatch("-1913607771", new Object[]{this, cVar, Boolean.valueOf(z)});
            return;
        }
        String stringKV = OpenKVStore.getStringKV("quickreply_item_clicked_value_new");
        if (!TextUtils.isEmpty(stringKV) && cVar != null && z) {
            d(cVar, stringKV, false);
            return;
        }
        HashMap map = new HashMap();
        String str = (String) androidx.appcompat.graphics.drawable.a.b("chatting_bottom_quick_reply_api_key");
        if (TextUtils.isEmpty(str)) {
            str = "mtop.global.im.app.seller.quickreply.get";
        }
        map.put("apiName", str);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("groupId", 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new a(cVar));
    }
}
