package nz0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.w;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f63556b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f63557a = new HashMap();

    public static final class a extends w<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.service.utils.w
        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1961173862") ? (c) iSurgeon.surgeon$dispatch("-1961173862", new Object[]{this}) : new c();
        }
    }

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1593923756") ? (c) iSurgeon.surgeon$dispatch("1593923756", new Object[0]) : f63556b.b();
    }

    public final b a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224944308")) {
            return (b) iSurgeon.surgeon$dispatch("-224944308", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (b) this.f63557a.remove(str);
    }

    public final void c(String str, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809072507")) {
            iSurgeon.surgeon$dispatch("-1809072507", new Object[]{this, str, bVar});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f63557a.put(str, bVar);
        }
    }
}
