package com.alibaba.aliexpress.android.search.util.utils;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ib0.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import ub.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchDebugUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchDebugUtil.kt\ncom/alibaba/aliexpress/android/search/util/utils/SearchDebugUtil\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,140:1\n24#2,4:141\n24#2,4:145\n24#2,4:149\n24#2,4:153\n24#2,4:157\n*S KotlinDebug\n*F\n+ 1 SearchDebugUtil.kt\ncom/alibaba/aliexpress/android/search/util/utils/SearchDebugUtil\n*L\n47#1:141,4\n78#1:145,4\n89#1:149,4\n108#1:153,4\n135#1:157,4\n*E\n"})
public final class SearchDebugUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final SearchDebugUtil f7521a = new SearchDebugUtil();

    public final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722243310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1722243310", new Object[]{this, str})).booleanValue();
        }
        i.f(str, "appId");
        String strN = a.c().n("appId_list", CodeInputView.EMPTY_TEXT);
        i.e(strN, "appIdList");
        if (strN.length() != 0 && !w.u(strN, str, false)) {
            return false;
        }
        tb.a.f16105a.a();
        return true;
    }

    @NotNull
    public final List<b> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280170655")) {
            return (List) iSurgeon.surgeon$dispatch("-280170655", new Object[]{this});
        }
        a aVarC = a.c();
        String str = CodeInputView.EMPTY_TEXT;
        String strN = aVarC.n("test_params", CodeInputView.EMPTY_TEXT);
        if (strN != null) {
            str = strN;
        }
        if (str.length() <= 0) {
            return new ArrayList();
        }
        try {
            List<b> list = (List) JSON.parseObject(str, new TypeReference<List<b>>() { // from class: com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil$getTestParams$1
            }, new Feature[0]);
            return list == null ? new ArrayList() : list;
        } catch (Exception unused) {
            if (!tb.a.f16105a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            return new ArrayList();
        }
    }

    public final void c(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1998486817")) {
            iSurgeon.surgeon$dispatch("1998486817", new Object[]{this, uri});
            return;
        }
        if (i.a(uri.getQueryParameter("clear"), "true")) {
            h(new ArrayList(), true);
            return;
        }
        if (i.a(uri.getQueryParameter("KrTest"), "true")) {
            a.c().u("kr_test", true);
        }
        String queryParameter = uri.getQueryParameter("appId");
        if (queryParameter != null && queryParameter.length() != 0) {
            String strN = a.c().n("appId_list", CodeInputView.EMPTY_TEXT);
            i.e(strN, "existingAppIdList");
            if (strN.length() > 0) {
                a.c().A("appId_list", strN + queryParameter + ',');
            } else {
                a.c().A("appId_list", queryParameter.concat(","));
            }
        }
        String queryParameter2 = uri.getQueryParameter("srpStreamDisable");
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            return;
        }
        a.c().u("srp_stream_disable", queryParameter2.equals("true"));
        tb.a.f16105a.a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407993046")) {
            iSurgeon.surgeon$dispatch("-1407993046", new Object[]{this, str});
            return;
        }
        i.f(str, "url");
        try {
            Uri uri = Uri.parse(str);
            ArrayList arrayList = new ArrayList();
            SearchDebugUtil searchDebugUtil = f7521a;
            i.e(uri, "uri");
            searchDebugUtil.c(uri);
            for (String str2 : uri.getQueryParameterNames()) {
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case -2039896391:
                            if (str2.equals("KrTest")) {
                            }
                            break;
                        case 93028124:
                            if (str2.equals("appId")) {
                            }
                            break;
                        case 94746189:
                            if (str2.equals("clear")) {
                            }
                            break;
                        case 2130942557:
                            if (str2.equals("_launchTID")) {
                            }
                            break;
                        default:
                            break;
                    }
                }
                for (String str3 : uri.getQueryParameters(str2)) {
                    i.e(str2, "paramName");
                    i.e(str3, "value");
                    b bVar = new b();
                    bVar.f16475a = str2;
                    bVar.f16476b = str3;
                    arrayList.add(bVar);
                }
            }
            if (!arrayList.isEmpty()) {
                searchDebugUtil.h(arrayList, false);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            tb.a.f16105a.a();
        }
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393134353") ? ((Boolean) iSurgeon.surgeon$dispatch("-1393134353", new Object[]{this})).booleanValue() : av0.b.a();
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660782592") ? ((Boolean) iSurgeon.surgeon$dispatch("660782592", new Object[]{this})).booleanValue() : a.c().a("kr_test", false);
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487855851")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-487855851", new Object[]{this})).booleanValue();
        }
        if (e()) {
            return a.c().a("srp_stream_disable", false);
        }
        return false;
    }

    public final void h(ArrayList arrayList, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192247585")) {
            iSurgeon.surgeon$dispatch("-1192247585", new Object[]{this, Boolean.valueOf(z10), arrayList});
            return;
        }
        a aVarC = a.c();
        if (z10) {
            aVarC.A("test_params", CodeInputView.EMPTY_TEXT);
            aVarC.u("kr_test", false);
            aVarC.A("appId_list", CodeInputView.EMPTY_TEXT);
            aVarC.u("srp_stream_disable", false);
        } else {
            aVarC.A("test_params", JSON.toJSONString(arrayList));
        }
        Toast.makeText((Context) com.aidc.immortal.a.f6247a, (CharSequence) "参数更新成功", 0).show();
        if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
            Objects.toString(arrayList);
        }
    }
}
