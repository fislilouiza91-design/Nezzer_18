package c71;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnKeyListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MobileNumberVerificationCodeView a;

    public b(MobileNumberVerificationCodeView mobileNumberVerificationCodeView) {
        this.a = mobileNumberVerificationCodeView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617440207")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1617440207", new Object[]{this, view, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        MobileNumberVerificationCodeView.access$100(this.a);
        return true;
    }
}
