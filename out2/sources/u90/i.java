package u90;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = 0;

    @Override // u90.b
    public final String a(Context context, android.taobao.windvane.webview.h hVar, String str, Nav.b bVar) {
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18337811")) {
            return (String) iSurgeon.surgeon$dispatch("-18337811", new Object[]{this, context, hVar, str, bVar});
        }
        int i = this.a;
        this.a = i + 1;
        if (i == 0 && (strB = wd0.d.b(str, context, hVar)) != null) {
            if (strB.equals(InitSecurityBridge.BLANK_STRING)) {
                this.a--;
                return null;
            }
            str = strB;
        }
        String strA = super.a(context, hVar, str, bVar);
        this.a--;
        return strA;
    }
}
