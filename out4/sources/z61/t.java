package z61;

import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.AlgBaseActivity;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t implements m61.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeySettingActivity a;

    public t(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        this.a = skyPasskeySettingActivity;
    }

    @Override // m61.g
    public final void a(@Nullable PasskeyQueryResult passkeyQueryResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163674776")) {
            iSurgeon.surgeon$dispatch("-163674776", new Object[]{this, passkeyQueryResult});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        List returnObject = passkeyQueryResult.getReturnObject();
        if (returnObject != null && returnObject.size() > 0) {
            baseActivity.d = returnObject;
            b bVar = baseActivity.c;
            if (bVar != null) {
                bVar.p(baseActivity.d);
            }
        }
        HashMap map = new HashMap();
        if (passkeyQueryResult.getReturnObject() != null) {
            map.put("passkeyCount", String.valueOf(passkeyQueryResult.getReturnObject().size()));
            aj1.j.i(baseActivity.getPage(), "SettingPasskey_List", map);
        } else {
            map.put("passkeyCount", ConnectionServiceManager.TYPE_NONE);
            aj1.j.i(baseActivity.getPage(), "SettingPasskey_List", map);
        }
    }

    @Override // m61.g
    public final void onFailed(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970340219")) {
            iSurgeon.surgeon$dispatch("1970340219", new Object[]{this, str, str2});
            return;
        }
        AlgBaseActivity algBaseActivity = this.a;
        if (algBaseActivity.isFinishing() || algBaseActivity.isDestroyed()) {
            return;
        }
        if (!"9999".equals(str)) {
            ToastUtil.b(com.aidc.immortal.a.a, 0, str2);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131891144));
        }
    }
}
