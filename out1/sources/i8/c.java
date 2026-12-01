package i8;

import ag0.i;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateNativeCellBean;
import com.alibaba.aliexpress.android.search.activate.bean.HistoryBean;
import com.alibaba.aliexpress.android.search.activate.bean.LocalSearchHistoryItem;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f14000a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f14001b = {"osf", "domainParams", SearchPageParams.KEY_ST, "extraParams", "selectedSwitches", "prt", "hideSuggestView", "searchBizScene", "sellerId", "guide_trace"};

    public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        String str8;
        String str9;
        String str10;
        String str11;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097341329")) {
            iSurgeon.surgeon$dispatch("2097341329", new Object[]{this, str, str2, str3, CodeInputView.EMPTY_TEXT, str4, str5, str6, str7});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1481686322")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1481686322", new Object[]{this, str, str2, str3, CodeInputView.EMPTY_TEXT, str4, str5, "|-f-|"});
        } else {
            if (x.f(str)) {
                str8 = x.f(str2) ? str2 : CodeInputView.EMPTY_TEXT;
                str9 = x.f(str3) ? str3 : CodeInputView.EMPTY_TEXT;
                x.f(CodeInputView.EMPTY_TEXT);
                str10 = x.f(str4) ? str4 : CodeInputView.EMPTY_TEXT;
                if (!x.f(str5)) {
                    str11 = CodeInputView.EMPTY_TEXT;
                }
                StringBuilder sbC = i.c(str, "|-f-|", str8, "|-f-|", str9);
                com.lazada.msg.ui.component.translationpanel.i.b(sbC, "|-f-|", CodeInputView.EMPTY_TEXT, "|-f-|", str10);
                sbC.append("|-f-|");
                sbC.append(str11);
                string = sbC.toString();
                kotlin.jvm.internal.i.e(string, "builder.toString()");
            } else {
                str8 = str2;
                str9 = str3;
                str10 = str4;
            }
            str11 = str5;
            StringBuilder sbC2 = i.c(str, "|-f-|", str8, "|-f-|", str9);
            com.lazada.msg.ui.component.translationpanel.i.b(sbC2, "|-f-|", CodeInputView.EMPTY_TEXT, "|-f-|", str10);
            sbC2.append("|-f-|");
            sbC2.append(str11);
            string = sbC2.toString();
            kotlin.jvm.internal.i.e(string, "builder.toString()");
        }
        try {
            HashMap map = new HashMap(1);
            kotlin.jvm.internal.i.c(str);
            map.put(str, string);
            ib0.a.c().y(d.d(str6, str7), str, map);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @NotNull
    public final ActivateNativeCellBean b(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805342653")) {
            return (ActivateNativeCellBean) iSurgeon.surgeon$dispatch("-1805342653", new Object[]{this, str, str2});
        }
        ActivateNativeCellBean activateNativeCellBean = new ActivateNativeCellBean();
        try {
            List<LocalSearchHistoryItem> listG = d.g(50, str, str2);
            ArrayList arrayList = new ArrayList();
            for (LocalSearchHistoryItem localSearchHistoryItem : listG) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("query", (Object) localSearchHistoryItem.keyWord);
                jSONObject.put("type", (Object) HistoryBean.TYPE_KEY_WORD);
                jSONObject.put("catId", (Object) localSearchHistoryItem.catId);
                jSONObject.put("catName", (Object) localSearchHistoryItem.catName);
                jSONObject.put("action", (Object) localSearchHistoryItem.action);
                jSONObject.put("icon", (Object) localSearchHistoryItem.icon);
                jSONObject.put("imageUrl", (Object) localSearchHistoryItem.imageUrl);
                arrayList.add(jSONObject);
            }
            if (!arrayList.isEmpty()) {
                activateNativeCellBean.querys = arrayList;
                return activateNativeCellBean;
            }
        } catch (Exception e10) {
            ph.e.i("generalNativeHistory", a8.a.a(CodeInputView.EMPTY_TEXT, e10));
        }
        return activateNativeCellBean;
    }

    @NotNull
    public final String[] c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-870123739") ? (String[]) iSurgeon.surgeon$dispatch("-870123739", new Object[]{this}) : f14001b;
    }

    public final void d(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91739322")) {
            iSurgeon.surgeon$dispatch("91739322", new Object[]{this, context, str, str2, str3, str4, str5, "history", "Page_Search", str6});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map mapF = InstrumentAPI.support(iSurgeon2, "-977605583") ? (Map) iSurgeon2.surgeon$dispatch("-977605583", new Object[]{this, context}) : b.f13995a.f(context, null);
        String str7 = (String) mapF.get("sellerId");
        String str8 = (String) mapF.get("osf");
        if (e.f14003a.c(context, str8, str, str7, "history", str6)) {
            return;
        }
        if (str4 != null && (t.t(str4, "http", false) || t.t(str4, "aecmd", false))) {
            String strB = b.b(context, str4);
            if (strB == null) {
                strB = str4;
            }
            Nav.d(context).z(strB);
            a(str, str3, str2, str4, str5, str7, str8);
            return;
        }
        Bundle bundleA = androidx.credentials.e.a("keywords", str, "cateId", str3);
        bundleA.putString("cateName", str2);
        b.d(context, bundleA);
        if (x.f("history")) {
            bundleA.putString("guideModule", "history");
        }
        if (!TextUtils.isEmpty("Page_Search")) {
            bundleA.putString("guidePage", "Page_Search");
        }
        y9.d.a(bundleA);
        xa.f.d();
        Nav.d(context).F(true).C(bundleA).z("https://m.aliexpress.com/search.htm");
    }
}
