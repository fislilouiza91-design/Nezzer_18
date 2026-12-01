package com.aliexpress.android.aehome.modules.shipto;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.p;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.base.c;
import kotlin.jvm.internal.i;
import l2.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShipToWatcherModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean c;

    @Nullable
    public Context d;

    @NotNull
    public final ShipToWatcherModule$receiver$1 e = new BroadcastReceiver() { // from class: com.aliexpress.android.aehome.modules.shipto.ShipToWatcherModule$receiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-326981023")) {
                iSurgeon.surgeon$dispatch("-326981023", new Object[]{this, context, intent});
            } else {
                this.this$0.k(e.q().g(), "home.page.shipto.changed");
            }
        }
    };

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-339579440")) {
            iSurgeon.surgeon$dispatch("-339579440", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        FragmentActivity activity = cVar.d().getActivity();
        if (activity == null) {
            return;
        }
        this.d = activity.getApplicationContext();
        a.b(activity).c(this.e, p.a("home_ship_to_country_changed"));
        this.c = true;
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585455287")) {
            iSurgeon.surgeon$dispatch("-1585455287", new Object[]{this});
        } else if (this.c && (context = this.d) != null) {
            a.b(context).e(this.e);
            this.c = false;
            this.d = null;
        }
    }
}
