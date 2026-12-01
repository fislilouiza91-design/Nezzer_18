package l40;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;

    public b(String str) {
        this.a = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287922059")) {
            iSurgeon.surgeon$dispatch("1287922059", new Object[]{this, view});
            return;
        }
        HashMap map = new HashMap();
        String str = this.a;
        map.put("targetUrl", str);
        i.F("Home", "Policy_Click", map);
        Nav.d(com.aidc.immortal.a.a).z(str);
    }
}
