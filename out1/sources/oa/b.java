package oa;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.CommonTraceInfo;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchBoxHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBoxHelper.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/SearchBoxHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,112:1\n1#2:113\n215#3,2:114\n*S KotlinDebug\n*F\n+ 1 SearchBoxHelper.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/SearchBoxHelper\n*L\n70#1:114,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f15047a = new b();

    public final void a(@Nullable Context context, @Nullable String str, @NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1986849264")) {
            iSurgeon.surgeon$dispatch("1986849264", new Object[]{this, context, str, map});
            return;
        }
        i.f(map, "extraParams");
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("KEYWORD_SHADING", str);
                bundle.putString("query", str);
                for (Map.Entry entry : map.entrySet()) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
                Nav.d(context).C(bundle).z("https://m.aliexpress.com/search.htm");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void b(@Nullable Context context, @Nullable String str, @NotNull HashMap map, @Nullable AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        CommonTraceInfo commonTraceInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "637074384")) {
            iSurgeon.surgeon$dispatch("637074384", new Object[]{this, context, str, null, map, aeSearchBarActionPointDTO});
            return;
        }
        i.f(map, "extraParams");
        if (context != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(SearchActivity.KEY_BACK_RELOAD_HINT, false);
                if (map.get("osf") != null) {
                    bundle.putString("osf", (String) map.get("osf"));
                }
                if (map.get("selectedSwitches") != null) {
                    bundle.putString("selectedSwitches", (String) map.get("selectedSwitches"));
                }
                bundle.putString("index", SplashScreen.track.spmD);
                bundle.putString("commonTransferData", JSON.toJSONString(map));
                Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/search.htm");
            } catch (Exception unused) {
                return;
            }
        }
        HashMap map2 = new HashMap();
        if (aeSearchBarActionPointDTO != null && (commonTraceInfo = aeSearchBarActionPointDTO.traceInfo) != null) {
            Map<String, String> map3 = commonTraceInfo.click;
            if (map3 != null) {
                map2.putAll(map3);
            }
            JSONObject jSONObject = commonTraceInfo.utLogMap;
            if (jSONObject != null) {
                map2.put("utLogMap", CodeInputView.EMPTY_TEXT + jSONObject);
            }
        }
        ke.i.F(str, "ClickSeachBox", map2);
    }
}
