package com.aliexpress.sky.user.ui.passkey;

import android.os.Handler;
import androidx.activity.k;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.c0;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import m61.c;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186721504")) {
            iSurgeon.surgeon$dispatch("-1186721504", new Object[]{str});
        } else {
            i.f(str, "$result");
            ToastUtil.b(com.aidc.immortal.a.a, 0, str);
        }
    }

    @Override // m61.c
    public final void a(@Nullable PasskeyCreateAccountResult passkeyCreateAccountResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577915565")) {
            iSurgeon.surgeon$dispatch("-1577915565", new Object[]{this, passkeyCreateAccountResult});
            return;
        }
        a aVar = this.a;
        SkyBaseTrackFragment skyBaseTrackFragmentD = aVar.d();
        if (skyBaseTrackFragmentD != null && skyBaseTrackFragmentD.isAdded() && skyBaseTrackFragmentD.isAlive()) {
            if (passkeyCreateAccountResult.getReturnObject() == null) {
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.b(aEApp, 0, aEApp.getString(2131886171));
                return;
            }
            c0.o(skyBaseTrackFragmentD.getPage(), "passkey_register_success", new LinkedHashMap());
            SafeAuthLoginInfo returnObject = passkeyCreateAccountResult.getReturnObject();
            i.e(returnObject, "result.returnObject");
            a.b(aVar, returnObject);
            try {
                obj = Result.constructor-impl(pl.a.h().i());
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            LoginInfo loginInfo = (LoginInfo) obj;
            if (loginInfo != null) {
                SkyShellActivity.saveUserLoginHistoryRecords(com.aidc.immortal.a.a, loginInfo);
                a.InterfaceC0008a interfaceC0008a = aVar.b;
                if (interfaceC0008a != null) {
                    interfaceC0008a.onPasskeyCreateAccountSuccess(loginInfo);
                }
            }
        }
    }

    @Override // m61.c
    public final void onFailed(@Nullable String str, @Nullable String str2) {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749596943")) {
            iSurgeon.surgeon$dispatch("1749596943", new Object[]{this, str, str2});
            return;
        }
        SkyBaseTrackFragment skyBaseTrackFragmentD = this.a.d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("page", skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null);
        linkedHashMap.put("errorCode", str);
        linkedHashMap.put("errorMsg", str2);
        c0.o(skyBaseTrackFragmentD != null ? skyBaseTrackFragmentD.getPage() : null, "passkey_register_fail", linkedHashMap);
        String str3 = str + ':' + str2;
        if (skyBaseTrackFragmentD == null || (handler = skyBaseTrackFragmentD.a) == null) {
            return;
        }
        handler.post(new k(str3, 3));
    }
}
