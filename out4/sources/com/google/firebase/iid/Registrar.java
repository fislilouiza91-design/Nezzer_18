package com.google.firebase.iid;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.aliexpress.w.library.widget.CodeInputView;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.l;
import dl1.f;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import mk1.e;
import uk1.g;
import uk1.h;
import uk1.k;
import uk1.m;
import uk1.n;
import xi1.b0;
import xi1.i;
import xi1.j;
import xk1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
@KeepForSdk
public final class Registrar implements ComponentRegistrar {

    public static class a implements vk1.a {
        public final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // vk1.a
        public final String a() {
            return this.a.h();
        }

        @Override // vk1.a
        public final void b(@NonNull String str) throws IOException {
            FirebaseInstanceId firebaseInstanceId = this.a;
            FirebaseInstanceId.d(firebaseInstanceId.b);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                throw new IOException("MAIN_THREAD");
            }
            String strF = firebaseInstanceId.f();
            h hVar = firebaseInstanceId.d;
            hVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("delete", "1");
            firebaseInstanceId.a(hVar.a(strF, str, CodeInputView.MASK_TEXT, bundle).h(uk1.a.a, new g(hVar)));
            com.google.firebase.iid.a aVar = FirebaseInstanceId.j;
            String strG = firebaseInstanceId.g();
            synchronized (aVar) {
                String strB = com.google.firebase.iid.a.b(strG, str, CodeInputView.MASK_TEXT);
                SharedPreferences.Editor editorEdit = aVar.a.edit();
                editorEdit.remove(strB);
                editorEdit.commit();
            }
        }

        @Override // vk1.a
        public final void c(l lVar) {
            this.a.h.add(lVar);
        }

        @Override // vk1.a
        public final xi1.g<String> d() {
            FirebaseInstanceId firebaseInstanceId = this.a;
            String strH = firebaseInstanceId.h();
            if (strH != null) {
                return j.e(strH);
            }
            e eVar = firebaseInstanceId.b;
            FirebaseInstanceId.d(eVar);
            String strC = k.c(eVar);
            return ((b0) j.e(null).i(firebaseInstanceId.a, new uk1.b(firebaseInstanceId, strC, CodeInputView.MASK_TEXT))).h(i.a, n.a);
        }
    }

    public static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(com.google.firebase.components.b bVar) {
        return new FirebaseInstanceId((e) bVar.a(e.class), bVar.e(dl1.g.class), bVar.e(HeartBeatInfo.class), (d) bVar.a(d.class));
    }

    public static final /* synthetic */ vk1.a lambda$getComponents$1$Registrar(com.google.firebase.components.b bVar) {
        return new a((FirebaseInstanceId) bVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<com.google.firebase.components.a<?>> getComponents() {
        com.google.firebase.components.a.C0038a c0038aA = com.google.firebase.components.a.a(FirebaseInstanceId.class);
        c0038aA.a(com.google.firebase.components.j.a(e.class));
        c0038aA.a(new com.google.firebase.components.j(0, 1, dl1.g.class));
        c0038aA.a(new com.google.firebase.components.j(0, 1, HeartBeatInfo.class));
        c0038aA.a(com.google.firebase.components.j.a(d.class));
        c0038aA.f = uk1.l.a;
        c0038aA.c(1);
        com.google.firebase.components.a aVarB = c0038aA.b();
        com.google.firebase.components.a.C0038a c0038aA2 = com.google.firebase.components.a.a(vk1.a.class);
        c0038aA2.a(com.google.firebase.components.j.a(FirebaseInstanceId.class));
        c0038aA2.f = m.a;
        return Arrays.asList(aVarB, c0038aA2.b(), f.a("fire-iid", "21.1.0"));
    }
}
