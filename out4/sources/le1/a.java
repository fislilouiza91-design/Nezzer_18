package le1;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import com.aliexpress.w.library.page.open.vm.j;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletBindPhoneRepository a;

    public a(@NotNull OpenWalletBindPhoneRepository openWalletBindPhoneRepository) {
        this.a = openWalletBindPhoneRepository;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557379190")) {
            return (T) iSurgeon.surgeon$dispatch("-557379190", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new j(this.a);
    }
}
