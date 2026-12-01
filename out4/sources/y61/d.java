package y61;

import android.os.Handler;
import com.alibaba.aliexpresshd.home.ui.c0;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import zl.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements j<EmailSendCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;
    public final /* synthetic */ boolean b;

    public d(c cVar, boolean z) {
        this.a = cVar;
        this.b = z;
    }

    public static void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398380800")) {
            iSurgeon.surgeon$dispatch("1398380800", new Object[]{cVar});
        } else {
            i.f(cVar, "this$0");
            cVar.f = false;
        }
    }

    public final void onFailed(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966951267")) {
            iSurgeon.surgeon$dispatch("966951267", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        c cVar = this.a;
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = cVar.b;
        if (skyLoginOrRegisterFragment != null) {
            skyLoginOrRegisterFragment.T3(true);
        }
        cVar.f = false;
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = cVar.b;
        if (skyLoginOrRegisterFragment2 != null) {
            skyLoginOrRegisterFragment2.Q3(i, str);
        }
    }

    public final void onSuccess(Object obj) {
        Handler handlerP3;
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment;
        EmailSendCodeResult.VerifyResult verifyResult;
        EmailSendCodeResult emailSendCodeResult = (EmailSendCodeResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614175744")) {
            iSurgeon.surgeon$dispatch("-1614175744", new Object[]{this, emailSendCodeResult});
            return;
        }
        c cVar = this.a;
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment2 = cVar.b;
        if (skyLoginOrRegisterFragment2 != null) {
            skyLoginOrRegisterFragment2.T3(true);
        }
        String str = (emailSendCodeResult == null || (verifyResult = emailSendCodeResult.returnObject) == null) ? null : verifyResult.safeTicket;
        cVar.a = str;
        if (str != null && (skyLoginOrRegisterFragment = cVar.b) != null) {
            skyLoginOrRegisterFragment.Y3(str);
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment3 = cVar.b;
        if (skyLoginOrRegisterFragment3 != null) {
            skyLoginOrRegisterFragment3.d4("EmailLogin", this.b);
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment4 = cVar.b;
        if (skyLoginOrRegisterFragment4 == null || (handlerP3 = skyLoginOrRegisterFragment4.p3()) == null) {
            return;
        }
        handlerP3.postDelayed(new c0(cVar, 2), 2000L);
    }
}
