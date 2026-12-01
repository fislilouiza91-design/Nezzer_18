package j8;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.p002lifecycle.v0;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lj8/b;", "Landroidx/lifecycle/v0;", "<init>", "()V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchActivateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchActivateViewModel.kt\ncom/alibaba/aliexpress/android/search/activate/viewmodel/SearchActivateViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1855#2,2:143\n1855#2,2:145\n1855#2,2:147\n1855#2,2:149\n1855#2,2:151\n*S KotlinDebug\n*F\n+ 1 SearchActivateViewModel.kt\ncom/alibaba/aliexpress/android/search/activate/viewmodel/SearchActivateViewModel\n*L\n49#1:143,2\n68#1:145,2\n87#1:147,2\n96#1:149,2\n122#1:151,2\n*E\n"})
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f14221a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSONObject f14222b = new JSONObject();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void N0(Intent intent) {
        Bundle extras;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939848373")) {
            iSurgeon.surgeon$dispatch("939848373", new Object[]{this, intent});
            return;
        }
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2103639297")) {
            iSurgeon2.surgeon$dispatch("2103639297", new Object[]{this, extras});
            return;
        }
        Set<String> setKeySet = extras.keySet();
        i.e(setKeySet, "kvMap.keySet()");
        for (String str : setKeySet) {
            Object obj = extras.get(str);
            if (obj instanceof String) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case 110338:
                            if (str.equals("osf")) {
                                this.f14222b.put(str, obj);
                            }
                            break;
                        case 111282:
                            if (str.equals("prt")) {
                                this.f14222b.put(str, obj);
                            }
                            break;
                        case 1091642304:
                            if (str.equals("commonTransferData")) {
                                W0((String) obj);
                            }
                            break;
                        case 1262235062:
                            if (str.equals("extraParams")) {
                                W0((String) obj);
                            }
                            break;
                        case 1641417127:
                            if (str.equals("hideSuggestView")) {
                                this.f14222b.put(str, obj);
                            }
                            break;
                        default:
                            break;
                    }
                }
                this.f14221a.put(str, obj);
            }
        }
    }

    public final void O0(Intent intent) {
        Uri data;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466538518")) {
            iSurgeon.surgeon$dispatch("466538518", new Object[]{this, intent});
            return;
        }
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        try {
            Set<String> queryParameterNames = data.getQueryParameterNames();
            i.e(queryParameterNames, "queryParameterNames");
            for (String str : queryParameterNames) {
                String queryParameter = data.getQueryParameter(str);
                if (i.a(str, "extraParams")) {
                    W0(queryParameter);
                } else {
                    this.f14221a.put(str, queryParameter);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Result.box-impl(obj);
    }

    @NotNull
    public final Map<String, String> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518436885")) {
            return (Map) iSurgeon.surgeon$dispatch("-518436885", new Object[]{this});
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = this.f14221a;
        Set<String> setKeySet = jSONObject.keySet();
        i.e(setKeySet, "activateModel.keys");
        for (String str : setKeySet) {
            i.e(str, "key");
            ISurgeon iSurgeon2 = $surgeonFlag;
            map.put(str, InstrumentAPI.support(iSurgeon2, "1299690441") ? (String) iSurgeon2.surgeon$dispatch("1299690441", new Object[]{this, str}) : jSONObject.getString(str));
        }
        return map;
    }

    @NotNull
    public final Map<String, String> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822203374")) {
            return (Map) iSurgeon.surgeon$dispatch("822203374", new Object[]{this});
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = this.f14222b;
        Set<String> setKeySet = jSONObject.keySet();
        i.e(setKeySet, "productListModel.keys");
        for (String str : setKeySet) {
            String string = jSONObject.getString(str);
            i.e(str, "key");
            map.put(str, string);
        }
        return map;
    }

    public final void T0(@Nullable SearchActivity searchActivity) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153249208")) {
            iSurgeon.surgeon$dispatch("153249208", new Object[]{this, searchActivity});
            return;
        }
        try {
            N0(searchActivity.getIntent());
            O0(searchActivity.getIntent());
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            com.aliexpress.service.utils.l.d("SearchActivateViewModel", th3, new Object[0]);
        }
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-146874771") ? ((Boolean) iSurgeon.surgeon$dispatch("-146874771", new Object[]{this})).booleanValue() : TextUtils.equals(this.f14221a.getString("osf"), "campaign_venue");
    }

    public final boolean V0(@NotNull SearchActivity searchActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782818126")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("782818126", new Object[]{this, searchActivity})).booleanValue();
        }
        if (!TextUtils.equals(this.f14222b.getString("osf"), "choiceTab")) {
            Intent intent = searchActivity.getIntent();
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (extras == null || (!extras.containsKey("extraParams") && !extras.containsKey("commonTransferData"))) {
                return false;
            }
        }
        return true;
    }

    public final void W0(String str) {
        Object obj;
        boolean z10;
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5577817")) {
            iSurgeon.surgeon$dispatch("-5577817", new Object[]{this, str});
            return;
        }
        try {
            Object obj2 = JSON.parse(str);
            JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
            JSONObject jSONObject2 = this.f14222b;
            JSONObject jSONObject3 = this.f14221a;
            if (jSONObject == null || (setKeySet = jSONObject.keySet()) == null) {
                z10 = false;
            } else {
                z10 = false;
                for (String str2 : setKeySet) {
                    if (i.a(str2, "extraParams")) {
                        z10 = true;
                    }
                    Object obj3 = ((JSONObject) obj2).get(str2);
                    if (obj3 != null && (obj3 instanceof String)) {
                        jSONObject3.put(str2, obj3);
                        jSONObject2.put(str2, obj3);
                    }
                }
            }
            if (!z10) {
                jSONObject3.put("extraParams", str);
                jSONObject2.put("extraParams", str);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            com.aliexpress.service.utils.l.d("SearchActivateViewModel", th3, new Object[0]);
        }
    }
}
