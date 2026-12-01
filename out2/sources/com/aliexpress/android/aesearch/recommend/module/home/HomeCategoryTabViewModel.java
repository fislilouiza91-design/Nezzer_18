package com.aliexpress.android.aesearch.recommend.module.home;

import android.content.Context;
import androidx.lifecycle.v0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.NavigatorApi;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.h;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeCategoryTabViewModel extends v0 implements wx.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1 g = HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1.INSTANCE;

    @NotNull
    public final p<Context, String, l> a;

    @Nullable
    public JSONObject b;

    @NotNull
    public List<kz.b> c;

    @NotNull
    public final StateFlowImpl d;

    @NotNull
    public final n1 e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final kz.b a(int i, JSONObject jSONObject) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "483805307")) {
                return (kz.b) iSurgeon.surgeon$dispatch("483805307", new Object[]{this, jSONObject, Integer.valueOf(i)});
            }
            boolean booleanValue = jSONObject.getBooleanValue("complianceFlag");
            try {
                obj = Result.constructor-impl(jSONObject.getJSONObject("appUrlParams"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            String string = jSONObject.getString("id");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = jSONObject.getString("title");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            String string3 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
            String str = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
            String string4 = jSONObject.getString("selectedIcon");
            String str2 = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
            String string5 = jSONObject.getString("titleType");
            return new kz.b(string, string2, i, str, str2, string5 == null ? InitSecurityBridge.BLANK_STRING : string5, jSONObject2, booleanValue, InitSecurityBridge.BLANK_STRING);
        }

        /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
        public final c b(RecommendCoordinator recommendCoordinator) {
            JSONArray jSONArray;
            ?? arrayList;
            JSONObject jSONObject;
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1066092629")) {
                return (c) iSurgeon.surgeon$dispatch("1066092629", new Object[]{this, recommendCoordinator});
            }
            JSONObject jSONObjectK = recommendCoordinator.k();
            if (jSONObjectK != null) {
                JSONObject jSONObject2 = jSONObjectK.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                JSONObject jSONObject3 = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject(AHEWrapperView.DATA)) == null) ? null : jSONObject.getJSONObject("firstCategoryThemeTabs");
                if (jSONObject3 != null && (jSONArray = jSONObject3.getJSONArray("items")) != null && !jSONArray.isEmpty()) {
                    String string = jSONObject3.getString("selectedTab");
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-321079057")) {
                        arrayList = (List) iSurgeon2.surgeon$dispatch("-321079057", new Object[]{this, jSONArray});
                    } else {
                        arrayList = new ArrayList(jSONArray.size());
                        int size = jSONArray.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            try {
                                JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                                if (jSONObject4 != null) {
                                    arrayList.add(a(i2, jSONObject4));
                                }
                            } catch (Exception e) {
                                e.getMessage();
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (!i.a(((kz.b) it.next()).d(), string)) {
                                i++;
                            } else if (i >= 0) {
                                return new c(i, arrayList);
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                            return new c(i, arrayList);
                        }
                    }
                }
            }
            return null;
        }

        @Nullable
        public final c c(@Nullable RecommendCoordinator recommendCoordinator) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1845781917")) {
                return (c) iSurgeon.surgeon$dispatch("-1845781917", new Object[]{this, recommendCoordinator});
            }
            try {
                obj = Result.constructor-impl(b(recommendCoordinator));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.exceptionOrNull-impl(obj);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            return (c) obj;
        }
    }

    public HomeCategoryTabViewModel() {
        throw null;
    }

    public HomeCategoryTabViewModel(int i, List list) {
        i.f(list, "initialTabs");
        HomeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1 homeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1 = g;
        i.f(homeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1, NavigatorApi.NAME);
        this.a = homeCategoryTabViewModel$Companion$DEFAULT_NAVIGATOR$1;
        this.c = list;
        StateFlowImpl stateFlowImplA = x1.a(Integer.valueOf(i));
        this.d = stateFlowImplA;
        this.e = new n1(stateFlowImplA);
    }

    @Override // wx.b
    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474703899")) {
            iSurgeon.surgeon$dispatch("1474703899", new Object[]{this, jSONObject});
        } else {
            this.b = jSONObject;
        }
    }

    @Override // wx.b
    public final void F0(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1761265934")) {
            iSurgeon.surgeon$dispatch("-1761265934", new Object[]{this, aVar});
        }
    }

    @NotNull
    public final w1<Integer> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-465828965") ? (w1) iSurgeon.surgeon$dispatch("-465828965", new Object[]{this}) : this.e;
    }

    @NotNull
    public final List<kz.b> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776513962") ? (List) iSurgeon.surgeon$dispatch("-1776513962", new Object[]{this}) : this.c;
    }

    public final void P0(int i, @NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173250520")) {
            iSurgeon.surgeon$dispatch("173250520", new Object[]{this, Integer.valueOf(i), context});
            return;
        }
        i.f(context, "ctx");
        if (i < 0 || i >= this.c.size()) {
            return;
        }
        this.d.setValue(Integer.valueOf(i));
        JSONObject jSONObjectA = this.c.get(i).a();
        String string = jSONObjectA != null ? jSONObjectA.getString(DialogData.ActionBtn.ACTION_URL) : null;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (string.length() > 0) {
            this.a.invoke(context, string);
        }
    }

    public final void S0(int i, @NotNull List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768363884")) {
            iSurgeon.surgeon$dispatch("-768363884", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        i.f(list, "newTabs");
        this.c = list;
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        this.d.setValue(Integer.valueOf(h.b(i, 0, size)));
    }

    @Override // wx.b
    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146913929") ? (JSONObject) iSurgeon.surgeon$dispatch("1146913929", new Object[]{this}) : this.b;
    }
}
