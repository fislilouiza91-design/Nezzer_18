package i8;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.collections.o0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nExternalParamsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExternalParamsUtils.kt\ncom/alibaba/aliexpress/android/search/activate/utils/ExternalParamsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n298#1:309\n299#1,5:311\n304#1:317\n298#1:318\n299#1,5:320\n304#1:326\n298#1:327\n299#1,5:329\n304#1:335\n1#2:308\n13579#3:310\n13580#3:316\n13579#3:319\n13580#3:325\n13579#3:328\n13580#3:334\n18987#3,2:338\n13579#3,2:340\n1855#4,2:336\n*S KotlinDebug\n*F\n+ 1 ExternalParamsUtils.kt\ncom/alibaba/aliexpress/android/search/activate/utils/ExternalParamsUtils\n*L\n201#1:309\n201#1:311,5\n201#1:317\n206#1:318\n206#1:320,5\n206#1:326\n212#1:327\n212#1:329,5\n212#1:335\n201#1:310\n201#1:316\n206#1:319\n206#1:325\n212#1:328\n212#1:334\n269#1:338,2\n298#1:340,2\n230#1:336,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f13995a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashSet f13996b = o0.a(new String[]{"query", "user_query", SearchPageParams.KEY_QUERY, "keywords", "cateId", "cateName", "searchKeywords", "searchNewQuery", "scm", "KEYWORD_SHADING", "guideModule", "guidePage", "is_AutoSuggest_Word", "index", "app_data", "action_key", "action_msg", "intent_extra_data_key", "unify_override_pending_transition", SearchActivity.KEY_BACK_RELOAD_HINT});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String[] f13997c = {"spm", "android."};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String[] f13998d = {"guideModule", "guide_trace", SearchPageParams.KEY_QUERY, "keywords"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final HashSet f13999e = o0.a(new String[]{"appId", "params", "locale", "language", "shipToCountry", "shipToCity", "clientType", "aggrement_version", "utdid", "deviceId", "appVersion", "sversion", "before_page", "querypage", "isAENSearch", "userId", "userMemberSeq", "currency", "availableNativeMap"});

    public static String b(Context context, String str) {
        b bVar = f13995a;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642844588") ? (String) iSurgeon.surgeon$dispatch("1642844588", new Object[]{bVar, str, context, null}) : bVar.a(str, bVar.f(context, null));
    }

    public static void d(Context context, Bundle bundle) {
        b bVar = f13995a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115747059")) {
            iSurgeon.surgeon$dispatch("1115747059", new Object[]{bVar, bundle, context, null});
        } else {
            bVar.c(bVar.f(context, null), bundle);
        }
    }

    public static void e(Context context, Intent intent) {
        Object obj;
        b bVar = f13995a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960382788")) {
            iSurgeon.surgeon$dispatch("-960382788", new Object[]{bVar, intent, context, null});
            return;
        }
        if (intent == null) {
            return;
        }
        Map<String, String> mapF = bVar.f(context, null);
        if (mapF.isEmpty()) {
            return;
        }
        try {
            obj = Result.constructor-impl(intent.getExtras());
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Bundle bundle = (Bundle) (Result.isFailure-impl(obj) ? null : obj);
        for (Map.Entry<String, String> entry : mapF.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (bundle == null || !bundle.containsKey(key)) {
                intent.putExtra(key, value);
            }
        }
    }

    public static Map j(Context context) {
        b bVar = f13995a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469415434")) {
            return (Map) iSurgeon.surgeon$dispatch("-469415434", new Object[]{bVar, context, null});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : f13998d) {
            String strL = bVar.l(context, null, new String[]{str});
            if (strL != null) {
                linkedHashMap.put(str, strL);
            }
        }
        return linkedHashMap;
    }

    public static Map p(Context context) {
        b bVar = f13995a;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758226145") ? (Map) iSurgeon.surgeon$dispatch("-1758226145", new Object[]{bVar, context, null}) : bVar.k(bVar.f(context, null));
    }

    @Nullable
    public final String a(@Nullable String str, @NotNull Map<String, String> map) {
        Object obj;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902504669")) {
            return (String) iSurgeon.surgeon$dispatch("-1902504669", new Object[]{this, str, map});
        }
        i.f(map, "params");
        if (str == null || str.length() == 0 || map.isEmpty()) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (uri.getQueryParameter(key) == null) {
                    builderBuildUpon.appendQueryParameter(key, value);
                    z10 = true;
                }
            }
            obj = Result.constructor-impl(z10 ? builderBuildUpon.build().toString() : str);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Object obj2 = str;
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    public final void c(@NotNull Map map, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757463358")) {
            iSurgeon.surgeon$dispatch("1757463358", new Object[]{this, bundle, map});
            return;
        }
        i.f(map, "params");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!bundle.containsKey(str)) {
                bundle.putString(str, str2);
            }
        }
    }

    @NotNull
    public final Map<String, String> f(@Nullable Context context, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573266223")) {
            return (Map) iSurgeon.surgeon$dispatch("1573266223", new Object[]{this, context, bundle});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        i(activity != null ? activity.getIntent() : null, linkedHashMap);
        h(bundle, linkedHashMap);
        return linkedHashMap;
    }

    public final void h(Bundle bundle, LinkedHashMap linkedHashMap) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740052621")) {
            iSurgeon.surgeon$dispatch("-1740052621", new Object[]{this, bundle, linkedHashMap});
            return;
        }
        if (bundle == null) {
            return;
        }
        try {
            for (String str : bundle.keySet()) {
                b bVar = f13995a;
                if (bVar.m(str)) {
                    try {
                        obj = Result.constructor-impl(bundle.get(str));
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    bVar.n(str, bVar.o(obj), linkedHashMap);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
    }

    public final void i(Intent intent, LinkedHashMap linkedHashMap) {
        l lVar;
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142920508")) {
            iSurgeon.surgeon$dispatch("142920508", new Object[]{this, intent, linkedHashMap});
            return;
        }
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1106479160")) {
            iSurgeon2.surgeon$dispatch("1106479160", new Object[]{this, data, linkedHashMap});
        } else if (data != null) {
            try {
                Set<String> queryParameterNames = data.getQueryParameterNames();
                if (queryParameterNames != null) {
                    for (String str : queryParameterNames) {
                        b bVar = f13995a;
                        try {
                            obj = Result.constructor-impl(data.getQueryParameter(str));
                        } catch (Throwable th2) {
                            obj = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        bVar.n(str, (String) obj, linkedHashMap);
                    }
                    lVar = l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
        try {
            obj2 = Result.constructor-impl(intent.getExtras());
        } catch (Throwable th4) {
            obj2 = Result.constructor-impl(kotlin.g.a(th4));
        }
        h((Bundle) (Result.isFailure-impl(obj2) ? null : obj2), linkedHashMap);
    }

    public final Map<String, String> k(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877962753")) {
            return (Map) iSurgeon.surgeon$dispatch("-1877962753", new Object[]{this, map});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!f13999e.contains(key)) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public final String l(@Nullable Context context, @Nullable Bundle bundle, @NotNull String[] strArr) {
        String str;
        Object obj;
        String queryParameter;
        Object obj2;
        String str2;
        Object obj3;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102216104")) {
            return (String) iSurgeon.surgeon$dispatch("102216104", new Object[]{this, context, bundle, strArr});
        }
        b bVar = f13995a;
        if (bundle != null) {
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    str2 = null;
                    break;
                }
                try {
                    obj3 = Result.constructor-impl(bVar.o(bundle.get(strArr[i11])));
                } catch (Throwable th2) {
                    obj3 = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                str2 = (String) obj3;
                if (x.f(str2)) {
                    break;
                }
                i11++;
            }
            if (str2 != null) {
                return str2;
            }
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent != null) {
            int length2 = strArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    str = null;
                    break;
                }
                String str3 = strArr[i12];
                try {
                    Bundle extras = intent.getExtras();
                    obj2 = Result.constructor-impl(bVar.o(extras != null ? extras.get(str3) : null));
                } catch (Throwable th3) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th3));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                str = (String) obj2;
                if (x.f(str)) {
                    break;
                }
                i12++;
            }
            if (str != null) {
                return str;
            }
            Uri data = intent.getData();
            if (data != null) {
                try {
                    int length3 = strArr.length;
                    while (true) {
                        if (i10 >= length3) {
                            queryParameter = null;
                            break;
                        }
                        queryParameter = data.getQueryParameter(strArr[i10]);
                        if (x.f(queryParameter)) {
                            break;
                        }
                        i10++;
                    }
                    obj = Result.constructor-impl(queryParameter);
                } catch (Throwable th4) {
                    obj = Result.constructor-impl(kotlin.g.a(th4));
                }
                return (String) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        return null;
    }

    public final boolean m(String str) {
        Object obj;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398101045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-398101045", new Object[]{this, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1234489136")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1234489136", new Object[]{this})).booleanValue();
        } else {
            try {
                obj = Result.constructor-impl(Boolean.valueOf(za.a.f17434a.d("enable_search_activate_full_params", true)));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.isFailure-impl(obj)) {
                obj = bool;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        if (!zBooleanValue) {
            return o.k(str, c.f14000a.c());
        }
        if (f13996b.contains(str)) {
            return false;
        }
        for (String str2 : f13997c) {
            if (t.t(str, str2, false)) {
                return false;
            }
        }
        return true;
    }

    public final void n(String str, String str2, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470184080")) {
            iSurgeon.surgeon$dispatch("1470184080", new Object[]{this, linkedHashMap, str, str2});
        } else if (m(str) && x.f(str2)) {
            i.c(str);
            i.c(str2);
            linkedHashMap.put(str, str2);
        }
    }

    public final String o(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551753673")) {
            return (String) iSurgeon.surgeon$dispatch("-1551753673", new Object[]{this, obj});
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof CharSequence) {
            return obj.toString();
        }
        if (obj instanceof Number ? true : obj instanceof Boolean ? true : obj instanceof Character) {
            return obj.toString();
        }
        return null;
    }

    @NotNull
    public final Map<String, String> q(@Nullable Intent intent) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656082058")) {
            return (Map) iSurgeon.surgeon$dispatch("1656082058", new Object[]{this, intent});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1929728870")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-1929728870", new Object[]{this, intent});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            i(intent, linkedHashMap);
            map = linkedHashMap;
        }
        return k(map);
    }
}
