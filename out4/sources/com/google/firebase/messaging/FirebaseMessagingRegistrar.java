package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(com.google.firebase.components.b bVar) {
        return new FirebaseMessaging((mk1.e) bVar.a(mk1.e.class), (vk1.a) bVar.a(vk1.a.class), bVar.e(dl1.g.class), bVar.e(HeartBeatInfo.class), (xk1.d) bVar.a(xk1.d.class), (kh1.d) bVar.a(kh1.d.class), (sk1.d) bVar.a(sk1.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<com.google.firebase.components.a<?>> getComponents() {
        com.google.firebase.components.a.C0038a c0038aA = com.google.firebase.components.a.a(FirebaseMessaging.class);
        c0038aA.a = LIBRARY_NAME;
        c0038aA.a(com.google.firebase.components.j.a(mk1.e.class));
        c0038aA.a(new com.google.firebase.components.j(0, 0, vk1.a.class));
        c0038aA.a(new com.google.firebase.components.j(0, 1, dl1.g.class));
        c0038aA.a(new com.google.firebase.components.j(0, 1, HeartBeatInfo.class));
        c0038aA.a(new com.google.firebase.components.j(0, 0, kh1.d.class));
        c0038aA.a(com.google.firebase.components.j.a(xk1.d.class));
        c0038aA.a(com.google.firebase.components.j.a(sk1.d.class));
        c0038aA.f = new android.taobao.windvane.extra.uc.v();
        c0038aA.c(1);
        return Arrays.asList(c0038aA.b(), dl1.f.a(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
