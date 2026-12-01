package eb;

import android.util.Log;
import com.alibaba.aliexpress.android.search.core.ahe.CommonAHEModsBean;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.header.ahe.AHEModsBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidFilterBean;
import com.alibaba.aliexpress.android.search.image.sortbar.ImageSortBarBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchParseConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchParseConvert.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchParseConvert\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,188:1\n23#2,5:189\n23#2,5:194\n24#2,4:199\n24#2,4:203\n24#2,4:207\n24#2,4:211\n24#2,4:215\n24#2,4:219\n24#2,4:223\n24#2,4:227\n24#2,4:231\n24#2,4:235\n*S KotlinDebug\n*F\n+ 1 ImageSearchParseConvert.kt\ncom/alibaba/aliexpress/android/search/image/parser/ImageSearchParseConvert\n*L\n53#1:189,5\n82#1:194,5\n91#1:199,4\n99#1:203,4\n111#1:207,4\n115#1:211,4\n140#1:215,4\n144#1:219,4\n155#1:223,4\n163#1:227,4\n174#1:231,4\n178#1:235,4\n*E\n"})
public final class c extends ga.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ga.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923843456")) {
            iSurgeon.surgeon$dispatch("923843456", new Object[]{this});
            return;
        }
        g(AHEListBean.class, AHEListBean.TYPE_NAME);
        g(AHEModsBean.class, AHEModsBean.TYPE_NAME);
        g(CommonAHEModsBean.class, CommonAHEModsBean.TYPE_NAME);
        g(ImageSearchRapidFilterBean.class, "nt_rapid_filters");
    }

    public final void h(@Nullable cb.a aVar, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928086370")) {
            iSurgeon.surgeon$dispatch("928086370", new Object[]{this, aVar, jSONObject, Boolean.valueOf(z10), jSONObject2});
            return;
        }
        if (aVar == null) {
            tb.a.f16105a.a();
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                BaseSearchBean baseSearchBeanA = a(string);
                w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, aVar) : null;
                if (aVarOnParse != null) {
                    d(aVarOnParse);
                }
                w8.b bVar = aVarOnParse instanceof w8.b ? (w8.b) aVarOnParse : null;
                if (bVar != null) {
                    bVar.P0(z10);
                }
                aVar.w(aVarOnParse);
                tb.a.f16105a.a();
                return;
            }
            tb.a.f16105a.a();
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void i(@Nullable cb.a aVar, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764861717")) {
            iSurgeon.surgeon$dispatch("-1764861717", new Object[]{this, aVar, jSONObject, jSONObject2});
            return;
        }
        if (aVar == null) {
            tb.a.f16105a.a();
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                BaseSearchBean baseSearchBeanA = a(string);
                w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, aVar) : null;
                if (aVarOnParse != null) {
                    d(aVarOnParse);
                    aVar.d().add(aVarOnParse);
                }
                tb.a.f16105a.a();
                return;
            }
            tb.a.f16105a.a();
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void j(@Nullable cb.a aVar, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676757451")) {
            iSurgeon.surgeon$dispatch("-1676757451", new Object[]{this, aVar, jSONObject, jSONObject2, Boolean.valueOf(z10)});
            return;
        }
        if (aVar == null) {
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                BaseSearchBean baseSearchBeanA = a(string);
                w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, aVar) : null;
                if (aVarOnParse != null) {
                    d(aVarOnParse);
                }
                com.alibaba.aliexpress.android.search.image.rapid.d dVar = aVarOnParse instanceof com.alibaba.aliexpress.android.search.image.rapid.d ? (com.alibaba.aliexpress.android.search.image.rapid.d) aVarOnParse : null;
                aVar.C(dVar);
                if (!z10 || dVar == null) {
                    return;
                }
                aVar.m().add(dVar);
            }
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void k(@Nullable cb.a aVar, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402282001")) {
            iSurgeon.surgeon$dispatch("402282001", new Object[]{this, aVar, jSONObject, jSONObject2, Boolean.valueOf(z10)});
            return;
        }
        if (aVar == null) {
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                w9.a aVarOnParse = new ImageSortBarBean().onParse(jSONObject2, jSONObject, aVar);
                fb.b bVar = aVarOnParse instanceof fb.b ? (fb.b) aVarOnParse : null;
                if (bVar != null) {
                    d(bVar);
                }
                aVar.H(bVar);
                if (!z10 || bVar == null) {
                    return;
                }
                aVar.m().add(bVar);
            }
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void l(@Nullable cb.a aVar, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758759616")) {
            iSurgeon.surgeon$dispatch("-758759616", new Object[]{this, aVar, jSONObject, jSONObject2});
            return;
        }
        if (aVar == null) {
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                BaseSearchBean baseSearchBeanA = a(string);
                w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, aVar) : null;
                if (aVarOnParse != null) {
                    d(aVarOnParse);
                    aVar.m().add(aVarOnParse);
                }
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    jSONObject.getString(AHEListBean.ORIGIN_ITEM_TYPE);
                }
            }
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }
}
