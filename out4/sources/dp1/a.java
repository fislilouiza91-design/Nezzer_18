package dp1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.opensdk.aus.AusManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: dp1.a$a, reason: collision with other inner class name */
    public class C0067a implements GetResultListener<String, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ g.a a;

        public C0067a(g.a aVar) {
            this.a = aVar;
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1615225334")) {
                iSurgeon.surgeon$dispatch("-1615225334", new Object[]{this, str, str2, obj});
            } else {
                this.a.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(String str, Object obj) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-459511259")) {
                iSurgeon.surgeon$dispatch("-459511259", new Object[]{this, str2, obj});
            } else {
                this.a.a(obj, "osskey", str2);
            }
        }
    }

    @Override // dp1.g
    public final void f(@NonNull String str, @NonNull g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339728470")) {
            iSurgeon.surgeon$dispatch("-339728470", new Object[]{this, str, aVar});
        } else {
            AusManager.uploadFile(str, "jpg", new C0067a(aVar));
        }
    }
}
