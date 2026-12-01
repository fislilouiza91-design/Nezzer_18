package fr;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nForceToSSRProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForceToSSRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/ForceToSSRProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n766#2:71\n857#2,2:72\n1855#2,2:74\n*S KotlinDebug\n*F\n+ 1 ForceToSSRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/ForceToSSRProcessor\n*L\n56#1:71\n56#1:72,2\n60#1:74,2\n*E\n"})
public final class e extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList b = r.i(new String[]{"campaign.aliexpress.com", "www.aliexpress.com"});

    @Override // fr.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "535034758") ? (String) iSurgeon.surgeon$dispatch("535034758", new Object[]{this}) : "forceToSSR";
    }

    @Override // fr.b
    public final boolean b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373811808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1373811808", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        return kq.a.a.b() && this.b.contains(uri.getHost());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a0  */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0078, please report this as an issue */
    @Override // fr.b
    @Nullable
    public final g d(@NotNull Uri uri) {
        Uri uriG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634027236")) {
            return (g) iSurgeon.surgeon$dispatch("1634027236", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2028115152")) {
            uriG = (Uri) iSurgeon2.surgeon$dispatch("2028115152", new Object[]{this, uri});
        } else {
            String host = uri.getHost();
            if ("campaign.aliexpress.com".equals(host)) {
                String queryParameter = uri.getQueryParameter("wh_pid");
                if (!TextUtils.isEmpty(queryParameter)) {
                    uriG = g(uri, uri.getScheme() + "://www.aliexpress.com/gcp/" + queryParameter);
                } else if ("www.aliexpress.com".equals(host)) {
                    uriG = g(uri, uri.getScheme() + "://" + uri.getHost() + uri.getPath());
                } else {
                    uriG = null;
                }
            } else if ("www.aliexpress.com".equals(host)) {
                uriG = g(uri, uri.getScheme() + "://" + uri.getHost() + uri.getPath());
            } else {
                uriG = null;
            }
        }
        if (uriG != null) {
            return new g(uriG, true);
        }
        return null;
    }

    public final Uri g(Uri uri, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785461514")) {
            return (Uri) iSurgeon.surgeon$dispatch("785461514", new Object[]{this, uri, str});
        }
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str2 = (String) obj;
                if (!str2.equals("pha_manifest") && !str2.equals("wh_html") && !str2.equals("wh_pid")) {
                    arrayList.add(obj);
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (String str3 : arrayList) {
                builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
            builderBuildUpon.appendQueryParameter("pha_manifest", "ssr");
            builderBuildUpon.appendQueryParameter("wh_html", "ssr");
            Uri uriBuild = builderBuildUpon.build();
            i.e(uriBuild, "ssrUriBuilder.build()");
            return uriBuild;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return uri;
        }
    }
}
