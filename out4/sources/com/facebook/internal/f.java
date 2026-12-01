package com.facebook.internal;

import android.content.Intent;
import android.util.Pair;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f implements androidx.activity.result.a {
    public final /* synthetic */ CallbackManagerImpl a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Ref.ObjectRef c;

    public /* synthetic */ f(CallbackManagerImpl callbackManagerImpl, int i, Ref.ObjectRef objectRef) {
        this.a = callbackManagerImpl;
        this.b = i;
        this.c = objectRef;
    }

    public final void c(Object obj) {
        CallbackManagerImpl callbackManagerImpl = this.a;
        int i = this.b;
        Ref.ObjectRef objectRef = this.c;
        Pair pair = (Pair) obj;
        if (callbackManagerImpl == null) {
            callbackManagerImpl = new CallbackManagerImpl();
        }
        Object obj2 = pair.first;
        kotlin.jvm.internal.i.e(obj2, "result.first");
        callbackManagerImpl.onActivityResult(i, ((Number) obj2).intValue(), (Intent) pair.second);
        androidx.activity.result.d dVar = (androidx.activity.result.d) objectRef.element;
        if (dVar == null) {
            return;
        }
        synchronized (dVar) {
            dVar.c();
            objectRef.element = null;
            kotlin.l lVar = kotlin.l.a;
        }
    }
}
