package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements xi1.c, uh1.a.InterfaceC0132a {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Cloneable b;

    public /* synthetic */ e(Object obj, Cloneable cloneable) {
        this.a = obj;
        this.b = cloneable;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        ((EnhancedIntentService) this.a).lambda$onStartCommand$1((Intent) this.b, gVar);
    }

    @Override // uh1.a.InterfaceC0132a
    public Object execute() {
        sh1.f fVar = (sh1.f) this.a;
        fVar.getClass();
        for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
            fVar.i.k(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }
}
