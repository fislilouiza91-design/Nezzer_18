package com.alibaba.sky.auth.snsuser.ui;

import android.content.DialogInterface;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements DialogInterface.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsLoginActivity a;

    public g(SnsLoginActivity snsLoginActivity) {
        this.a = snsLoginActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953766367")) {
            iSurgeon.surgeon$dispatch("-953766367", new Object[]{this, dialogInterface, Integer.valueOf(i)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
            } catch (Exception e) {
                l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                j.a("SnsLoginActivity_DialogDismiss_Error", e);
            }
        }
        LoginErrorInfo loginErrorInfo = new LoginErrorInfo();
        loginErrorInfo.err_code = SecExceptionCode.SEC_ERROR_ORANGE;
        loginErrorInfo.err_msg = InitSecurityBridge.BLANK_STRING;
        loginErrorInfo.snsAuthInfo = null;
        this.a.l(loginErrorInfo);
    }
}
