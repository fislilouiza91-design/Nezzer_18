package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.AnalyticsConnectorImpl;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.a;
import com.google.firebase.components.b;
import com.google.firebase.components.j;
import com.google.firebase.components.p;
import dl1.f;
import java.util.Arrays;
import java.util.List;
import mk1.e;
import sk1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<a<?>> getComponents() {
        a.C0038a c0038aA = a.a(AnalyticsConnector.class);
        c0038aA.a(j.a(e.class));
        c0038aA.a(j.a(Context.class));
        c0038aA.a(j.a(d.class));
        zzb zzbVar = new com.google.firebase.components.d() { // from class: com.google.firebase.analytics.connector.internal.zzb
            @Override // com.google.firebase.components.d
            public final Object create(b bVar) {
                return AnalyticsConnectorImpl.getInstance((e) bVar.a(e.class), (Context) bVar.a(Context.class), (d) bVar.a(d.class));
            }
        };
        p.a(zzbVar, "Null factory");
        c0038aA.f = zzbVar;
        c0038aA.c(2);
        return Arrays.asList(c0038aA.b(), f.a("fire-analytics", "21.3.0"));
    }
}
