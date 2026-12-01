package z61;

import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements SkyEditTextForEmailOrPhone.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyBindActivity a;

    public f(SkyPasskeyBindActivity skyPasskeyBindActivity) {
        this.a = skyPasskeyBindActivity;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696345272")) {
            iSurgeon.surgeon$dispatch("-1696345272", new Object[]{this});
            return;
        }
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
        RelativeLayout relativeLayout = skyPasskeyBindActivity.o;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        RelativeLayout relativeLayout2 = skyPasskeyBindActivity.o;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234162);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862065937")) {
            iSurgeon.surgeon$dispatch("-1862065937", new Object[]{this});
            return;
        }
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
        RelativeLayout relativeLayout = skyPasskeyBindActivity.o;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(true);
        }
        RelativeLayout relativeLayout2 = skyPasskeyBindActivity.o;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234149);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290561313")) {
            iSurgeon.surgeon$dispatch("290561313", new Object[]{this});
            return;
        }
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.a;
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyPasskeyBindActivity.n;
        kotlin.jvm.internal.i.c(skyEditTextForEmailOrPhone);
        if (x.c(skyEditTextForEmailOrPhone.getText())) {
            SkyPasskeyBindActivity.access$onEmptyEdit(skyPasskeyBindActivity);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395386149")) {
            iSurgeon.surgeon$dispatch("-1395386149", new Object[]{this});
        }
    }
}
