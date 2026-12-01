package n10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule$onCreate$gabReader$1;
import m10.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final ShoppingCartFloatingModule$onCreate$gabReader$1 b;

    @Nullable
    public k10.a c;

    @NotNull
    public l10.a d = new l10.a(15);

    public a(@NotNull b bVar, @NotNull ShoppingCartFloatingModule$onCreate$gabReader$1 shoppingCartFloatingModule$onCreate$gabReader$1) {
        this.a = bVar;
        this.b = shoppingCartFloatingModule$onCreate$gabReader$1;
    }

    public final void a(@NotNull k10.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271354988")) {
            iSurgeon.surgeon$dispatch("271354988", new Object[]{this, aVar});
        } else {
            this.c = aVar;
        }
    }

    @NotNull
    public final l10.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303407017") ? (l10.a) iSurgeon.surgeon$dispatch("303407017", new Object[]{this}) : this.d;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261441199")) {
            iSurgeon.surgeon$dispatch("-261441199", new Object[]{this});
            return;
        }
        ShoppingCartFloatingModule$onCreate$gabReader$1 shoppingCartFloatingModule$onCreate$gabReader$1 = this.b;
        b bVar = this.a;
        if (!bVar.c(shoppingCartFloatingModule$onCreate$gabReader$1)) {
            this.d = new l10.a(14);
            return;
        }
        Integer numA = null;
        try {
            k10.a aVar = this.c;
            if (aVar != null) {
                numA = aVar.a();
            }
        } catch (Throwable unused) {
        }
        this.d = new l10.a(true, bVar.b(numA), bVar.a(numA), numA);
    }
}
