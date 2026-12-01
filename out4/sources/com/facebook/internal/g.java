package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    public interface a {
        @Nullable
        Bundle a();

        @Nullable
        Bundle getParameters();
    }

    @JvmStatic
    public static final boolean a(@NotNull e eVar) {
        kotlin.jvm.internal.i.f(eVar, DMRequester.HEADER_FEATURE_KEY);
        return b(eVar).b != -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    @JvmStatic
    @NotNull
    public static final g0.f b(@NotNull e eVar) {
        o.a aVar;
        kotlin.jvm.internal.i.f(eVar, DMRequester.HEADER_FEATURE_KEY);
        String strB = com.facebook.p.b();
        String action = eVar.getAction();
        String strName = eVar.name();
        kotlin.jvm.internal.i.f(action, "actionName");
        kotlin.jvm.internal.i.f(strName, "featureName");
        if (action.length() == 0 || strName.length() == 0) {
            aVar = null;
        } else {
            o oVarB = FetchedAppSettingsManager.b(strB);
            Map map = oVarB == null ? null : (Map) oVarB.f.get(action);
            if (map != null) {
                aVar = (o.a) map.get(strName);
            } else {
                aVar = null;
            }
        }
        int[] iArr = aVar == null ? null : aVar.c;
        if (iArr == null) {
            iArr = new int[]{eVar.getMinVersion()};
        }
        g0 g0Var = g0.a;
        if (!dh1.a.b(g0.class)) {
            try {
                EmptyList emptyList = (List) g0.c.get(action);
                if (emptyList == null) {
                    emptyList = EmptyList.INSTANCE;
                }
                return g0.a.k(emptyList, iArr);
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void c(@NotNull com.facebook.internal.a aVar, @NotNull a aVar2, @NotNull e eVar) {
        Intent intentS;
        Context contextA = com.facebook.p.a();
        String action = eVar.getAction();
        g0.f fVarB = b(eVar);
        int i = fVarB.b;
        if (i == -1) {
            throw new FacebookException("Cannot present this dialog. This likely means that the Facebook app is not installed.");
        }
        Bundle parameters = g0.p(i) ? aVar2.getParameters() : aVar2.a();
        if (parameters == null) {
            parameters = new Bundle();
        }
        String string = aVar.a().toString();
        Intent intent = null;
        if (!dh1.a.b(g0.class)) {
            try {
                g0.e eVar2 = fVarB.a;
                if (eVar2 != null && (intentS = g0.s(contextA, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(eVar2.c()).addCategory("android.intent.category.DEFAULT"))) != null) {
                    g0.q(intentS, string, action, fVarB.b, parameters);
                    intent = intentS;
                }
            } catch (Throwable th) {
                dh1.a.a(g0.class, th);
            }
        }
        if (intent == null) {
            throw new FacebookException("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        if (dh1.a.b(aVar)) {
            return;
        }
        try {
            aVar.c = intent;
        } catch (Throwable th2) {
            dh1.a.a(aVar, th2);
        }
    }

    @JvmStatic
    public static final void d(@NotNull com.facebook.internal.a aVar, @Nullable FacebookException facebookException) {
        kotlin.jvm.internal.i.f(aVar, "appCall");
        int i = q0.a;
        q0.b(com.facebook.p.a(), true);
        Intent intent = new Intent();
        intent.setClass(com.facebook.p.a(), FacebookActivity.class);
        intent.setAction(FacebookActivity.PASS_THROUGH_CANCEL_ACTION);
        g0 g0Var = g0.a;
        g0.q(intent, aVar.a().toString(), null, g0.l(), g0.c(facebookException));
        if (dh1.a.b(aVar)) {
            return;
        }
        try {
            aVar.c = intent;
        } catch (Throwable th) {
            dh1.a.a(aVar, th);
        }
    }

    @JvmStatic
    public static final void e(@NotNull com.facebook.internal.a aVar, @Nullable String str, @Nullable Bundle bundle) {
        int i = q0.a;
        q0.b(com.facebook.p.a(), true);
        if (com.facebook.p.a().checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
            throw new IllegalStateException("No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("params", bundle);
        Intent intent = new Intent();
        g0 g0Var = g0.a;
        g0.q(intent, aVar.a().toString(), str, g0.l(), bundle2);
        intent.setClass(com.facebook.p.a(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        if (dh1.a.b(aVar)) {
            return;
        }
        try {
            aVar.c = intent;
        } catch (Throwable th) {
            dh1.a.a(aVar, th);
        }
    }
}
