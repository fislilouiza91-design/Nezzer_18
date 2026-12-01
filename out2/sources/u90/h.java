package u90;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements Nav.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.module.home.v4.viewholder.a a;

        public a(com.aliexpress.module.home.v4.viewholder.a aVar) {
            this.a = aVar;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-422715782")) {
                iSurgeon.surgeon$dispatch("-422715782", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1454732467")) {
                iSurgeon.surgeon$dispatch("1454732467", new Object[]{this});
            } else {
                this.a.run();
            }
        }
    }

    public final boolean a(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649232489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1649232489", new Object[]{this, context, intent})).booleanValue();
        }
        com.aliexpress.module.home.v4.viewholder.a aVar = new com.aliexpress.module.home.v4.viewholder.a(intent, 1);
        try {
            String dataString = intent.getDataString();
            if (dataString == null || !dataString.contains("_login=true") || j61.a.b().k() || !(context instanceof Activity)) {
                aVar.run();
            } else {
                bg0.a.f((Activity) context, new a(aVar));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }
}
