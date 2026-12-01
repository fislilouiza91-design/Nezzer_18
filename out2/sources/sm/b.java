package sm;

import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.ui.SnsAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements im.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsAuthActivity a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ BaseSnsUserInfo a;

        public a(BaseSnsUserInfo baseSnsUserInfo) {
            this.a = baseSnsUserInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-120291838")) {
                iSurgeon.surgeon$dispatch("-120291838", new Object[]{this});
            } else {
                SnsAuthActivity.access$200(b.this.a, this.a);
            }
        }
    }

    /* JADX INFO: renamed from: sm.b$b, reason: collision with other inner class name */
    public class RunnableC0199b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SnsAuthErrorInfo a;

        public RunnableC0199b(SnsAuthErrorInfo snsAuthErrorInfo) {
            this.a = snsAuthErrorInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1927746301")) {
                iSurgeon.surgeon$dispatch("-1927746301", new Object[]{this});
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = this.a;
            int i = snsAuthErrorInfo.err_code;
            String str = snsAuthErrorInfo.err_msg;
            SnsAuthActivity.access$100(b.this.a, snsAuthErrorInfo);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "559766532")) {
                iSurgeon.surgeon$dispatch("559766532", new Object[]{this});
            } else {
                SnsAuthActivity.access$300(b.this.a, this.a);
            }
        }
    }

    public b(SnsAuthActivity snsAuthActivity) {
        this.a = snsAuthActivity;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444808881")) {
            iSurgeon.surgeon$dispatch("-444808881", new Object[]{this, str});
        } else {
            this.a.runOnUiThread(new c(str));
        }
    }

    public final void b(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455039266")) {
            iSurgeon.surgeon$dispatch("455039266", new Object[]{this, snsAuthErrorInfo});
        } else {
            this.a.runOnUiThread(new RunnableC0199b(snsAuthErrorInfo));
        }
    }

    public final void c(BaseSnsUserInfo baseSnsUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110609986")) {
            iSurgeon.surgeon$dispatch("-1110609986", new Object[]{this, baseSnsUserInfo});
        } else {
            this.a.runOnUiThread(new a(baseSnsUserInfo));
        }
    }
}
