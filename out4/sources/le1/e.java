package le1;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.OpenWalletValuePageRepository;
import com.aliexpress.w.library.page.open.vm.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletValuePageRepository a;

    public e(@NotNull OpenWalletValuePageRepository openWalletValuePageRepository) {
        this.a = openWalletValuePageRepository;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491850117")) {
            return (T) iSurgeon.surgeon$dispatch("-491850117", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new r(this.a);
    }
}
