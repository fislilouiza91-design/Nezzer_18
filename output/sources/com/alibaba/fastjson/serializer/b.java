package com.alibaba.fastjson.serializer;

import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.d0;
import com.facebook.p;
import com.google.firebase.components.d;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import kotlin.jvm.internal.i;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements d, FeatureManager.a {
    public static int a(int i12, int i13, int i14, int i15) {
        return ((i12 * i13) / i14) + i15;
    }

    public static String c(int i12, String str, StringBuilder sb2) {
        sb2.append(i12);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            String str = com.facebook.appevents.cloudbridge.b.f42309b;
            try {
                GraphRequest graphRequest = new GraphRequest(null, i.l("/cloudbridge_settings", p.b()), null, HttpMethod.GET, new com.facebook.appevents.cloudbridge.a(), 32);
                d0.a aVar = d0.f42562d;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                d0.a.b(loggingBehavior, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
                graphRequest.d();
            } catch (JSONException e12) {
                d0.a aVar2 = d0.f42562d;
                LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                d0.a.b(loggingBehavior2, str, " \n\nGraph Request Exception: \n=============\n%s\n\n ", kotlin.b.b(e12));
            }
        }
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        return ExecutorsRegistrar.f46406a.get();
    }
}
