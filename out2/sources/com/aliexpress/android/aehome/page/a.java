package com.aliexpress.android.aehome.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    public final void a(boolean z, @NotNull NewHomeFragment$consumeDeferredRefreshIfVisible$1 newHomeFragment$consumeDeferredRefreshIfVisible$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1569256551")) {
            iSurgeon.surgeon$dispatch("-1569256551", new Object[]{this, Boolean.valueOf(z), newHomeFragment$consumeDeferredRefreshIfVisible$1});
        } else if (z && this.a) {
            this.a = false;
            newHomeFragment$consumeDeferredRefreshIfVisible$1.invoke();
        }
    }

    public final void b(boolean z, @NotNull NewHomeFragment$requestEventRefresh$1 newHomeFragment$requestEventRefresh$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26868706")) {
            iSurgeon.surgeon$dispatch("-26868706", new Object[]{this, Boolean.valueOf(z), newHomeFragment$requestEventRefresh$1});
        } else if (z) {
            newHomeFragment$requestEventRefresh$1.invoke();
        } else {
            this.a = true;
        }
    }
}
