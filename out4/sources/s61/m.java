package s61;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySnsEmailExistLoginFragmentV2 a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ BusinessResult a;

        public a(BusinessResult businessResult) {
            this.a = businessResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1439512874")) {
                iSurgeon.surgeon$dispatch("1439512874", new Object[]{this});
                return;
            }
            BusinessResult businessResult = this.a;
            if (businessResult.isSuccessful()) {
                Object data = businessResult.getData();
                if (!(data instanceof EmailSendCodeResult)) {
                    Exception exception = businessResult.getException();
                    Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) exception.getMessage(), 1).show();
                    Handler handler = SkySnsEmailExistLoginFragmentV2.L;
                    com.alibaba.aliexpress.painter.util.k.c("SkySnsEmailExistLoginFragmentV2", exception.getMessage(), new Object[0]);
                    return;
                }
                EmailSendCodeResult emailSendCodeResult = (EmailSendCodeResult) data;
                int i = emailSendCodeResult.code;
                SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = m.this.a;
                if (i != 10) {
                    skySnsEmailExistLoginFragmentV2.J.g(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y, com.alibaba.fastjson.serializer.b.c(emailSendCodeResult.code, "", new StringBuilder()), emailSendCodeResult.codeInfo);
                    Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) emailSendCodeResult.codeInfo, 0).show();
                } else {
                    skySnsEmailExistLoginFragmentV2.J.h(skySnsEmailExistLoginFragmentV2.getPage(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.y);
                    skySnsEmailExistLoginFragmentV2.D = emailSendCodeResult.returnObject.safeTicket;
                    Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) emailSendCodeResult.codeInfo, 0).show();
                }
            }
        }
    }

    public m(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        this.a = skySnsEmailExistLoginFragmentV2;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046946443")) {
            iSurgeon.surgeon$dispatch("-1046946443", new Object[]{this, businessResult});
        } else {
            SkySnsEmailExistLoginFragmentV2.L.post(new a(businessResult));
        }
    }
}
