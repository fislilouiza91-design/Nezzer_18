package com.aliexpress.aer.appsflyer;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.aliexpress.common.util.s;
import com.aliexpress.module.navigation.a;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/aer/appsflyer/AppsFlyerOneLinkCommand;", "Lcom/aliexpress/module/navigation/a;", "<init>", "()V", "appsflyer_release"}, k = 1, mv = {1, 4, 0})
public final class AppsFlyerOneLinkCommand extends a {
    public final void run(@Nullable h hVar, @Nullable Activity activity, @Nullable String str) {
        String strP;
        j61.a aVarB = j61.a.b();
        i.b(aVarB, "Sky.getInstance()");
        if (aVarB.k()) {
            if (str != null) {
                try {
                    strP = t.p(str, "aecmd://appsflyer/onelink", "https://aerlogin.onelink.me/ZpE6");
                } catch (IllegalStateException e) {
                    e.getMessage();
                    return;
                } catch (NullPointerException e2) {
                    e2.getMessage();
                    return;
                }
            } else {
                strP = null;
            }
            Uri uri = Uri.parse(strP);
            String queryParameter = uri.getQueryParameter("deep_link_value");
            if (queryParameter == null) {
                i.m();
                throw null;
            }
            String strD = s.d(queryParameter);
            String queryParameter2 = Uri.parse(queryParameter).getQueryParameter("callback_url");
            ql.a aVarE = ql.a.e();
            i.b(aVarE, "SkyAuthCenter.getInstance()");
            ReloginConfig reloginConfigI = aVarE.i();
            i.b(reloginConfigI, "SkyAuthCenter.getInstance().reloginConfig");
            JSONObject jSONObjectA = ns.a.a(reloginConfigI);
            String string = uri.toString();
            i.b(string, "uri.toString()");
            i.b(strD, "deepLinkBaseUrl");
            String strB = s.b(strD, "relogin_config", jSONObjectA.toJSONString());
            i.b(strB, "UrlUtil.addParamToUrl(\n …SONString()\n            )");
            Charset charset = StandardCharsets.UTF_8;
            String strB2 = s.b(strB, "callback_url", URLEncoder.encode(queryParameter2, charset.toString()));
            i.b(strB2, "UrlUtil.addParamToUrl(\n …toString())\n            )");
            String strC = s.c(string, "deep_link_value", URLEncoder.encode(strB2, charset.toString()), true);
            i.b(strC, "UrlUtil.addParamToUrl(\n …       true\n            )");
            if (activity != null) {
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strC)));
            }
        }
    }
}
