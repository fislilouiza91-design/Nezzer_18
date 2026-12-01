package com.alibaba.snsauth.user.line;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LineUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int REQUEST_CODE_LINE_ACCOUNT = 2000;
    private final String TAG = "LineUserPlugin";

    private SnsAuthErrorInfo buildErrorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962261894")) {
            return (SnsAuthErrorInfo) iSurgeon.surgeon$dispatch("-962261894", new Object[]{this});
        }
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = getPluginName();
        return snsAuthErrorInfo;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1589525768") ? (String) iSurgeon.surgeon$dispatch("-1589525768", new Object[]{this}) : "line";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "361341514")) {
            iSurgeon.surgeon$dispatch("361341514", new Object[]{this, context});
        } else {
            initialize(context, null);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public boolean isPluginHasLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971843438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("971843438", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061714556")) {
            iSurgeon.surgeon$dispatch("-2061714556", new Object[]{this});
            return;
        }
        tm.a.b("LineUserPlugin", "logout");
        a aVarA = b.a.a();
        if (aVarA != null) {
            aVarA.logout();
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035391680")) {
            iSurgeon.surgeon$dispatch("2035391680", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        tm.a.b("LineUserPlugin", "onActivityResult, resultCode:" + i2);
        if (i != 2000) {
            return;
        }
        SnsAuthErrorInfo snsAuthErrorInfoBuildErrorInfo = buildErrorInfo();
        a aVarA = b.a.a();
        if (aVarA != null) {
            aVarA.handleActivityResult(intent, snsAuthErrorInfoBuildErrorInfo);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113050589")) {
            iSurgeon.surgeon$dispatch("1113050589", new Object[]{this, activity, aVar});
            return;
        }
        tm.a.b("LineUserPlugin", "snsAuthLogin");
        a aVarA = b.a.a();
        if (aVarA != null) {
            aVarA.snsAuthLogin(activity, aVar);
            return;
        }
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = "line";
        snsAuthErrorInfo.err_code = 101;
        snsAuthErrorInfo.err_msg = "Line sdk not installed";
        ((sm.b) aVar).b(snsAuthErrorInfo);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1616292954")) {
            iSurgeon.surgeon$dispatch("-1616292954", new Object[]{this, context, obj});
            return;
        }
        b bVar = b.a;
        if (!bVar.b()) {
            System.out.println("isJapanOnlyModuleInstalled: false");
            return;
        }
        a aVarA = bVar.a();
        if (context == null || aVarA == null) {
            return;
        }
        aVarA.initApplication(context);
    }
}
