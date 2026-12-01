package com.aliexpress.app.init.tasks;

import android.content.Context;
import com.aliexpress.module.addon.anc.engine.ANCAddOnBaseViewModel;
import com.google.firebase.components.Qualified;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements zg0.c, yu1.g, com.google.firebase.components.d {
    public final /* synthetic */ Object a;

    public /* synthetic */ m(Object obj) {
        this.a = obj;
    }

    public void accept(Object obj) {
        ANCAddOnBaseViewModel.N0((ANCAddOnBaseViewModel.refresh.2) this.a, obj);
    }

    public Object create(com.google.firebase.components.b bVar) {
        com.google.firebase.components.q qVar = (com.google.firebase.components.q) bVar;
        return new com.google.firebase.heartbeatinfo.a((Context) qVar.a(Context.class), ((mk1.e) qVar.a(mk1.e.class)).d(), qVar.f(tk1.e.class), qVar.e(dl1.g.class), (Executor) qVar.d((Qualified) this.a));
    }

    public void onConfigUpdate(String str, Map map) {
        InitSecurityBridge.onExcute$lambda$0((InitSecurityBridge) this.a, str, map);
    }
}
