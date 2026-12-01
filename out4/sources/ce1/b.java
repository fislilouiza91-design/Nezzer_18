package ce1;

import androidx.lifecycle.a1;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WalletHomeCardRepository a;

    public b(@NotNull WalletHomeCardRepository walletHomeCardRepository) {
        this.a = walletHomeCardRepository;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733256652")) {
            return (T) iSurgeon.surgeon$dispatch("1733256652", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new AStoreWalletHomeMyCardModel(new e0(), this.a);
    }
}
