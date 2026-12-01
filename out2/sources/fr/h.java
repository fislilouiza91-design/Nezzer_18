package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import com.aliexpress.adc.utils.w;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nRewriteUPRProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewriteUPRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/RewriteUPRProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n766#2:116\n857#2,2:117\n1855#2,2:119\n*S KotlinDebug\n*F\n+ 1 RewriteUPRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/RewriteUPRProcessor\n*L\n78#1:116\n78#1:117,2\n83#1:119,2\n*E\n"})
public final class h extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fr.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "714335303") ? (String) iSurgeon.surgeon$dispatch("714335303", new Object[]{this}) : "toUPR(rewrite)";
    }

    @Override // fr.b
    public final boolean b(@NotNull Uri uri) {
        String strG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524375359")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1524375359", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        AdcConfigManager adcConfigManager = AdcConfigManager.a;
        if (adcConfigManager.e("enable_rewrite_ssr_to_react", true)) {
            boolean zE = adcConfigManager.e("enable_auto_rewrite_ssr_to_upr", false);
            boolean zE2 = adcConfigManager.e("streamssr_to_upr_switch", false);
            if (!i.a(uri.getQueryParameter("wh_html"), "csr") || !h(uri) || !adcConfigManager.e("enable_rewrite_ssr_to_csr_with_force_csr", true)) {
                if ((zE && c()) || zE2) {
                    List<String> listI = adcConfigManager.i("streamssr_to_upr_white_list");
                    if (listI.isEmpty() || (strG = g(uri)) == null || strG.length() == 0 || !listI.contains(strG)) {
                        return h(uri);
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // fr.b
    @Nullable
    public final g d(@NotNull Uri uri) {
        Uri uriBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562271525")) {
            return (g) iSurgeon.surgeon$dispatch("1562271525", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-698629615")) {
            uriBuild = (Uri) iSurgeon2.surgeon$dispatch("-698629615", new Object[]{this, uri});
        } else {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str = (String) obj;
                if (!str.equals("pha_manifest") && !str.equals("wh_pid") && !str.equals("wh_html")) {
                    arrayList.add(obj);
                }
            }
            try {
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str2 : arrayList) {
                    builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
                builderClearQuery.appendQueryParameter("pha_manifest", AdcConfigManager.a.h("adc_manifest_react", "campaign-react"));
                String strG = g(uri);
                if (strG != null) {
                    builderClearQuery.appendQueryParameter("wh_pid", strG);
                }
                builderClearQuery.appendQueryParameter("wh_html", "csr");
                uriBuild = builderClearQuery.build();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                uriBuild = null;
            }
        }
        if (uriBuild == null) {
            return null;
        }
        g gVar = new g(uriBuild, true);
        gVar.f(RenderType.CSR);
        return gVar;
    }

    public final String g(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320890929")) {
            return (String) iSurgeon.surgeon$dispatch("1320890929", new Object[]{this, uri});
        }
        String strGroup = null;
        try {
            Matcher matcher = Pattern.compile("/ssr/(.+?)[?]").matcher(uri.getPath() + '?');
            strGroup = matcher.find() ? matcher.group(1) : null;
            Result.constructor-impl(l.a);
            return strGroup;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return strGroup;
        }
    }

    public final boolean h(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807121458") ? ((Boolean) iSurgeon.surgeon$dispatch("-1807121458", new Object[]{this, uri})).booleanValue() : w.a.e(uri, AdcConfigManager.a.i("streamssr_to_upr_regex"));
    }
}
