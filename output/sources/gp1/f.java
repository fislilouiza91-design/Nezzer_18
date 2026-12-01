package gp1;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.module_store.SellerStoreActivity;
import com.lazada.msg.ui.quickandautoreply.QuickReplySettingActivity;
import com.lazada.msg.ui.quickandautoreply.beans.SellerQuickReplyInfo;
import com.taobao.message.kit.constant.NetworkConstants;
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
public final class f implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public QuickReplySettingActivity f53826a;

    public class a implements ep1.e.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // ep1.e.c
        public final void a(List<SellerQuickReplyInfo> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1058501794")) {
                iSurgeon.surgeon$dispatch("1058501794", new Object[]{this, list});
                return;
            }
            f fVar = f.this;
            if (fVar.f53826a == null) {
                return;
            }
            if (list == null || list.isEmpty()) {
                fVar.f53826a.showEmptyView(true);
                fVar.f53826a.onAddMessageEnable(true);
                return;
            }
            fVar.f53826a.showQuickList(list);
            if (list.size() >= 20) {
                fVar.f53826a.onAddMessageEnable(false);
            } else {
                fVar.f53826a.onAddMessageEnable(true);
            }
            fVar.f53826a.showEmptyView(false);
        }
    }

    public class b implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f53828a;

        public b(String str) {
            this.f53828a = str;
        }

        @Override // com.taobao.message.kit.network.IResultListener
        public final void onResult(int i12, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-269885242")) {
                iSurgeon.surgeon$dispatch("-269885242", new Object[]{this, Integer.valueOf(i12), map});
                return;
            }
            new ArrayList();
            if (200 == i12) {
                f fVar = f.this;
                fVar.f53826a.onDeleteSuccess(this.f53828a);
                fVar.f53826a.onAddMessageEnable(true);
            }
        }
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823126742")) {
            iSurgeon.surgeon$dispatch("-823126742", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("chatting_quick_reply_delete_api_key");
        if (TextUtils.isEmpty(str2)) {
            str2 = "mtop.global.im.app.seller.quickreply.del";
        }
        map.put("apiName", str2);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put(NetworkConstants.RequestDataKey.NEED_ECODE_KEY, bool);
        map.put(NetworkConstants.RequestDataKey.NEED_SESSION_KEY, bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", str);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        map.put("requestData", jSONObject.toString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new b(str));
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444287471")) {
            iSurgeon.surgeon$dispatch("-444287471", new Object[]{this});
        } else {
            ep1.e.b().e(new a(), false);
        }
    }

    public final void c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043256447")) {
            iSurgeon.surgeon$dispatch("2043256447", new Object[]{this, arrayList});
            return;
        }
        HashMap map = new HashMap();
        String str = (String) androidx.appcompat.graphics.drawable.a.b("chatting_quick_reply_save_api_key");
        if (TextUtils.isEmpty(str)) {
            str = "mtop.global.im.app.seller.quickreply.save";
        }
        map.put("apiName", str);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put(NetworkConstants.RequestDataKey.NEED_ECODE_KEY, bool);
        map.put(NetworkConstants.RequestDataKey.NEED_SESSION_KEY, bool);
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                jSONArray.put(arrayList.get(i12));
            }
            jSONObject.put(SellerStoreActivity.GROUP_ID, 0);
            jSONObject.put("values", jSONArray.toString());
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        map.put("requestData", jSONObject.toString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new g(this));
    }

    public final void d(QuickReplySettingActivity quickReplySettingActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755533672")) {
            iSurgeon.surgeon$dispatch("-755533672", new Object[]{this, quickReplySettingActivity});
        } else {
            this.f53826a = quickReplySettingActivity;
        }
    }
}
