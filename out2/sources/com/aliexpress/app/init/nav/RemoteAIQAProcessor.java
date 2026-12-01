package com.aliexpress.app.init.nav;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.webview.h;
import androidx.core.app.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.global.arch.navigation.service.NavExpandInterceptor;
import com.aliexpress.module.aiqa.service.remote_aiqa_service.AIQARemoteServiceFinder;
import com.aliexpress.module.feedback_remote_service.FeedbackRemoteServiceFinder;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/app/init/nav/RemoteAIQAProcessor;", "Lcom/aliexpress/global/arch/navigation/service/NavExpandInterceptor;", "<init>", "()V", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteAIQAProcessor extends NavExpandInterceptor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "453511026")) {
                return (String) iSurgeon.surgeon$dispatch("453511026", new Object[]{this, str, str2, str3});
            }
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            Matcher matcher = Pattern.compile(str2).matcher(str);
            if (matcher.find()) {
                return matcher.replaceAll(str3);
            }
            return null;
        }
    }

    public final boolean b(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri, @Nullable Nav.b bVar) {
        Object obj;
        Intent intentA;
        boolean zD = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468618479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1468618479", new Object[]{this, context, hVar, str, uri, bVar})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            zD = d(context, hVar, str, uri, bVar);
            try {
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                th = th;
                obj = Result.constructor-impl(g.a(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            return c((bVar == null || (intentA = bVar.a()) == null) ? null : intentA.getExtras(), uri, str);
        }
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x0029, B:23:0x004e, B:13:0x0032, B:15:0x0039, B:19:0x0043), top: B:31:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x0029, B:23:0x004e, B:13:0x0032, B:15:0x0039, B:19:0x0043), top: B:31:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    public final boolean c(Bundle bundle, Uri uri, String str) {
        String queryParameter;
        Object obj;
        Uri uri2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914700250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("914700250", new Object[]{this, uri, str, bundle})).booleanValue();
        }
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter("productId");
                if (queryParameter == null) {
                    uri2 = Uri.parse(str);
                    if (uri2 != null) {
                        queryParameter = uri2.getQueryParameter("productId");
                    } else {
                        queryParameter = null;
                    }
                    if (queryParameter == null) {
                        if (bundle != null) {
                            queryParameter = bundle.getString("productId");
                        } else {
                            queryParameter = null;
                        }
                        if (queryParameter == null) {
                            queryParameter = InitSecurityBridge.BLANK_STRING;
                        }
                    }
                }
                FeedbackRemoteServiceFinder.d.c(queryParameter, "qa");
                obj = Result.constructor-impl(Boolean.TRUE);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            uri2 = Uri.parse(str);
            if (uri2 != null) {
                queryParameter = uri2.getQueryParameter("productId");
            } else {
                queryParameter = null;
            }
            if (queryParameter == null) {
                if (bundle != null) {
                    queryParameter = bundle.getString("productId");
                } else {
                    queryParameter = null;
                }
                if (queryParameter == null) {
                    queryParameter = InitSecurityBridge.BLANK_STRING;
                }
            }
            FeedbackRemoteServiceFinder.d.c(queryParameter, "qa");
            obj = Result.constructor-impl(Boolean.TRUE);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean d(Context context, h hVar, String str, Uri uri, Nav.b bVar) {
        String strA;
        Intent intentA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053794560")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2053794560", new Object[]{this, context, hVar, str, uri, bVar})).booleanValue();
        }
        String str2 = "m.aliexpress.com/app/newqa/qalist.html";
        boolean zU = w.u(str, "m.aliexpress.com/app/newqa/qalist.html", false);
        boolean zU2 = w.u(str, "m.aliexpress.com/app/question/qaIndex.html", false);
        boolean zU3 = w.u(str, "m.aliexpress.com/app/question/questionDetail.html", false);
        boolean zU4 = w.u(str, "m.aliexpress.com/app/newqa/qaDetail.html", false);
        if (zU || zU2 || zU3 || zU4) {
            if (!(context instanceof Activity)) {
                try {
                    HashMap map = new HashMap();
                    map.put("context", context.toString());
                    ke.i.F("Page_RemoteAIQAProcessor", "context", map);
                } catch (Throwable unused) {
                }
            }
            AIQARemoteServiceFinder.InstallState installStateIsRemoteAIQaModuleInstalled = AIQARemoteServiceFinder.INSTANCE.isRemoteAIQaModuleInstalled();
            if (installStateIsRemoteAIQaModuleInstalled != AIQARemoteServiceFinder.InstallState.SWITCH_DOWNGRADE) {
                Bundle extras = null;
                if (installStateIsRemoteAIQaModuleInstalled == AIQARemoteServiceFinder.InstallState.INSTALLED) {
                    if (!zU && !zU2) {
                        str2 = zU3 ? "m.aliexpress.com/app/question/questionDetail.html" : "m.aliexpress.com/app/newqa/qaDetail.html";
                    } else if (!zU) {
                        str2 = "m.aliexpress.com/app/question/qaIndex.html";
                    }
                    strA = a.a(str, str2, (zU || zU2) ? "m.aliexpress.com/app/remote/aiqalist.html" : "m.aliexpress.com/app/remote/aiqaDetail.html");
                } else {
                    strA = null;
                }
                if (strA != null) {
                    Nav navD = Nav.d(context);
                    if (bVar != null) {
                        Intent intentA2 = bVar.a();
                        if (intentA2 != null) {
                            navD.C(intentA2.getExtras());
                        }
                        c cVarB = bVar.b();
                        if (cVarB != null) {
                            navD.A(cVarB);
                        }
                        navD.c(bVar.c());
                    }
                    navD.z(strA);
                } else {
                    if (bVar != null && (intentA = bVar.a()) != null) {
                        extras = intentA.getExtras();
                    }
                    c(extras, uri, str);
                }
                return true;
            }
        }
        return false;
    }
}
