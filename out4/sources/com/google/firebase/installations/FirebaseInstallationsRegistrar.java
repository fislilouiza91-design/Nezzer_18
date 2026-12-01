package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.alibaba.aliexpresshd.home.ui.r0;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Qualified;
import com.google.firebase.components.b;
import com.google.firebase.components.j;
import com.google.firebase.concurrent.SequentialExecutor;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import mk1.e;
import tk1.f;
import tk1.g;
import xk1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static d lambda$getComponents$0(b bVar) {
        return new a((e) bVar.a(e.class), bVar.e(g.class), (ExecutorService) bVar.d(new Qualified(Background.class, ExecutorService.class)), new SequentialExecutor((Executor) bVar.d(new Qualified(Blocking.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.a<?>> getComponents() {
        com.google.firebase.components.a.C0038a c0038aA = com.google.firebase.components.a.a(d.class);
        c0038aA.a = LIBRARY_NAME;
        c0038aA.a(j.a(e.class));
        c0038aA.a(new j(0, 1, g.class));
        c0038aA.a(new j((Qualified<?>) new Qualified(Background.class, ExecutorService.class), 1, 0));
        c0038aA.a(new j((Qualified<?>) new Qualified(Blocking.class, Executor.class), 1, 0));
        c0038aA.f = new r0();
        com.google.firebase.components.a aVarB = c0038aA.b();
        f fVar = new f();
        com.google.firebase.components.a.C0038a c0038aA2 = com.google.firebase.components.a.a(tk1.e.class);
        c0038aA2.e = 1;
        c0038aA2.f = new com.alibaba.aliexpress.android.search.activate.nav.activate.f(fVar, 4);
        return Arrays.asList(aVarB, c0038aA2.b(), dl1.f.a(LIBRARY_NAME, "17.1.4"));
    }
}
