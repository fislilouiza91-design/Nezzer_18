package com.alibaba.snsauth.user.klarna;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.view.menu.c;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class KlarnaUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int REQUEST_CODE_KLARNA_ACCOUNT = 3000;
    private static final String TAG = "KlarnaUserPlugin";

    private SnsAuthErrorInfo buildErrorInfo(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063962095")) {
            return (SnsAuthErrorInfo) iSurgeon.surgeon$dispatch("-2063962095", new Object[]{this, Integer.valueOf(i)});
        }
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.from = getPluginName();
        return snsAuthErrorInfo;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1206306920") ? (String) iSurgeon.surgeon$dispatch("-1206306920", new Object[]{this}) : "klarna";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337847382")) {
            iSurgeon.surgeon$dispatch("-1337847382", new Object[]{this, context});
        } else {
            initialize(context, null);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568673828")) {
            iSurgeon.surgeon$dispatch("1568673828", new Object[]{this});
            return;
        }
        tm.a.b(TAG, "logout begin");
        a aVarA = b.a.a();
        if (aVarA != null) {
            aVarA.logout();
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988043104")) {
            iSurgeon.surgeon$dispatch("1988043104", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        tm.a.b(TAG, "onActivityResult begin, requestCode:" + i + ", resultCode:" + i2);
        if (i != 3000) {
            return;
        }
        SnsAuthErrorInfo snsAuthErrorInfoBuildErrorInfo = buildErrorInfo(i2);
        a aVarA = b.a.a();
        if (aVarA == null) {
            tm.a.b(TAG, "onActivityResult Klarna wrapper service is null");
            return;
        }
        if (i2 == -1) {
            tm.a.b(TAG, "onActivityResult authorization success");
            aVarA.handleActivityResult(intent, null);
            return;
        }
        if (i2 == 0) {
            tm.a.b(TAG, "onActivityResult authorization canceled by user");
            snsAuthErrorInfoBuildErrorInfo.err_code = SnsAuthErrorInfo.KLARNA_AUTH_CANCELED;
            snsAuthErrorInfoBuildErrorInfo.err_msg = "Authorization canceled by user";
            aVarA.handleActivityResult(null, snsAuthErrorInfoBuildErrorInfo);
            return;
        }
        tm.a.b(TAG, "onActivityResult authorization failed with resultCode:" + i2);
        snsAuthErrorInfoBuildErrorInfo.err_code = SnsAuthErrorInfo.KLARNA_AUTH_FAILED;
        snsAuthErrorInfoBuildErrorInfo.err_msg = c.a(i2, "Authorization failed with resultCode: ");
        aVarA.handleActivityResult(intent, snsAuthErrorInfoBuildErrorInfo);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067415677")) {
            iSurgeon.surgeon$dispatch("2067415677", new Object[]{this, activity, aVar});
            return;
        }
        tm.a.b(TAG, "snsAuthLogin begin");
        if (activity == null) {
            tm.a.b(TAG, "snsAuthLogin activity is null");
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.from = "klarna";
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.KLARNA_AUTH_PARAM_ACTIVITY_IS_NULL;
            snsAuthErrorInfo.err_msg = "Activity is null";
            ((sm.b) aVar).b(snsAuthErrorInfo);
            return;
        }
        a aVarA = b.a.a();
        if (aVarA != null) {
            aVarA.snsAuthLogin(activity, aVar);
            return;
        }
        tm.a.b(TAG, "snsAuthLogin Klarna sdk not installed");
        SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
        snsAuthErrorInfo2.from = "klarna";
        snsAuthErrorInfo2.err_code = 101;
        snsAuthErrorInfo2.err_msg = "Klarna sdk not installed";
        ((sm.b) aVar).b(snsAuthErrorInfo2);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56055034")) {
            iSurgeon.surgeon$dispatch("-56055034", new Object[]{this, context, obj});
            return;
        }
        tm.a.b(TAG, "initialize begin");
        b bVar = b.a;
        if (!bVar.b()) {
            System.out.println("isKlarnaModuleInstalled: false");
            return;
        }
        a aVarA = bVar.a();
        if (context == null || aVarA == null) {
            return;
        }
        aVarA.initApplication(context);
        tm.a.b(TAG, "initialize success");
    }
}
