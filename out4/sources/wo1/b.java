package wo1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.message.kit.network.Cancelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements b61.b, Cancelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public b61.b a;
    public hc.e b;
    public volatile boolean c;

    public final void a(@NonNull hc.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036185373")) {
            iSurgeon.surgeon$dispatch("2036185373", new Object[]{this, eVar});
        } else if (this.c) {
            eVar.c();
        } else {
            this.b = eVar;
        }
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047364208")) {
            iSurgeon.surgeon$dispatch("2047364208", new Object[]{this});
            return;
        }
        this.c = true;
        hc.e eVar = this.b;
        if (eVar != null) {
            eVar.c();
            this.b = null;
            this.a = null;
        }
    }

    public final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064241131") ? ((Boolean) iSurgeon.surgeon$dispatch("1064241131", new Object[]{this})).booleanValue() : this.c;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        b61.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373748531")) {
            iSurgeon.surgeon$dispatch("-373748531", new Object[]{this, businessResult});
        } else {
            if (this.c || (bVar = this.a) == null) {
                return;
            }
            bVar.onBusinessResult(businessResult);
            this.a = null;
        }
    }
}
