package com.aliexpress.app.init.nav;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.embed.a;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.navi.AdcNaviInterceptor;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.global.arch.navigation.service.NavExpandInterceptor;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ke.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import za0.g;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/app/init/nav/UgcAabNavProcessor;", "Lcom/aliexpress/global/arch/navigation/service/NavExpandInterceptor;", "<init>", "()V", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UgcAabNavProcessor extends NavExpandInterceptor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Pattern a = Pattern.compile("star.aliexpress.com/m/profile/backflow/([a-zA-Z0-9]+)(\\?|)");
    public static final Pattern b = Pattern.compile("aliexpress:/video/live/show\\?.*id=([0-9]+)");
    public static final Pattern c = Pattern.compile("live.aliexpress.com/live/([0-9]+)(\\?|)");
    public static final Pattern d = Pattern.compile("star.aliexpress.com/post/([0-9]+)(\\?|)");
    public static final Pattern e = Pattern.compile("star.aliexpress.com/recommendPostList\\?.*topPostIds=([0-9]+)");

    @NotNull
    public static final AdcNaviInterceptor f = new AdcNaviInterceptor();

    public final boolean b(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri, @Nullable Nav.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566104693")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("566104693", new Object[]{this, context, hVar, str, uri, bVar})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return f(context, hVar, str, true);
    }

    public final void c(String str, Context context, h hVar) {
        Uri uri;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76387742")) {
            iSurgeon.surgeon$dispatch("76387742", new Object[]{this, context, hVar, str});
            return;
        }
        try {
            uri = Uri.parse(str);
        } catch (Exception e2) {
            System.err.println("UgcAabNavProcessor, Uri.parse error: " + e2 + ", url: " + str);
            uri = null;
        }
        if (uri == null) {
            System.err.println("UgcAabNavProcessor, Uri.parse error, do nothing");
            return;
        }
        if (f.a(context, hVar, str, uri)) {
            System.out.println((Object) a.c("UgcAabNavProcessor, use AdcNaviInterceptor goto: ", str));
            return;
        }
        Intent intentA = dh.h.a(context, str);
        intentA.setData(uri);
        ke.i.r(intentA, (f) null);
        if (!(context instanceof Activity)) {
            intentA.addFlags(268435456);
        }
        context.startActivity(intentA);
        System.out.println((Object) ("UgcAabNavProcessor, goto SimpleWebViewActivity, url: " + str));
    }

    public final void d(String str, Context context, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861082154")) {
            iSurgeon.surgeon$dispatch("861082154", new Object[]{this, context, hVar, str});
            return;
        }
        String strConcat = "https://pre-wormhole.aliexpress.com/wow/gcp-plus/ae/tupr?_immersiveMode=true&pha_manifest=react&disableNav=YES&wh_pid=300001471/live&_prefix_=use-pre-acs&disableWebFetch=true&wh_ttid=adc&liveId=".concat(str);
        String strConcat2 = "https://www.aliexpress.com/ssr/300001471/live-online?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&wh_ttid=adc&wh_html=csr&liveId=".concat(str);
        if (!((g) k.d(g.class)).n()) {
            strConcat = strConcat2;
        }
        c(strConcat, context, hVar);
    }

    public final void e(Matcher matcher, Context context, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390887639")) {
            iSurgeon.surgeon$dispatch("-1390887639", new Object[]{this, matcher, context, hVar});
            return;
        }
        String strGroup = matcher.group(1);
        String strC = a.c("https://pre-wormhole.aliexpress.com/wow/gcp-plus/ae/tupr?_immersiveMode=true&pha_manifest=react&disableNav=YES&wh_pid=300001471/post&_prefix_=use-pre-acs&disableWebFetch=true&wh_ttid=adc&postId=", strGroup);
        String strC2 = a.c("https://www.aliexpress.com/ssr/300001471/post-online?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&wh_ttid=adc&wh_html=csr&postId=", strGroup);
        if (!((g) k.d(g.class)).n()) {
            strC = strC2;
        }
        c(strC, context, hVar);
    }

    public final boolean f(Context context, h hVar, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845905216")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("845905216", new Object[]{this, context, hVar, str, Boolean.valueOf(z)})).booleanValue();
        }
        if (!UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled() && !x.c(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1514401511")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("1514401511", new Object[]{this, context, hVar, str, Boolean.valueOf(z)})).booleanValue();
            }
            if (t.t(str, "https://star.aliexpress.com/feeds.htm", true) || t.t(str, "http://star.aliexpress.com/feeds.htm", true)) {
                g gVar = (g) k.d(g.class);
                if (z) {
                    c(gVar.n() ? "https://pre-wormhole.aliexpress.com/wow/gcp-plus/ae/tupr?_immersiveMode=true&pha_manifest=react&disableNav=YES&wh_pid=300001471/inspiration&_prefix_=use-pre-acs&disableWebFetch=true&wh_ttid=adc" : "https://www.aliexpress.com/ssr/300001471/inspiration-online?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&wh_ttid=adc&wh_html=csr", context, hVar);
                }
            } else {
                String strP = t.p(str, "//", "/");
                Matcher matcher = a.matcher(strP);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    String strC = a.c("https://pre-wormhole.aliexpress.com/wow/gcp-plus/ae/tupr?_immersiveMode=true&pha_manifest=react&disableNav=YES&wh_pid=300001471/profile&_prefix_=use-pre-acs&disableWebFetch=true&wh_ttid=adc&memberSeq=", strGroup);
                    String strC2 = a.c("https://www.aliexpress.com/ssr/300001471/profile-online?disableNav=YES&pha_manifest=ssr&_immersiveMode=true&wh_ttid=adc&wh_html=csr&memberSeq=", strGroup);
                    g gVar2 = (g) k.d(g.class);
                    if (z) {
                        if (!gVar2.n()) {
                            strC = strC2;
                        }
                        c(strC, context, hVar);
                        return true;
                    }
                } else {
                    Matcher matcher2 = b.matcher(strP);
                    if (matcher2.find()) {
                        String strGroup2 = matcher2.group(1);
                        if (strGroup2 != null && z) {
                            d(strGroup2, context, hVar);
                            return true;
                        }
                    } else {
                        Matcher matcher3 = c.matcher(strP);
                        if (matcher3.find()) {
                            String strGroup3 = matcher3.group(1);
                            if (strGroup3 != null && z) {
                                d(strGroup3, context, hVar);
                                return true;
                            }
                        } else {
                            Matcher matcher4 = d.matcher(strP);
                            if (!matcher4.find()) {
                                Matcher matcher5 = e.matcher(strP);
                                if (matcher5.find()) {
                                    if (z) {
                                        e(matcher5, context, hVar);
                                        return true;
                                    }
                                }
                            } else if (z) {
                                e(matcher4, context, hVar);
                                return true;
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean g(@NotNull AEApp aEApp, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036191964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1036191964", new Object[]{this, aEApp, null, str})).booleanValue();
        }
        i.f(aEApp, "context");
        return f(aEApp, null, str, false);
    }
}
