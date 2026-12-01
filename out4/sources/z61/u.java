package z61;

import com.alibaba.sky.auth.user.pojo.PasskeyRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import com.aliexpress.sky.user.util.c0;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements m61.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeySettingActivity a;

    public u(SkyPasskeySettingActivity skyPasskeySettingActivity) {
        this.a = skyPasskeySettingActivity;
    }

    @Override // m61.h
    public final void a(@Nullable PasskeyRegisterResult passkeyRegisterResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696979523")) {
            iSurgeon.surgeon$dispatch("696979523", new Object[]{this, passkeyRegisterResult});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        Objects.toString(passkeyRegisterResult);
        if (passkeyRegisterResult.isSuccess() && passkeyRegisterResult.getCode() == 0) {
            SkyPasskeySettingActivity.access$refreshList(baseActivity);
            c0.o(baseActivity.getPage(), "SettingPasskey_Success", null);
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886183));
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page", baseActivity.getPage());
        linkedHashMap.put("errorCode", String.valueOf(Integer.valueOf(passkeyRegisterResult.getCode())));
        linkedHashMap.put("errorMsg", String.valueOf(passkeyRegisterResult.getCodeInfo()));
        c0.o(baseActivity.getPage(), "SettingPasskey_Failed", linkedHashMap);
        if (x.f(passkeyRegisterResult.getCodeInfo())) {
            ToastUtil.b(com.aidc.immortal.a.a, 0, passkeyRegisterResult.getCodeInfo());
        } else {
            AEApp aEApp2 = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp2, 0, aEApp2.getString(2131886171));
        }
    }

    @Override // m61.h
    public final void onFailed(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181594245")) {
            iSurgeon.surgeon$dispatch("-1181594245", new Object[]{this, str, str2});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseActivity baseActivity = this.a;
        linkedHashMap.put("page", baseActivity.getPage());
        linkedHashMap.put("errorCode", String.valueOf(str));
        linkedHashMap.put("errorMsg", String.valueOf(str2));
        c0.o(baseActivity.getPage(), "SettingPasskey_Failed", linkedHashMap);
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        baseActivity.q();
        if (!"9999".equals(str)) {
            ToastUtil.b(com.aidc.immortal.a.a, 0, str2);
        } else {
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
        }
    }
}
