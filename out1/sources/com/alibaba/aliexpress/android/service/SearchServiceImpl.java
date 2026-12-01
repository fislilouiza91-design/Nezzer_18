package com.alibaba.aliexpress.android.service;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.p002lifecycle.x;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.CommonTraceInfo;
import com.alibaba.aliexpress.android.search.widget.CommonSearchBox;
import com.alibaba.aliexpress.android.search.widget.HomeSearchBar;
import com.alibaba.aliexpress.android.search.widget.HomeSearchShadding;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.ISearchService;
import com.aliexpress.module.search.service.callback.ISearchHintGetCallback;
import com.aliexpress.module.search.service.widget.ISearchBar;
import java.util.HashMap;
import java.util.Map;
import kv.f;
import oa.a;
import oa.d;
import qa.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SearchServiceImpl extends ISearchService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String NEW_HOME_TYPE = "isNewHome";
    private static final String TAG = "SearchServiceImpl";
    private static Intent intent;

    private void appendIntentUri(Map<String, String> map) {
        Intent intent2;
        String dataString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232586243")) {
            iSurgeon.surgeon$dispatch("-232586243", new Object[]{this, map});
            return;
        }
        f fVar = f.a;
        if (fVar.j() == null || (intent2 = fVar.j().intent) == null || (dataString = intent2.getDataString()) == null) {
            return;
        }
        map.put("linkUrl", Uri.encode(dataString));
    }

    private void doRequestNewShading(Map<String, String> map, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174013801")) {
            iSurgeon.surgeon$dispatch("174013801", new Object[]{this, map, aVar});
        } else {
            e.c(map, aVar);
        }
    }

    private Map<String, String> parseExtra(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685981749")) {
            return (Map) iSurgeon.surgeon$dispatch("-1685981749", new Object[]{this, map});
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    if (obj instanceof String) {
                        map2.put(str, (String) obj);
                    } else if (obj instanceof JSONObject) {
                        parseJSONObject(map2, (JSONObject) obj);
                    }
                }
            }
        }
        return map2;
    }

    private void parseJSONObject(Map<String, String> map, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543472113")) {
            iSurgeon.surgeon$dispatch("-543472113", new Object[]{this, map, jSONObject});
            return;
        }
        for (String str : jSONObject.keySet()) {
            try {
                if (jSONObject.get(str) != null) {
                    map.put(str, jSONObject.get(str).toString());
                }
            } catch (Exception unused) {
            }
        }
    }

    public void asycGetSearchBoxHintData(ISearchHintGetCallback iSearchHintGetCallback, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515063597")) {
            iSurgeon.surgeon$dispatch("-515063597", new Object[]{this, iSearchHintGetCallback, Boolean.valueOf(z10)});
        }
    }

    public ISearchBar createSearchBar(String str, Context context, ViewGroup viewGroup, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1241587487") ? (ISearchBar) iSurgeon.surgeon$dispatch("1241587487", new Object[]{this, str, context, viewGroup, Boolean.valueOf(z10)}) : new HomeSearchBar(str, context, viewGroup, z10);
    }

    public ISearchBar createSearchBarShadding(String str, Context context, ViewGroup viewGroup, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798481163")) {
            return (ISearchBar) iSurgeon.surgeon$dispatch("-798481163", new Object[]{this, str, context, viewGroup, Boolean.valueOf(z10)});
        }
        HomeSearchShadding homeSearchShadding = new HomeSearchShadding();
        if (context instanceof x) {
            ((x) context).getLifecycle().a(homeSearchShadding);
        }
        return homeSearchShadding;
    }

    public boolean enableSearchHttpsUseNav() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064171994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1064171994", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean enableShowTmallAutoSuggest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704791619")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1704791619", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean enableTmallHideSpuSuggest() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864718417")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1864718417", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void exposureShadding(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610158529")) {
            iSurgeon.surgeon$dispatch("610158529", new Object[]{this, jSONObject});
        } else if (jSONObject != null) {
            ((pa.a) JSON.toJavaObject(jSONObject, pa.a.class)).getClass();
        }
    }

    public void exposureShaddingWord(String str, JSONObject jSONObject) {
        AeSearchBarActionPointDTO aeSearchBarActionPointDTO;
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666517921")) {
            iSurgeon.surgeon$dispatch("666517921", new Object[]{this, str, jSONObject});
            return;
        }
        if (jSONObject == null || (aeSearchBarActionPointDTO = (AeSearchBarActionPointDTO) JSON.toJavaObject(jSONObject, AeSearchBarActionPointDTO.class)) == null) {
            return;
        }
        if (aeSearchBarActionPointDTO.placeholder == null && (str3 = aeSearchBarActionPointDTO.query) != null) {
            aeSearchBarActionPointDTO.placeholder = str3;
        }
        CommonTraceInfo commonTraceInfo = aeSearchBarActionPointDTO.traceInfo;
        if (commonTraceInfo == null || (str2 = aeSearchBarActionPointDTO.placeholder) == null) {
            return;
        }
        d.a(commonTraceInfo.utLogMap, str, str2, commonTraceInfo.exposure);
    }

    public CommonSearchBox.a getCommonSearchBoxBuilder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "388740519") ? (CommonSearchBox.a) iSurgeon.surgeon$dispatch("388740519", new Object[]{this}) : new CommonSearchBox.a();
    }

    public void getHistorySearchBoxHintData(ISearchHintGetCallback iSearchHintGetCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141531511")) {
            iSurgeon.surgeon$dispatch("141531511", new Object[]{this, iSearchHintGetCallback});
        }
    }

    public Intent getIntent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823571929")) {
            return (Intent) iSurgeon.surgeon$dispatch("-823571929", new Object[]{this});
        }
        Intent intent2 = intent;
        intent = null;
        return intent2;
    }

    public void getSearchShadding(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269085026")) {
            iSurgeon.surgeon$dispatch("-269085026", new Object[]{this, aVar});
            return;
        }
        HashMap map = new HashMap();
        map.put("osf", "index");
        getSearchShadding(map, aVar);
    }

    public void getSearchShaddingForExtra(Map<String, Object> map, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881520502")) {
            iSurgeon.surgeon$dispatch("1881520502", new Object[]{this, map, aVar});
        } else {
            getSearchShadding(parseExtra(map), aVar);
        }
    }

    public fg0.a getStoreSearchTabChildPlugin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187703616")) {
            return (fg0.a) iSurgeon.surgeon$dispatch("1187703616", new Object[]{this});
        }
        return null;
    }

    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822091677")) {
            iSurgeon.surgeon$dispatch("-822091677", new Object[]{this, application});
        } else {
            super.init(application);
            j8.a.f14219a.c();
        }
    }

    public boolean saveActionHistory(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668078795")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1668078795", new Object[]{this, str, str2})).booleanValue();
        }
        return true;
    }

    public void setIntent(Intent intent2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613282915")) {
            iSurgeon.surgeon$dispatch("-1613282915", new Object[]{this, intent2});
        } else {
            intent = intent2;
        }
    }

    public void getSearchShadding(Map<String, String> map, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513783695")) {
            iSurgeon.surgeon$dispatch("513783695", new Object[]{this, map, aVar});
            return;
        }
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.remove(NEW_HOME_TYPE);
        appendIntentUri(map2);
        doRequestNewShading(map2, aVar);
    }

    public void exposureShaddingWord(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208178453")) {
            iSurgeon.surgeon$dispatch("-208178453", new Object[]{this, jSONObject});
        } else {
            exposureShaddingWord(null, jSONObject);
        }
    }
}
