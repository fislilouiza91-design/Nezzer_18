package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements xi1.c, uh1.a.InterfaceC0998a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f46567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Cloneable f46568b;

    public /* synthetic */ e(Object obj, Cloneable cloneable) {
        this.f46567a = obj;
        this.f46568b = cloneable;
    }

    @Override // xi1.c
    public void a(xi1.g gVar) {
        ((EnhancedIntentService) this.f46567a).lambda$onStartCommand$1((Intent) this.f46568b, gVar);
    }

    @Override // uh1.a.InterfaceC0998a
    public Object execute() {
        sh1.f fVar = (sh1.f) this.f46567a;
        fVar.getClass();
        for (Map.Entry entry : ((HashMap) this.f46568b).entrySet()) {
            fVar.f68279i.k(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }
}
