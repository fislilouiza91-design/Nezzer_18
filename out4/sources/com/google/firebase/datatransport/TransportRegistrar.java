package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.c;
import com.facebook.m;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.b;
import dl1.f;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kh1.d;
import lh1.a;
import nh1.j;
import nh1.s;
import nh1.t;
import nh1.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static d lambda$getComponents$0(b bVar) {
        Set setSingleton;
        byte[] bytes;
        v.b((Context) bVar.a(Context.class));
        v vVarA = v.a();
        a aVar = a.e;
        vVarA.getClass();
        if (aVar != null) {
            aVar.getClass();
            setSingleton = Collections.unmodifiableSet(a.d);
        } else {
            setSingleton = Collections.singleton(new kh1.b("proto"));
        }
        j.a aVarA = s.a();
        aVar.getClass();
        aVarA.a = "cct";
        String str = aVar.a;
        String str2 = aVar.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = m.c("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        aVarA.b = bytes;
        return new t(setSingleton, aVarA.a(), vVarA);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.a<?>> getComponents() {
        com.google.firebase.components.a.C0038a c0038aA = com.google.firebase.components.a.a(d.class);
        c0038aA.a = LIBRARY_NAME;
        c0038aA.a(com.google.firebase.components.j.a(Context.class));
        c0038aA.f = new c(5);
        return Arrays.asList(c0038aA.b(), f.a(LIBRARY_NAME, "18.1.7"));
    }
}
