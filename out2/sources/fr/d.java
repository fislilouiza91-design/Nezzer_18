package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nForceToCSRProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForceToCSRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/ForceToCSRProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n766#2:67\n857#2,2:68\n1855#2,2:70\n*S KotlinDebug\n*F\n+ 1 ForceToCSRProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/ForceToCSRProcessor\n*L\n36#1:67\n36#1:68,2\n43#1:70,2\n*E\n"})
public final class d extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList b = r.i(new String[]{"www.aliexpress.com"});

    @Override // fr.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375408746") ? (String) iSurgeon.surgeon$dispatch("-1375408746", new Object[]{this}) : "forceToCSR";
    }

    @Override // fr.b
    public final boolean b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510367120")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1510367120", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (kq.a.a.c()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1028894043") ? ((Boolean) iSurgeon2.surgeon$dispatch("1028894043", new Object[]{this, uri})).booleanValue() : this.b.contains(uri.getHost())) {
                return true;
            }
        }
        return false;
    }

    @Override // fr.b
    @Nullable
    public final g d(@NotNull Uri uri) {
        Uri uriBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239481076")) {
            return (g) iSurgeon.surgeon$dispatch("239481076", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-685601310")) {
            uriBuild = (Uri) iSurgeon2.surgeon$dispatch("-685601310", new Object[]{this, uri});
        } else {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            i.e(queryParameterNames, "uri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str = (String) obj;
                if (!str.equals("pha_manifest") && !str.equals("wh_html") && !str.equals("wh_pid")) {
                    arrayList.add(obj);
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(uri.getScheme() + "://" + uri.getHost() + uri.getPath()).buildUpon();
            for (String str2 : arrayList) {
                builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
            if (i.a(uri.getQueryParameter("pha_manifest"), "ssr")) {
                builderBuildUpon.appendQueryParameter("pha_manifest", AdcConfigManager.a.h("adc_manifest_rax", "campaign-rax"));
            } else {
                String queryParameter = uri.getQueryParameter("pha_manifest");
                if (queryParameter != null) {
                    builderBuildUpon.appendQueryParameter("pha_manifest", queryParameter);
                }
            }
            builderBuildUpon.appendQueryParameter("wh_html", "csr");
            String strG = kq.a.a.g(uri);
            if (strG != null) {
                builderBuildUpon.appendQueryParameter("wh_pid", strG);
            }
            uriBuild = builderBuildUpon.build();
        }
        return new g(uriBuild, uriBuild != null);
    }
}
