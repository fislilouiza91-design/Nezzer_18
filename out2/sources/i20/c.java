package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.data.NewUserDataModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-396231394")) {
                iSurgeon.surgeon$dispatch("-396231394", new Object[]{this, businessResult});
                return;
            }
            c.a();
            if (businessResult == null || !businessResult.isSuccessful()) {
                return;
            }
            c.this.c(businessResult);
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701225693")) {
            iSurgeon.surgeon$dispatch("1701225693", new Object[0]);
        } else {
            UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("PageExtend", 19999, "customAppLaunch", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, (Map) null).build());
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149910054")) {
            iSurgeon.surgeon$dispatch("1149910054", new Object[]{this});
            return;
        }
        f fVar = yt.b.e;
        if (((NewUserDataModel) fVar.d) != null) {
            HashMap map = new HashMap();
            map.put("is_new_user", ((NewUserDataModel) fVar.d).isNewUser ? "1" : "0");
            UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("PageExtend", 19999, "new_user_tag", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, map).build());
        }
    }

    public final void c(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227470060")) {
            iSurgeon.surgeon$dispatch("-1227470060", new Object[]{this, businessResult});
            return;
        }
        try {
            NewUserDataModel newUserDataModel = new NewUserDataModel();
            JSONObject jSONObject = new JSONObject((String) businessResult.getData());
            if (jSONObject.has(AHEWrapperView.DATA)) {
                newUserDataModel.pythonScriptIds = jSONObject.getString(AHEWrapperView.DATA);
            }
            if (jSONObject.has("userStage")) {
                newUserDataModel.isNewUser = "newUser".equals(jSONObject.getString("userStage"));
            }
            yt.b.e.d = newUserDataModel;
            b();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4853661")) {
            iSurgeon.surgeon$dispatch("4853661", new Object[]{this});
            return;
        }
        d dVar = new d();
        dVar.setApiName("mtop.aliexpress.usertouch.houyi.userstate.getAvailableBizCode");
        dVar.setApiVersion("1.0");
        dVar.putRequest("tenantId", "aliexpress_intervene");
        dVar.putRequest("clientType", "android");
        dVar.putRequest("appVersion", wa0.b.b() + InitSecurityBridge.BLANK_STRING);
        dVar.asyncRequest(new a());
    }
}
