package com.alibaba.aliexpress.android.search.recommend.core;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.credentials.d1;
import com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.core.skeleton.SearchSkeletonDelegate;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.ae_dai_wrapper.service.DaiModel;
import com.aliexpress.android.ae_dai_wrapper.service.ModelPriority;
import com.aliexpress.android.ae_dai_wrapper.service.TrackDO;
import com.aliexpress.module.update.service.IUpdateService;
import dh0.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSortProductHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SortProductHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/SortProductHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,824:1\n1855#2,2:825\n1855#2,2:827\n1855#2,2:829\n*S KotlinDebug\n*F\n+ 1 SortProductHelper.kt\ncom/alibaba/aliexpress/android/search/recommend/core/SortProductHelper\n*L\n542#1:825,2\n569#1:827,2\n697#1:829,2\n*E\n"})
public final class SortProductHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f7423b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f7424c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f7425d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static String f7426e = "-1";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7427f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f7430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f7431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f7432k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final SortProductHelper f7422a = new SortProductHelper();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final ReentrantLock f7428g = new ReentrantLock();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f7429h = kotlin.f.b(new kv1.a<Handler>() { // from class: com.alibaba.aliexpress.android.search.recommend.core.SortProductHelper$handler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m148invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1310145626") ? (Handler) iSurgeon.surgeon$dispatch("1310145626", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f7433l = kotlin.f.b(new kv1.a<TrackDO>() { // from class: com.alibaba.aliexpress.android.search.recommend.core.SortProductHelper$userTrackDO$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final TrackDO m149invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1427258011") ? (TrackDO) iSurgeon.surgeon$dispatch("1427258011", new Object[]{this}) : new TrackDO(19999, "Rcmd_Product_Sort", (JSONObject) null);
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7435b;

        public a(int i10, int i11) {
            this.f7434a = i10;
            this.f7435b = i11;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1794885788") ? ((Integer) iSurgeon.surgeon$dispatch("-1794885788", new Object[]{this})).intValue() : this.f7434a;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "252606167") ? ((Integer) iSurgeon.surgeon$dispatch("252606167", new Object[]{this})).intValue() : this.f7435b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-929941484")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-929941484", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7434a == aVar.f7434a && this.f7435b == aVar.f7435b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-40315957") ? ((Integer) iSurgeon.surgeon$dispatch("-40315957", new Object[]{this})).intValue() : (this.f7434a * 31) + this.f7435b;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1946706023")) {
                return (String) iSurgeon.surgeon$dispatch("-1946706023", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("BeanPosition(pageNo=");
            sb2.append(this.f7434a);
            sb2.append(", pagePos=");
            return android.taobao.windvane.webview.c.a(sb2, this.f7435b, ')');
        }
    }

    public static void a(b bVar, ANCContainerView aNCContainerView, List list, l lVar) {
        SortProductHelper sortProductHelper = f7422a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637543948")) {
            iSurgeon.surgeon$dispatch("1637543948", new Object[]{bVar, aNCContainerView, list, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "$refreshData");
        try {
            sortProductHelper.n(bVar, aNCContainerView, list, lVar);
        } catch (Exception e10) {
            sortProductHelper.q("sortProductRunMainThread_catch_" + e10.getMessage());
        }
    }

    public static void b(ia.c cVar, ia.d dVar, List list, List list2, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189623022")) {
            iSurgeon.surgeon$dispatch("-189623022", new Object[]{cVar, dVar, list, lVar, list2});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "$datasource");
        kotlin.jvm.internal.i.f(dVar, "$totalResult");
        kotlin.jvm.internal.i.f(list, "$unExposure");
        kotlin.jvm.internal.i.f(lVar, "$refreshData");
        if (!kotlin.jvm.internal.i.a(cVar.d0(), dVar)) {
            cVar.f14019z = false;
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w9.a aVar = (w9.a) it.next();
            if (list2 != null) {
                list2.add(aVar);
            }
        }
        lVar.invoke(Boolean.FALSE);
    }

    public static void c(JSONObject jSONObject, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665492925")) {
            iSurgeon.surgeon$dispatch("-665492925", new Object[]{str, jSONObject, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "$costTime");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg", str);
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        if (jSONString == null) {
            jSONString = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("trace", jSONString);
        linkedHashMap.put("costTime", str2);
        linkedHashMap.put("deviceLevel", f7422a.i());
        ke.i.t("Page_Home", "DaiCalculateSuccess", linkedHashMap);
    }

    public static void d(b bVar, ia.d dVar, LinkedList linkedList, l lVar, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810003155")) {
            iSurgeon.surgeon$dispatch("1810003155", new Object[]{bVar, dVar, linkedList, lVar, list});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$datasource");
        kotlin.jvm.internal.i.f(lVar, "$refreshData");
        kotlin.jvm.internal.i.f(list, "$cells");
        if (f7431j) {
            if (kotlin.jvm.internal.i.a(bVar.d0(), dVar)) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    list.add((w9.a) it.next());
                }
                lVar.invoke(Boolean.FALSE);
            } else {
                bVar.f14019z = false;
            }
            SortProductHelper sortProductHelper = f7422a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1288869342")) {
                iSurgeon2.surgeon$dispatch("-1288869342", new Object[]{sortProductHelper});
            } else {
                String strValueOf = String.valueOf(System.currentTimeMillis() - f7430i);
                LinkedHashMap linkedHashMapC = d1.c("msg", "time out");
                linkedHashMapC.put("deviceLevel", sortProductHelper.i());
                linkedHashMapC.put("costTime", strValueOf);
                ke.i.t("Page_Home", "DaiCalculateTimeOut", linkedHashMapC);
            }
            f7432k = true;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1719993262")) {
                iSurgeon3.surgeon$dispatch("1719993262", new Object[]{sortProductHelper});
            } else {
                f7425d++;
            }
        }
    }

    public static void e(LinkedList linkedList, JSONObject jSONObject, du.b bVar, String str, boolean z10, b bVar2, ia.d dVar, List list, LinkedList linkedList2, l lVar) {
        JSONArray jSONArray;
        char c10;
        int i10;
        du.e hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163855003")) {
            iSurgeon.surgeon$dispatch("-1163855003", new Object[]{linkedList, jSONObject, bVar, str, Boolean.valueOf(z10), bVar2, dVar, list, linkedList2, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "$refreshData");
        SortProductHelper sortProductHelper = f7422a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1083448936")) {
            jSONArray = (JSONArray) iSurgeon2.surgeon$dispatch("1083448936", new Object[]{sortProductHelper, linkedList});
            c10 = 5;
        } else {
            jSONArray = new JSONArray();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            int size = linkedList.size();
            int i11 = 0;
            c10 = 5;
            while (i11 < size) {
                BaseSearchBean bean = ((w9.a) linkedList.get(i11)).getBean();
                String str2 = strValueOf + i11;
                JSONObject jSONObject2 = new JSONObject();
                String str3 = strValueOf;
                int i12 = size;
                SortProductHelper sortProductHelper2 = sortProductHelper;
                if (bean instanceof AHEListBean) {
                    AHEListBean aHEListBean = (AHEListBean) bean;
                    String string = aHEListBean.getModel().getString("productId");
                    aHEListBean.getMStorage().put("uniqueId", (Object) str2);
                    JSONObject jSONObject3 = aHEListBean.getModel().getJSONObject("jarvisMap");
                    JSONObject jSONObject4 = aHEListBean.getModel().getJSONObject("trace");
                    JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("utLogMap") : null;
                    String string2 = jSONObject5 != null ? jSONObject5.getString("x_object_type") : null;
                    if (string2 == null) {
                        string2 = CodeInputView.EMPTY_TEXT;
                    }
                    int i13 = i11;
                    String string3 = aHEListBean.getModel().getString("albumId");
                    if (string3 == null) {
                        string3 = CodeInputView.EMPTY_TEXT;
                    }
                    jSONObject2.put("x_object_id", string);
                    jSONObject2.put("albumId", string3);
                    jSONObject2.put("uniqueId", str2);
                    jSONObject2.put("utlogMap", jSONObject5);
                    jSONObject2.put("jarvisMap", jSONObject3);
                    jSONObject2.put("x_object_type", string2);
                    jSONObject2.put("fixed", SplashScreen.track.spmD);
                    jSONArray.add(jSONObject2);
                    i10 = i13;
                } else {
                    i10 = i11;
                    if (!(linkedList.get(i10) instanceof SearchSkeletonDelegate.a) && (bean instanceof BaseSearchListBean)) {
                        BaseSearchListBean baseSearchListBean = (BaseSearchListBean) bean;
                        if (baseSearchListBean.getItemId() == null) {
                            baseSearchListBean.setItemId(str2);
                        }
                        jSONObject2.put("x_object_id", baseSearchListBean.getItemId());
                        jSONObject2.put("albumId", CodeInputView.EMPTY_TEXT);
                        jSONObject2.put("uniqueId", str2);
                        jSONObject2.put("utlogMap", new LinkedHashMap());
                        jSONObject2.put("jarvisMap", new LinkedHashMap());
                        jSONObject2.put("x_object_type", CodeInputView.EMPTY_TEXT);
                        jSONObject2.put("fixed", "1");
                        jSONArray.add(jSONObject2);
                    }
                }
                i11 = i10 + 1;
                strValueOf = str3;
                size = i12;
                sortProductHelper = sortProductHelper2;
            }
        }
        SortProductHelper sortProductHelper3 = sortProductHelper;
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("jarvisContext", jSONObject);
        jSONObject6.put("uttid", ne.a.c(com.aidc.immortal.a.f6247a));
        jSONObject6.put("netWorkType", u.a(com.aidc.immortal.a.f6247a));
        if (j61.a.b().k()) {
            try {
                jSONObject6.put("userId", (Object) String.valueOf(j61.a.b().c().memberSeq));
            } catch (SkyNeedLoginException e10) {
                e10.printStackTrace();
            }
        }
        jSONObject6.put("deviceLevel", sortProductHelper3.i());
        jSONObject6.put("cells", jSONArray);
        jSONObject6.put("osType", "android");
        jSONObject6.put("appVersion", String.valueOf(wa0.b.b()));
        jSONObject6.put("triggerAction", "backToHome");
        String latestNewPVSessionId = bVar.getLatestNewPVSessionId("Page_Home");
        if (latestNewPVSessionId != null) {
            jSONObject6.put("sessionId", latestNewPVSessionId);
        }
        if (str != null) {
            jSONObject6.put("traceId", str);
        }
        HashMap map = new HashMap();
        map.put("walleInput", JSON.toJSONString(jSONObject6, SerializerFeature.DisableCircularReferenceDetect));
        ISurgeon iSurgeon3 = $surgeonFlag;
        DaiModel daiModelFindDaiModel = bVar.findDaiModel(InstrumentAPI.support(iSurgeon3, "-1943420813") ? (TrackDO) iSurgeon3.surgeon$dispatch("-1943420813", new Object[]{sortProductHelper3}) : (TrackDO) f7433l.getValue());
        if (daiModelFindDaiModel == null) {
            sortProductHelper3.q("not fund model");
            if (z10) {
                sortProductHelper3.p(bVar2, dVar, list, linkedList2, lVar);
                return;
            } else {
                f7431j = false;
                return;
            }
        }
        if (z10) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-498439699")) {
                Object[] objArr = new Object[7];
                objArr[0] = sortProductHelper3;
                objArr[1] = bVar2;
                objArr[2] = dVar;
                objArr[3] = list;
                objArr[4] = linkedList2;
                objArr[c10] = linkedList;
                objArr[6] = lVar;
                hVar = (du.e) iSurgeon4.surgeon$dispatch("-498439699", objArr);
            } else {
                hVar = new i(bVar2, dVar, list, linkedList2, lVar, linkedList);
            }
        } else {
            ISurgeon iSurgeon5 = $surgeonFlag;
            hVar = InstrumentAPI.support(iSurgeon5, "-1813227188") ? (du.e) iSurgeon5.surgeon$dispatch("-1813227188", new Object[]{sortProductHelper3}) : new h();
        }
        bVar.addComputeTask(daiModelFindDaiModel, map, ModelPriority.NORMAL, hVar);
    }

    public static final JSONObject f(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486707171")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1486707171", new Object[]{f7422a, map});
        }
        Set setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        for (Object obj : setKeySet) {
            if ((obj instanceof String) && map.get(obj) != null) {
                if (kotlin.jvm.internal.i.a(obj, "success") || kotlin.jvm.internal.i.a(obj, "shouldReRank")) {
                    Object obj2 = map.get(obj);
                    jSONObject.put(obj, obj2 instanceof Boolean ? (Boolean) obj2 : null);
                } else if (kotlin.jvm.internal.i.a(obj, "msg")) {
                    Object obj3 = map.get(obj);
                    jSONObject.put(obj, obj3 instanceof String ? (String) obj3 : null);
                } else if (kotlin.jvm.internal.i.a(obj, "track")) {
                    Object obj4 = map.get(obj);
                    jSONObject.put(obj, obj4 instanceof JSONObject ? (JSONObject) obj4 : null);
                } else if (kotlin.jvm.internal.i.a(obj, "itemList")) {
                    Object obj5 = map.get(obj);
                    jSONObject.put(obj, obj5 instanceof JSONArray ? (JSONArray) obj5 : null);
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(ArrayList arrayList, JSONArray jSONArray, ArrayList arrayList2, LinkedList linkedList, LinkedList linkedList2, b bVar) {
        Object obj;
        w9.a aVar;
        int i10 = 5;
        char c10 = 1;
        char c11 = 0;
        SortProductHelper sortProductHelper = f7422a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138245260")) {
            iSurgeon.surgeon$dispatch("-138245260", new Object[]{sortProductHelper, arrayList, jSONArray, arrayList2, linkedList, linkedList2, bVar});
            return;
        }
        int size = jSONArray.size();
        int i11 = 0;
        while (i11 < size && arrayList.size() < linkedList.size() && i11 < arrayList2.size()) {
            a aVar2 = (a) arrayList2.get(i11);
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            String string = jSONObject != null ? jSONObject.getString("uniqueId") : null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "-1505062485")) {
                Iterator it = linkedList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    aVar = (w9.a) it.next();
                    if (aVar.getBean() instanceof AHEListBean) {
                        AHEListBean aHEListBean = (AHEListBean) aVar;
                        Object obj2 = aHEListBean.getMStorage().get("uniqueId");
                        String str = obj2 instanceof String ? (String) obj2 : null;
                        if (str == null) {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        if (kotlin.jvm.internal.i.a(string, str)) {
                            JSONObject jSONObject2 = aHEListBean.getModel().getJSONObject("trace");
                            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("utLogMap") : null;
                            if (jSONObject3 != null) {
                                String string2 = jSONObject3.getString("pagePos");
                                String string3 = jSONObject3.getString("pageNo");
                                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                                    jSONObject3.put("pagePos", (Object) String.valueOf(aVar2.b()));
                                    jSONObject3.put("pageNo", (Object) String.valueOf(aVar2.a()));
                                }
                            }
                            aHEListBean.setPagePos(aVar2.b());
                            aHEListBean.setPageNo(aVar2.a());
                            obj = aVar;
                            if (!f7427f) {
                                break;
                            }
                            bVar.t0(aVar);
                            linkedList2.remove(aVar);
                            break;
                        }
                    } else if (!(aVar instanceof SearchSkeletonDelegate.a) && (aVar.getBean() instanceof BaseSearchListBean)) {
                        BaseSearchBean bean = aVar.getBean();
                        BaseSearchListBean baseSearchListBean = bean instanceof BaseSearchListBean ? (BaseSearchListBean) bean : null;
                        if (kotlin.jvm.internal.i.a(string, baseSearchListBean != null ? baseSearchListBean.getItemId() : null)) {
                            obj = aVar;
                            if (!f7427f) {
                                break;
                            }
                            bVar.t0(aVar);
                            linkedList2.remove(aVar);
                            break;
                        }
                    }
                }
            } else {
                Object[] objArr = new Object[i10];
                objArr[c11] = sortProductHelper;
                objArr[c10] = linkedList2;
                objArr[2] = string;
                objArr[3] = aVar2;
                objArr[4] = bVar;
                obj = (w9.a) iSurgeon2.surgeon$dispatch("-1505062485", objArr);
            }
            if (obj != null) {
                obj = aVar;
                obj = aVar;
                arrayList.add(obj);
            } else {
                obj = aVar;
                obj = aVar;
            }
            i11++;
            i10 = 5;
            c10 = 1;
            c11 = 0;
        }
    }

    public static final void h(final JSONObject jSONObject, final String str, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147804128")) {
            iSurgeon.surgeon$dispatch("-147804128", new Object[]{f7422a, str, jSONArray, jSONObject});
        } else {
            final String strValueOf = String.valueOf(System.currentTimeMillis() - f7430i);
            j.f7471b.a().a(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.f
                @Override // java.lang.Runnable
                public final void run() {
                    SortProductHelper.c(jSONObject, str, strValueOf);
                }
            });
        }
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000525984")) {
            return (String) iSurgeon.surgeon$dispatch("2000525984", new Object[]{this});
        }
        if (!kotlin.jvm.internal.i.a(f7426e, "-1")) {
            return f7426e;
        }
        try {
            IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
            if (serviceInstance != null) {
                f7426e = String.valueOf(serviceInstance.getDeviceLevel());
            }
        } catch (Exception unused) {
        }
        return f7426e;
    }

    public final Handler j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "730861506") ? (Handler) iSurgeon.surgeon$dispatch("730861506", new Object[]{this}) : (Handler) f7429h.getValue();
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007294252")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2007294252", new Object[]{this})).booleanValue();
        }
        if (!f7423b) {
            r("not click");
            return false;
        }
        if (f7424c != null) {
            return true;
        }
        r("walle data null");
        return false;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054178115")) {
            iSurgeon.surgeon$dispatch("2054178115", new Object[]{this});
        } else {
            f7423b = false;
            f7424c = null;
        }
    }

    public final void m(int i10, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891472089")) {
            iSurgeon.surgeon$dispatch("-891472089", new Object[]{this, str, str2, Integer.valueOf(i10)});
            return;
        }
        ReentrantLock reentrantLock = f7428g;
        reentrantLock.lock();
        try {
            f7423b = true;
            f7424c = str;
            kotlin.l lVar = kotlin.l.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void n(@Nullable final b bVar, @Nullable ANCContainerView aNCContainerView, @Nullable final List<w9.a> list, @NotNull final l<? super Boolean, kotlin.l> lVar) {
        ia.d dVarD0;
        ia.d dVarY;
        char c10;
        final ia.d dVar;
        final LinkedList linkedList;
        Collection<w9.a> arrayList;
        char c11;
        char c12;
        List list2;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81895042")) {
            iSurgeon.surgeon$dispatch("81895042", new Object[]{this, bVar, aNCContainerView, list, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "refreshData");
        if ("KR".equals(tg0.e.q().g())) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "117417492") ? ((Boolean) iSurgeon2.surgeon$dispatch("117417492", new Object[]{this})).booleanValue() : f7425d > 3) || f7431j) {
            return;
        }
        final du.b bVarA = du.c.b.a();
        if (bVarA == null) {
            r("wrapperService is null");
            return;
        }
        f7432k = false;
        f7430i = System.currentTimeMillis();
        if (bVar == null || (dVarD0 = bVar.d0()) == null || (dVarY = bVar.o()) == null) {
            return;
        }
        JSONObject jSONObjectC = dVarY.c();
        if (jSONObjectC == null) {
            jSONObjectC = new JSONObject();
        }
        JSONObject jSONObject = jSONObjectC.getJSONObject("edgeConfig");
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("needTriggerRank") : null;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        Boolean bool2 = jSONObject != null ? jSONObject.getBoolean("enable") : null;
        boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
        Boolean bool3 = jSONObject != null ? jSONObject.getBoolean("enable_real_exposure") : null;
        boolean zBooleanValue3 = bool3 == null ? false : bool3.booleanValue();
        f7427f = ka.c.f14400a.e(bVar);
        if (!zBooleanValue2) {
            r("enAbelRank is false");
            return;
        }
        if (!bVarA.isMNNEnable()) {
            r("mnn is failed");
            return;
        }
        if (!bVarA.isDaiEnable()) {
            r("dai is failed");
            return;
        }
        if (bVarA.isModelsEmpty()) {
            r("models not fund");
            return;
        }
        List<w9.a> list3 = list;
        if (list3 == null || list3.isEmpty()) {
            r("cells is null or empty");
            return;
        }
        final LinkedList linkedList2 = new LinkedList();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2062706238")) {
            c10 = 2;
            zBooleanValue3 = ((Boolean) iSurgeon3.surgeon$dispatch("2062706238", new Object[]{this, bVar, Boolean.valueOf(zBooleanValue3)})).booleanValue();
        } else {
            c10 = 2;
            if (!zBooleanValue3 || bVar.C == null) {
                zBooleanValue3 = false;
            }
        }
        if (zBooleanValue3) {
            bb.d dVar2 = bVar.C;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1871765397")) {
                Object[] objArr = new Object[4];
                objArr[0] = this;
                objArr[1] = dVar2;
                objArr[c10] = list;
                objArr[3] = aNCContainerView;
                list2 = (List) iSurgeon4.surgeon$dispatch("-1871765397", objArr);
            } else {
                ArrayList arrayList2 = new ArrayList();
                if (dVar2 != null && aNCContainerView != null) {
                    try {
                        dt.a aVar = (dt.a) aNCContainerView.getAdapterHelper().g().s().get(aNCContainerView.findLastVisibleItemPos());
                        kotlin.jvm.internal.i.f(list, "<this>");
                        if (list.indexOf(aVar) > 0 && (i10 = r0 + 1) < list.size()) {
                            int size = list.size();
                            for (i10 = r0 + 1; i10 < size; i10++) {
                                w9.a aVar2 = list.get(i10);
                                if (aVar2 instanceof SearchSkeletonDelegate.a) {
                                    break;
                                }
                                arrayList2.add(aVar2);
                            }
                        }
                    } catch (Exception e10) {
                        String message = e10.getMessage();
                        if (message != null) {
                            f7422a.q("filterNewExposure_".concat(message));
                        }
                    }
                }
                list2 = arrayList2;
            }
            linkedList2.addAll(list2);
        } else {
            for (int size2 = list.size() - 1; -1 < size2; size2--) {
                w9.a aVar3 = list.get(size2);
                if (!(aVar3 instanceof SearchSkeletonDelegate.a)) {
                    if (!(aVar3 != null) || !(aVar3.getBean() instanceof AHEListBean)) {
                        break;
                    }
                    BaseSearchBean bean = aVar3.getBean();
                    kotlin.jvm.internal.i.d(bean, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean");
                    if (((AHEListBean) bean).isExposed()) {
                        break;
                    } else {
                        linkedList2.addFirst(aVar3);
                    }
                }
            }
        }
        if (linkedList2.size() < 2) {
            r("unExpose is 1");
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (bVarA.findDaiModel(InstrumentAPI.support(iSurgeon5, "-1943420813") ? (TrackDO) iSurgeon5.surgeon$dispatch("-1943420813", new Object[]{this}) : (TrackDO) f7433l.getValue()) == null) {
            r("models not match");
            return;
        }
        f7431j = true;
        ia.d dVarY2 = bVar.o();
        String strI = dVarY2 != null ? dVarY2.i() : null;
        if (zBooleanValue) {
            int size3 = linkedList2.size();
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "403295764")) {
                c12 = 4;
                c11 = 1;
                iSurgeon6.surgeon$dispatch("403295764", new Object[]{this, list, bVar, Integer.valueOf(size3), lVar});
            } else {
                c11 = 1;
                c12 = 4;
                if (!za.a.f17434a.n()) {
                    list.size();
                    int size4 = list.size();
                    if (1 <= size3) {
                        int i11 = 1;
                        while (true) {
                            list.remove(size4 - i11);
                            if (i11 == size3) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                lVar.invoke(Boolean.TRUE);
                bVar.f14019z = true;
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1373543309")) {
                Object[] objArr2 = new Object[6];
                objArr2[0] = this;
                objArr2[c11] = bVar;
                objArr2[2] = list;
                objArr2[3] = dVarD0;
                objArr2[c12] = linkedList2;
                objArr2[5] = lVar;
                iSurgeon7.surgeon$dispatch("1373543309", objArr2);
                dVar = dVarD0;
                linkedList = linkedList2;
            } else {
                dVar = dVarD0;
                linkedList = linkedList2;
                j().postDelayed(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        SortProductHelper.d(bVar, dVar, linkedList2, lVar, list);
                    }
                }, 3000L);
            }
        } else {
            dVar = dVarD0;
            linkedList = linkedList2;
        }
        if (!f7427f || (arrayList = bVar.r0()) == null) {
            arrayList = new ArrayList<>();
        }
        final LinkedList linkedList3 = new LinkedList();
        linkedList3.addAll(linkedList);
        linkedList3.addAll(arrayList);
        final ia.d dVar3 = dVar;
        final boolean z10 = zBooleanValue;
        final JSONObject jSONObject2 = jSONObjectC;
        final String str = strI;
        j.f7471b.a().a(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.c
            @Override // java.lang.Runnable
            public final void run() {
                LinkedList linkedList4 = linkedList;
                SortProductHelper.e(linkedList3, jSONObject2, bVarA, str, z10, bVar, dVar3, list, linkedList4, lVar);
            }
        });
    }

    public final void o(@Nullable final b bVar, @Nullable final ANCContainerView aNCContainerView, @Nullable final List<w9.a> list, @NotNull final l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634077512")) {
            iSurgeon.surgeon$dispatch("1634077512", new Object[]{this, bVar, aNCContainerView, list, lVar});
        } else {
            kotlin.jvm.internal.i.f(lVar, "refreshData");
            j().post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.d
                @Override // java.lang.Runnable
                public final void run() {
                    SortProductHelper.a(bVar, aNCContainerView, list, lVar);
                }
            });
        }
    }

    public final void p(final ia.c cVar, final ia.d dVar, final List<w9.a> list, final List<? extends w9.a> list2, final l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474472478")) {
            iSurgeon.surgeon$dispatch("-1474472478", new Object[]{this, cVar, dVar, list, list2, lVar});
            return;
        }
        f7431j = false;
        if (f7432k) {
            return;
        }
        j().removeCallbacksAndMessages(null);
        j().post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.recommend.core.e
            @Override // java.lang.Runnable
            public final void run() {
                ia.d dVar2 = dVar;
                List list3 = list2;
                SortProductHelper.b(cVar, dVar2, list3, list, lVar);
            }
        });
    }

    public final void q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590972338")) {
            iSurgeon.surgeon$dispatch("1590972338", new Object[]{this, str});
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - f7430i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (TextUtils.isEmpty(str)) {
            linkedHashMap.put("msg", "empty msg");
        } else {
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            linkedHashMap.put("msg", str);
        }
        linkedHashMap.put("costTime", strValueOf);
        linkedHashMap.put("deviceLevel", i());
        ke.i.t("Page_Home", "DaiCalculateError", linkedHashMap);
    }

    public final void r(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614836342")) {
            iSurgeon.surgeon$dispatch("614836342", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("msg", str);
        linkedHashMap.put("deviceLevel", i());
        ke.i.t("Page_Home", "DaiCalculateJump", linkedHashMap);
    }
}
