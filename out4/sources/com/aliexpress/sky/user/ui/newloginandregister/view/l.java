package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public l(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956245333")) {
            iSurgeon.surgeon$dispatch("-956245333", new Object[]{this, businessResult});
            return;
        }
        if (!businessResult.isSuccessful()) {
            Exception exception = businessResult.getException();
            Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) exception.getMessage(), 1).show();
            com.alibaba.aliexpress.painter.util.k.c("SkyEmailRegisterVerifyFrameFragment", exception.getMessage(), new Object[0]);
            return;
        }
        Object data = businessResult.getData();
        if (data instanceof EmailSendCodeResult) {
            EmailSendCodeResult emailSendCodeResult = (EmailSendCodeResult) data;
            int i = emailSendCodeResult.code;
            SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
            if (i == 10) {
                skyEmailVerifyFrameFragmentV2.h.safeTicket = emailSendCodeResult.returnObject.safeTicket;
            } else if (i == 700005) {
                skyEmailVerifyFrameFragmentV2.T2(emailSendCodeResult.codeInfo);
            } else {
                Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) emailSendCodeResult.codeInfo, 0).show();
            }
        }
    }
}
