package rv;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import ke.g;
import ke.i;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static JSONObject b;

    @NotNull
    public static final a a = new a();
    public static final boolean c = x40.c.a.i("enableFixTabHomeSpm", false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void f(f fVar, JSONObject jSONObject, String str, String str2, JSONObject jSONObject2) {
            g spmTracker;
            a aVar = c.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1919494010")) {
                iSurgeon.surgeon$dispatch("-1919494010", new Object[]{aVar, fVar, jSONObject, str, str2, jSONObject2, false});
                return;
            }
            String string = jSONObject.getString("spm");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = jSONObject.getString("spmC");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            String string3 = jSONObject.getString("spmD");
            if (string3 == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            if (t.t(string, "0.0", false)) {
                string = "a1z65.home." + string2 + '.' + string3;
                HashMap map = new HashMap();
                String jSONString = jSONObject.toJSONString();
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                map.put("args", jSONString);
                map.put("spmCnt", string);
                map.put("errMsg", "searchBarABSpmCntZero");
                i.u("snap_shot_click_track_handle", map);
            }
            if (kotlin.jvm.internal.i.a(string, "a1z65.home.0.searchBar")) {
                HashMap map2 = new HashMap();
                String jSONString2 = jSONObject.toJSONString();
                if (jSONString2 == null) {
                    jSONString2 = InitSecurityBridge.BLANK_STRING;
                }
                map2.put("args", jSONString2);
                map2.put("spmCnt", "a1z65.home.search.searchBar");
                map2.put("errMsg", "searchBarSpmCntZero");
                i.u("snap_shot_click_track_handle", map2);
                string = "a1z65.home.search.searchBar";
            }
            f fVarA = g.a(fVar);
            if (fVarA != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                spmTracker.g(string);
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("spm-cnt", string), new Pair("listno", "1"), new Pair("_lang", LanguageUtil.getAppLanguage()), new Pair("action", str2)});
            aVar.d(jSONObject2, linkedHashMapK);
            if (!TextUtils.isEmpty(str)) {
                linkedHashMapK.put(PhotoPickerActivity.BIZ_CODE, str);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(PhotoPickerActivity.BIZ_CODE, str);
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(jSONObject3.toString());
            }
            JSONObject jSONObject4 = new JSONObject();
            if (!TextUtils.isEmpty((CharSequence) linkedHashMapK.get("trace"))) {
                jSONObject4.put("trace", linkedHashMapK.get("trace"));
            }
            jSONObject4.put("trackBizType", "homepage");
            UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(jSONObject4.toString());
            linkedHashMapK.put("trackBizType", "homepage");
            linkedHashMapK.put("isFromSnapshot", "true");
            String page = fVar.getPage();
            if (!"Home".equals(page)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1207068979") ? ((Boolean) iSurgeon2.surgeon$dispatch("1207068979", new Object[]{aVar})).booleanValue() : c.c) {
                    page = "Home";
                }
                HashMap map3 = new HashMap();
                String jSONString3 = jSONObject.toJSONString();
                map3.put("args", jSONString3 == null ? InitSecurityBridge.BLANK_STRING : jSONString3);
                map3.put("spmCnt", string);
                map3.put("errMsg", "searchBarABSpmCntZero");
                i.u("snap_shot_click_track_handle", map3);
            }
            i.F(page, "Floor_Click", linkedHashMapK);
            if (!kotlin.jvm.internal.i.a(fVar.getPage(), "Home") || !w.u(string, "home", false)) {
                i.u("fix_home_htab_click", i0.k(new Pair[]{new Pair("page", fVar.getPage()), new Pair("spmA", fVar.getSPM_A()), new Pair("spmB", fVar.getSPM_B()), new Pair("spm", string)}));
            }
            qb0.a.a.b(linkedHashMapK, string);
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "627225125")) {
                return ((Long) iSurgeon.surgeon$dispatch("627225125", new Object[]{this})).longValue();
            }
            a aVar = c.a;
            return AHEHTapEventHandler.DX_EVENT_HTAP;
        }

        @Nullable
        public final JSONObject b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "876450991") ? (JSONObject) iSurgeon.surgeon$dispatch("876450991", new Object[]{this}) : c.b;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0071  */
        public final void c(@Nullable FragmentActivity fragmentActivity, @Nullable f fVar, @Nullable JSONObject jSONObject) {
            String string;
            JSONObject jSONObject2;
            IAppConfig iAppConfigA;
            boolean zBooleanValue;
            Object obj;
            String string2;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1865024471")) {
                iSurgeon.surgeon$dispatch("-1865024471", new Object[]{this, fragmentActivity, fVar, jSONObject});
                return;
            }
            String str = InitSecurityBridge.BLANK_STRING;
            if (fragmentActivity == null) {
                HashMap map = new HashMap();
                map.put("contextValid", String.valueOf(fragmentActivity != null));
                map.put("spmTrackValid", String.valueOf(true));
                map.put("argsValid", String.valueOf(true));
                String jSONString = jSONObject.toJSONString();
                if (jSONString != null) {
                    str = jSONString;
                }
                map.put("args", str);
                map.put("errMsg", "contextOrSpmTrackOrArgsNull");
                i.u("snap_shot_click_track_handle", map);
                return;
            }
            if (jSONObject.isEmpty()) {
                return;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("args");
            if (jSONArray == null || jSONArray.isEmpty()) {
                HashMap map2 = new HashMap();
                map2.put("errMsg", "argsArrEmpty");
                i.u("snap_shot_click_track_handle", map2);
                return;
            }
            Object obj2 = jSONArray.get(0);
            if (obj2 == null || (string = obj2.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (jSONArray.size() >= 2 && (obj = jSONArray.get(1)) != null && (string2 = obj.toString()) != null) {
                str = string2;
            }
            if (jSONArray.size() >= 3) {
                Object obj3 = jSONArray.get(2);
                if (obj3 instanceof JSONObject) {
                    jSONObject2 = (JSONObject) obj3;
                } else {
                    jSONObject2 = null;
                }
            } else {
                jSONObject2 = null;
            }
            String string3 = jSONObject.getString("spm");
            if (TextUtils.isEmpty(string)) {
                y51.c cVarB = y51.c.b();
                if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
                    z = true;
                }
                if (z) {
                    ToastUtil.b(com.aidc.immortal.a.a, 1, "跳转失败，请确认链接配置是否正确， url = ".concat(string));
                    return;
                }
                return;
            }
            if (string3 != null) {
                try {
                    if (string3.length() != 0) {
                        a aVar = c.a;
                        f(fVar, jSONObject, str, string, jSONObject2);
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            Result.constructor-impl(l.a);
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1690513394");
            qb0.b bVar = qb0.b.a;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1690513394", new Object[]{this, fragmentActivity, string})).booleanValue();
            } else {
                try {
                    if ("YES".equals(Uri.parse(string).getQueryParameter("_login"))) {
                        if (j61.a.b().k()) {
                            Nav.d(fragmentActivity).z(string);
                            bVar.a(string);
                        } else {
                            bg0.a.b(fragmentActivity, new b(fragmentActivity, string));
                        }
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Exception unused) {
                }
            }
            if (zBooleanValue) {
                return;
            }
            Bundle bundle = new Bundle();
            if (jSONArray.size() >= 4) {
                Object obj4 = jSONArray.get(3);
                JSONObject jSONObject3 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                if (jSONObject3 != null) {
                    bundle.putString("DXHTapExtraData", jSONObject3.toString());
                    Intent intent = fragmentActivity.getIntent();
                    if (intent != null) {
                        intent.putExtra("DXHTapExtraData", jSONObject3.toString());
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                a aVar2 = c.a;
                if (aVar2.b() == null) {
                    JSONObject jSONObjectE = aVar2.e(string3);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-88470603")) {
                        iSurgeon3.surgeon$dispatch("-88470603", new Object[]{aVar2, jSONObjectE});
                    } else {
                        c.b = jSONObjectE;
                    }
                    j jVar = j.a;
                    JSONObject jSONObjectB = aVar2.b();
                    kotlin.jvm.internal.i.c(jSONObjectB);
                    jVar.B1(jSONObjectB);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            Nav.d(fragmentActivity).C(bundle).z(string);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            JSONObject jSONObjectB2 = b();
            if (jSONObjectB2 != null) {
                jSONObjectB2.put("navCostTime", String.valueOf(jCurrentTimeMillis2));
            }
            bVar.a(string);
            h hVar = h.a;
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder("SnapShotTrack: ");
                sb.append("SnapShotTrack-Tab : " + string3);
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("SnapShotTrack-Tab : " + string3);
                }
            }
        }

        public final void d(JSONObject jSONObject, LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1313244255")) {
                iSurgeon.surgeon$dispatch("-1313244255", new Object[]{this, jSONObject, linkedHashMap});
                return;
            }
            if (jSONObject != null) {
                for (Map.Entry entry : jSONObject.entrySet()) {
                    if (entry.getValue() instanceof String) {
                        Object key = entry.getKey();
                        kotlin.jvm.internal.i.e(key, "it.key");
                        Object value = entry.getValue();
                        kotlin.jvm.internal.i.d(value, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap.put(key, (String) value);
                    } else if (entry.getValue() instanceof JSONObject) {
                        a aVar = c.a;
                        Object value2 = entry.getValue();
                        kotlin.jvm.internal.i.d(value2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        aVar.d((JSONObject) value2, linkedHashMap);
                    }
                }
            }
        }

        public final JSONObject e(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "712571660")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("712571660", new Object[]{this, str});
            }
            JSONObject jSONObject = new JSONObject();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("actionName", "snapShotFloorClick");
            jSONObject.put("timeStamp", Long.valueOf(jCurrentTimeMillis));
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            jSONObject.put("extraParam", str);
            return jSONObject;
        }
    }
}
