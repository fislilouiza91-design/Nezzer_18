package com.alibaba.fastjson.serializer;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.d0;
import com.facebook.p;
import com.google.firebase.components.d;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.i;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements d, FeatureManager.a {
    public static int a(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static String c(int i10, String str, StringBuilder sb2) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public void b(boolean z10) {
        if (z10) {
            String str = com.facebook.appevents.cloudbridge.b.b;
            try {
                GraphRequest graphRequest = new GraphRequest((AccessToken) null, i.l("/cloudbridge_settings", p.b()), (Bundle) null, HttpMethod.GET, new com.facebook.appevents.cloudbridge.a(), 32);
                d0.a aVar = d0.d;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                d0.a.b(loggingBehavior, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", new Object[]{graphRequest});
                graphRequest.d();
            } catch (JSONException e10) {
                d0.a aVar2 = d0.d;
                LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                d0.a.b(loggingBehavior2, str, " \n\nGraph Request Exception: \n=============\n%s\n\n ", new Object[]{kotlin.b.b(e10)});
            }
        }
    }

    public Object create(com.google.firebase.components.b bVar) {
        return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
    }
}
