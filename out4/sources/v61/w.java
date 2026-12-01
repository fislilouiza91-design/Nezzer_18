package v61;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSMSCodeReqFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SMSCodeVerificationParam a;
    public final /* synthetic */ SkyReloginSMSCodeReqFragment b;

    public w(SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment, SMSCodeVerificationParam sMSCodeVerificationParam) {
        this.b = skyReloginSMSCodeReqFragment;
        this.a = sMSCodeVerificationParam;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404938547")) {
            iSurgeon.surgeon$dispatch("1404938547", new Object[]{this, view});
            return;
        }
        StringBuilder sb = new StringBuilder();
        SMSCodeVerificationParam sMSCodeVerificationParam = this.a;
        sb.append(sMSCodeVerificationParam.countryNum);
        sb.append("-");
        sb.append(sMSCodeVerificationParam.cellphone);
        String string = sb.toString();
        SkyReloginFrameFragment skyReloginFrameFragment = this.b.w;
        if (skyReloginFrameFragment != null) {
            skyReloginFrameFragment.U2(string);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668447900")) {
            iSurgeon.surgeon$dispatch("-668447900", new Object[]{this, textPaint});
        } else {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }
}
