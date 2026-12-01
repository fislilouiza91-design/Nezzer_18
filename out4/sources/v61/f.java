package v61;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.ui.SkyVerifyActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ EmailVerifyRequestParams a;
    public final /* synthetic */ SkyReloginPassFragment b;

    public class a implements SkyBusinessFragment.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ EmailSendCodeResult a;

        public a(EmailSendCodeResult emailSendCodeResult) {
            this.a = emailSendCodeResult;
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-555898343")) {
                iSurgeon.surgeon$dispatch("-555898343", new Object[]{this});
            } else {
                f.this.b.H2(this.a.codeInfo);
            }
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1051674019")) {
                iSurgeon.surgeon$dispatch("-1051674019", new Object[]{this});
            }
        }
    }

    public f(SkyReloginPassFragment skyReloginPassFragment, EmailVerifyRequestParams emailVerifyRequestParams) {
        this.b = skyReloginPassFragment;
        this.a = emailVerifyRequestParams;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679645069")) {
            iSurgeon.surgeon$dispatch("679645069", new Object[]{this, businessResult});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.b;
        if (skyReloginPassFragment.isAdded() && skyReloginPassFragment.isAlive()) {
            if (!businessResult.isSuccessful()) {
                Exception exception = businessResult.getException();
                Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) exception.getMessage(), 1).show();
                com.alibaba.aliexpress.painter.util.k.c("ReloginPassFragment", exception.getMessage(), new Object[0]);
                dm.j.a("SkyReloginPassFragment_SendEmailVerifyCode_Error", exception);
                return;
            }
            Object data = businessResult.getData();
            if (data instanceof EmailSendCodeResult) {
                EmailSendCodeResult emailSendCodeResult = (EmailSendCodeResult) data;
                int i = emailSendCodeResult.code;
                if (i != 10) {
                    if (i == 700005) {
                        skyReloginPassFragment.K2(2131890969, 2131890970, new a(emailSendCodeResult));
                        return;
                    } else {
                        Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) emailSendCodeResult.codeInfo, 0).show();
                        return;
                    }
                }
                skyReloginPassFragment.h = emailSendCodeResult.returnObject.safeTicket;
                String str = skyReloginPassFragment.n;
                Serializable serializable = this.a;
                ((EmailVerifyRequestParams) serializable).email = str;
                ((EmailVerifyRequestParams) serializable).isLogin = true;
                ((EmailVerifyRequestParams) serializable).accountHavePassword = false;
                ((EmailVerifyRequestParams) serializable).accountHavePasskey = skyReloginPassFragment.F;
                Intent intent = new Intent((Context) skyReloginPassFragment.getActivity(), (Class<?>) SkyVerifyActivity.class);
                intent.putExtra("verifyRequestIntentParam", serializable);
                skyReloginPassFragment.startActivity(intent);
            }
        }
    }
}
