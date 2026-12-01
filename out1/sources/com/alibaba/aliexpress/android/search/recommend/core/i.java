package com.alibaba.aliexpress.android.search.recommend.core;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSortProductHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SortProductHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/SortProductHelper$getDAICallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,824:1\n1855#2,2:825\n*S KotlinDebug\n*F\n+ 1 SortProductHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/SortProductHelper$getDAICallback$1\n*L\n441#1:825,2\n*E\n"})
public final class i implements du.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ia.d f7466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<w9.a> f7467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f7468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<Boolean, kotlin.l> f7469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList<w9.a> f7470f;

    public i(b bVar, ia.d dVar, List list, LinkedList linkedList, l lVar, LinkedList linkedList2) {
        this.f7465a = bVar;
        this.f7466b = dVar;
        this.f7467c = list;
        this.f7468d = linkedList;
        this.f7469e = lVar;
        this.f7470f = linkedList2;
    }

    public final void a(@NotNull Object... objArr) {
        Exception exc;
        ia.d dVar = this.f7466b;
        LinkedList<w9.a> linkedList = this.f7468d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133494034")) {
            iSurgeon.surgeon$dispatch("-133494034", new Object[]{this, objArr});
            return;
        }
        kotlin.jvm.internal.i.f(objArr, "p0");
        try {
            if (objArr.length == 0) {
                SortProductHelper sortProductHelper = SortProductHelper.f7422a;
                sortProductHelper.q("result empty");
                sortProductHelper.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                return;
            }
            Object obj = objArr[0];
            if (!(obj instanceof Map)) {
                SortProductHelper sortProductHelper2 = SortProductHelper.f7422a;
                sortProductHelper2.q("result not map");
                sortProductHelper2.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                return;
            }
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            SortProductHelper sortProductHelper3 = SortProductHelper.f7422a;
            JSONObject jSONObjectF = SortProductHelper.f((Map) obj);
            Boolean bool = jSONObjectF.getBoolean("success");
            boolean zBooleanValue = bool == null ? false : bool.booleanValue();
            Boolean bool2 = jSONObjectF.getBoolean("shouldReRank");
            boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
            String string = jSONObjectF.getString("msg");
            if (string == null) {
                string = "calculate complete";
            }
            String str = string;
            if (!zBooleanValue) {
                sortProductHelper3.q("getDAICallback_not_isSuccess_".concat(str));
                sortProductHelper3.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                return;
            }
            JSONArray jSONArray = jSONObjectF.getJSONArray("itemList");
            JSONObject jSONObject = jSONObjectF.getJSONObject("track");
            if (!zBooleanValue2) {
                SortProductHelper.h(jSONObject, str, jSONArray);
                sortProductHelper3.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                return;
            }
            if (jSONArray != null) {
                try {
                    if (!jSONArray.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (w9.a aVar : linkedList) {
                            BaseSearchBean bean = aVar.getBean();
                            AHEListBean aHEListBean = bean instanceof AHEListBean ? (AHEListBean) bean : null;
                            int pageNo = aHEListBean != null ? aHEListBean.getPageNo() : 0;
                            BaseSearchBean bean2 = aVar.getBean();
                            AHEListBean aHEListBean2 = bean2 instanceof AHEListBean ? (AHEListBean) bean2 : null;
                            arrayList2.add(new SortProductHelper.a(pageNo, aHEListBean2 != null ? aHEListBean2.getPagePos() : 0));
                        }
                        SortProductHelper sortProductHelper4 = SortProductHelper.f7422a;
                        LinkedList<w9.a> linkedList2 = this.f7470f;
                        LinkedList linkedList3 = linkedList;
                        try {
                            SortProductHelper.g(arrayList, jSONArray, arrayList2, linkedList3, linkedList2, this.f7465a);
                            linkedList = linkedList3;
                            try {
                                if (SortProductHelper.f7427f) {
                                    this.f7465a.s0(linkedList2);
                                }
                                if (arrayList.size() == 0) {
                                    sortProductHelper4.q("rank is zero");
                                    sortProductHelper4.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                                    return;
                                } else {
                                    linkedList3 = linkedList;
                                    SortProductHelper.h(jSONObject, str, jSONArray);
                                    sortProductHelper4.p(this.f7465a, dVar, this.f7467c, arrayList, this.f7469e);
                                    return;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                linkedList3 = linkedList;
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                        exc = e;
                        linkedList = linkedList3;
                        SortProductHelper sortProductHelper5 = SortProductHelper.f7422a;
                        sortProductHelper5.q("getDAICallback_success_catch_" + exc.getMessage());
                        sortProductHelper5.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                    }
                } catch (Exception e12) {
                    e = e12;
                    exc = e;
                    SortProductHelper sortProductHelper6 = SortProductHelper.f7422a;
                    sortProductHelper6.q("getDAICallback_success_catch_" + exc.getMessage());
                    sortProductHelper6.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
                }
            }
            try {
                sortProductHelper3.q("length not equal");
                sortProductHelper3.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
            } catch (Exception e13) {
                e = e13;
                linkedList = linkedList;
                exc = e;
                SortProductHelper sortProductHelper7 = SortProductHelper.f7422a;
                sortProductHelper7.q("getDAICallback_success_catch_" + exc.getMessage());
                sortProductHelper7.p(this.f7465a, dVar, this.f7467c, linkedList, this.f7469e);
            }
        } catch (Exception e14) {
            e = e14;
        }
    }

    public final void error(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481048520")) {
            iSurgeon.surgeon$dispatch("1481048520", new Object[]{this, str});
            return;
        }
        SortProductHelper sortProductHelper = SortProductHelper.f7422a;
        sortProductHelper.q("getDAICallback_error_" + str);
        sortProductHelper.p(this.f7465a, this.f7466b, this.f7467c, this.f7468d, this.f7469e);
    }
}
