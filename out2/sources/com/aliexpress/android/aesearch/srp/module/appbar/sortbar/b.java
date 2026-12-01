package com.aliexpress.android.aesearch.srp.module.appbar.sortbar;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import g00.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/sortbar/b;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "sortBar";

    @Nullable
    public g00.b f;

    @Nullable
    public g00.a g;

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989212159")) {
            iSurgeon.surgeon$dispatch("1989212159", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        try {
            this.f = V0(jSONObject);
            this.g = W0(jSONObject);
        } catch (Exception unused) {
            this.f = null;
            this.g = null;
        }
    }

    @Nullable
    public final g00.a T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-999582618") ? (g00.a) iSurgeon.surgeon$dispatch("-999582618", new Object[]{this}) : this.g;
    }

    @Nullable
    public final g00.b U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2010142752") ? (g00.b) iSurgeon.surgeon$dispatch("2010142752", new Object[]{this}) : this.f;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    public final g00.b V0(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        EmptyList emptyList;
        EmptyList emptyList2;
        String string;
        String str;
        String string2;
        String str2;
        boolean z;
        char c = 0;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114440969")) {
            return (g00.b) iSurgeon.surgeon$dispatch("114440969", new Object[]{this, jSONObject});
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("content");
        ArrayList arrayList = new ArrayList();
        if (jSONArray2 != null) {
            int size = jSONArray2.size();
            int i2 = 0;
            while (i2 < size) {
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                if (jSONObject4 == null) {
                    jSONArray = jSONArray2;
                } else {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "570073360")) {
                        Object[] objArr = new Object[i];
                        objArr[c] = this;
                        objArr[1] = jSONObject4;
                        emptyList2 = (List) iSurgeon2.surgeon$dispatch("570073360", objArr);
                    } else {
                        JSONArray jSONArray3 = jSONObject4.getJSONArray("sortOrders");
                        if (jSONArray3 == null) {
                            emptyList2 = EmptyList.INSTANCE;
                        } else {
                            EmptyList arrayList2 = new ArrayList();
                            int size2 = jSONArray3.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                JSONObject jSONObject5 = jSONArray3.getJSONObject(i3);
                                if (jSONObject5 != null) {
                                    String string3 = jSONObject5.getString("order");
                                    if (string3 == null) {
                                        string3 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    arrayList2.add(new d(string3, t.m(jSONObject5.getString("selected"), "true", true)));
                                }
                                i3++;
                                jSONArray2 = jSONArray2;
                            }
                            jSONArray = jSONArray2;
                            emptyList = arrayList2;
                        }
                        string = jSONObject4.getString("sortType");
                        if (string == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        } else {
                            str = string;
                        }
                        string2 = jSONObject4.getString("sortMultiCopy");
                        if (string2 == null) {
                            str2 = InitSecurityBridge.BLANK_STRING;
                        } else {
                            str2 = string2;
                        }
                        boolean zM = t.m(jSONObject4.getString("hideSortIcon"), "true", true);
                        i = 2;
                        if (emptyList.size() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList.add(new g00.c(zM, emptyList, z, str, str2));
                    }
                    jSONArray = jSONArray2;
                    emptyList = emptyList2;
                    string = jSONObject4.getString("sortType");
                    if (string == null) {
                        str = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str = string;
                    }
                    string2 = jSONObject4.getString("sortMultiCopy");
                    if (string2 == null) {
                        str2 = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str2 = string2;
                    }
                    boolean zM2 = t.m(jSONObject4.getString("hideSortIcon"), "true", true);
                    i = 2;
                    if (emptyList.size() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new g00.c(zM2, emptyList, z, str, str2));
                }
                i2++;
                jSONArray2 = jSONArray;
                c = 0;
            }
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject("pageInfo");
        return new g00.b((jSONObject6 == null || (jSONObject2 = jSONObject6.getJSONObject("trace")) == null || (jSONObject3 = jSONObject2.getJSONObject("utLogMap")) == null) ? null : jSONObject3.getString("tpp_buckets"), arrayList);
    }

    public final g00.a W0(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573530821")) {
            return (g00.a) iSurgeon.surgeon$dispatch("573530821", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("style");
        String str = null;
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("legalJeopardyInfoDTO") : null;
        if (jSONObject3 == null) {
            return new g00.a(false, null);
        }
        boolean zM = t.m(jSONObject3.getString("isShowHowWeRank"), "true", true);
        String string = jSONObject3.getString("iconUrl");
        if (string != null && string.length() > 0) {
            str = string;
        }
        return new g00.a(zM && str != null, str);
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1487134785") ? (String) iSurgeon.surgeon$dispatch("1487134785", new Object[]{this}) : this.e;
    }
}
