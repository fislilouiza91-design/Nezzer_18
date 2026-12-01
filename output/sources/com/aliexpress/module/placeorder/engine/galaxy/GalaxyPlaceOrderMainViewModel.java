package com.aliexpress.module.placeorder.engine.galaxy;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.v0;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.detect.WhiteScreenRecorder;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.global.payment.floor.widgets.AHEAePaymentPageRefreshEventHandler;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.placeorder.biz.data.GalaxyPlaceOrderRepositoryImpl;
import com.aliexpress.module.placeorder.engine.data.CheckoutData;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import com.aliexpress.module.placeorder.engine.data.PageConfig;
import com.aliexpress.module.placeorder.engine.data.RenderRequestParam;
import com.aliexpress.module.placeorder.engine.data.RightBean;
import com.aliexpress.module.placeorder.engine.exception.GalaxyComponentInterceptException;
import com.aliexpress.module.placeorder.engine.exception.LimitException;
import com.aliexpress.module.placeorder.engine.utils.MtopStreamUtil;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.track.TrackHelper;
import com.aliexpress.w.counter.signup.model.StateEvent;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.tao.log.TLog;
import com.uc.webview.export.extension.UCCore;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import dh0.u;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableZip;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/placeorder/engine/galaxy/GalaxyPlaceOrderMainViewModel;", "Landroidx/lifecycle/v0;", "Lcx0/h;", "Lcom/aliexpress/anc/core/container/vm/o;", "<init>", "()V", "engine_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalaxyPlaceOrderMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalaxyPlaceOrderMainViewModel.kt\ncom/aliexpress/module/placeorder/engine/galaxy/GalaxyPlaceOrderMainViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1986:1\n1#2:1987\n288#3,2:1988\n1855#3,2:1990\n1855#3,2:1992\n1238#3,4:1995\n1238#3,4:2000\n1238#3,4:2006\n1549#3:2010\n1620#3,3:2011\n1855#3,2:2014\n800#3,11:2016\n1855#3,2:2027\n819#3:2029\n847#3,2:2030\n819#3:2032\n847#3,2:2033\n819#3:2035\n847#3,2:2036\n1855#3,2:2038\n1855#3,2:2040\n1549#3:2042\n1620#3,3:2043\n1855#3,2:2046\n392#4:1994\n392#4:1999\n442#4:2004\n392#4:2005\n*S KotlinDebug\n*F\n+ 1 GalaxyPlaceOrderMainViewModel.kt\ncom/aliexpress/module/placeorder/engine/galaxy/GalaxyPlaceOrderMainViewModel\n*L\n550#1:1988,2\n1011#1:1990,2\n1015#1:1992,2\n1026#1:1995,4\n1033#1:2000,4\n1065#1:2006,4\n1089#1:2010\n1089#1:2011,3\n1374#1:2014,2\n1379#1:2016,11\n1380#1:2027,2\n1394#1:2029\n1394#1:2030,2\n1397#1:2032\n1397#1:2033,2\n1400#1:2035\n1400#1:2036,2\n1429#1:2038,2\n1487#1:2040,2\n1681#1:2042\n1681#1:2043,3\n1858#1:2046,2\n1026#1:1994\n1033#1:1999\n1065#1:2004\n1065#1:2005\n*E\n"})
public final class GalaxyPlaceOrderMainViewModel extends v0 implements cx0.h, com.aliexpress.anc.core.container.vm.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String A;

    @NotNull
    public final String B;

    @NotNull
    public final String C;
    public GalaxyPlaceOrderRepositoryImpl D;
    public io.reactivex.disposables.a E;
    public GalaxyPlaceOrderEngine F;

    @NotNull
    public cx0.f G;
    public long H;
    public AEFrontPaymentEngine I;

    @Nullable
    public t J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    @Nullable
    public Map<String, String> O;

    @Nullable
    public final HashMap<String, String> P;
    public boolean Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e0 f34521a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0 f34522b = new e0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e0 f34523c = new e0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e0 f34524d = new e0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e0 f34525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final e0<List<IAncItemModel>> f34527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final e0<List<IAncItemModel>> f34528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final e0<List<IAncItemModel>> f34529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.arch.h> f34530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final e0<Integer> f34531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final e0<PageConfig> f34532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final e0<PODialogData> f34533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final e0<PODialogData> f34534n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f34535o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final e0<PageConfig.Popup> f34536p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final e0<List<AHETemplateItem>> f34537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public AEBasicActivity f34538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public WhiteScreenRecorder f34539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f34541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final e0<String> f34542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final e0<IAncItemModel> f34543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final e0<Map<String, String>> f34544x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f34545y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final ArrayList f34546z;

    public GalaxyPlaceOrderMainViewModel() {
        new e0();
        this.f34525e = new e0();
        this.f34527g = new e0<>();
        this.f34528h = new e0<>();
        this.f34529i = new e0<>();
        this.f34530j = new e0<>();
        this.f34531k = new e0<>();
        this.f34532l = new e0<>();
        this.f34533m = new e0<>();
        this.f34534n = new e0<>();
        this.f34535o = new e0<>();
        this.f34536p = new e0<>();
        this.f34537q = new e0<>();
        this.f34542v = new e0<>();
        this.f34543w = new e0<>();
        this.f34544x = new e0<>(null);
        this.f34545y = new e0<>(Boolean.FALSE);
        this.f34546z = new ArrayList();
        this.A = "PersuasionTS";
        this.B = "GalaxyPlaceOrderMainViewModel";
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.i.e(string, "randomUUID().toString()");
        this.C = string;
        this.G = new cx0.f();
        this.P = new HashMap<>();
    }

    public static void N0(GalaxyPlaceOrderMainViewModel$checkout$8 galaxyPlaceOrderMainViewModel$checkout$8, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506352883")) {
            iSurgeon.surgeon$dispatch("1506352883", new Object[]{galaxyPlaceOrderMainViewModel$checkout$8, obj});
        } else {
            galaxyPlaceOrderMainViewModel$checkout$8.invoke(obj);
        }
    }

    public static void O0(GalaxyPlaceOrderMainViewModel$loadFillCardPage$1 galaxyPlaceOrderMainViewModel$loadFillCardPage$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69092130")) {
            iSurgeon.surgeon$dispatch("-69092130", new Object[]{galaxyPlaceOrderMainViewModel$loadFillCardPage$1, obj});
        } else {
            galaxyPlaceOrderMainViewModel$loadFillCardPage$1.invoke(obj);
        }
    }

    public static void P0(GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3 galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277744705")) {
            iSurgeon.surgeon$dispatch("1277744705", new Object[]{galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3, obj});
        } else {
            galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3.invoke(obj);
        }
    }

    public static void S0(GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$2 galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839735202")) {
            iSurgeon.surgeon$dispatch("839735202", new Object[]{galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$2, obj});
        } else {
            galaxyPlaceOrderMainViewModel$handleFillCardPageReturn$2.invoke(obj);
        }
    }

    public static void T0(AnonymousClass2 anonymousClass2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "382622213")) {
            iSurgeon.surgeon$dispatch("382622213", new Object[]{anonymousClass2, obj});
        } else {
            anonymousClass2.invoke(obj);
        }
    }

    public static void U0(GalaxyPlaceOrderMainViewModel$checkout$9 galaxyPlaceOrderMainViewModel$checkout$9, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742339939")) {
            iSurgeon.surgeon$dispatch("-1742339939", new Object[]{galaxyPlaceOrderMainViewModel$checkout$9, obj});
        } else {
            galaxyPlaceOrderMainViewModel$checkout$9.invoke(obj);
        }
    }

    public static boolean V0(GalaxyPlaceOrderMainViewModel this$0, Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084058101")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2084058101", new Object[]{this$0, data})).booleanValue();
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(data, "data");
        if (data instanceof CheckoutData) {
            return true;
        }
        if (!(data instanceof t)) {
            return false;
        }
        com.aliexpress.service.utils.l.a(this$0.B, TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC, new Object[0]);
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this$0.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        ke.i.H(galaxyPlaceOrderEngine.b().getPage(), "PlaceOrderRequestAsyncSuccess", PlaceOrderPageFlash.BIZ_CODE, this$0.L1(null));
        this$0.H0().m(0);
        this$0.S1((t) data);
        return false;
    }

    public static void W0(GalaxyPlaceOrderMainViewModel$streamRefresh$2 galaxyPlaceOrderMainViewModel$streamRefresh$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-369583271")) {
            iSurgeon.surgeon$dispatch("-369583271", new Object[]{galaxyPlaceOrderMainViewModel$streamRefresh$2, obj});
        } else {
            galaxyPlaceOrderMainViewModel$streamRefresh$2.invoke(obj);
        }
    }

    public static void X0(AnonymousClass1 anonymousClass1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55387290")) {
            iSurgeon.surgeon$dispatch("-55387290", new Object[]{anonymousClass1, obj});
        } else {
            anonymousClass1.invoke(obj);
        }
    }

    public static void Y0(GalaxyPlaceOrderMainViewModel this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68813795")) {
            iSurgeon.surgeon$dispatch("68813795", new Object[]{this$0});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.M = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0143 A[Catch: Exception -> 0x0125, TryCatch #2 {Exception -> 0x0125, blocks: (B:18:0x009a, B:20:0x00a1, B:23:0x00c7, B:25:0x00cd, B:27:0x00ee, B:38:0x012a, B:40:0x0133, B:42:0x0139, B:43:0x013d, B:45:0x0143, B:47:0x014b, B:49:0x015f, B:50:0x016e, B:33:0x0113, B:52:0x0177, B:54:0x017d, B:66:0x01d8, B:68:0x01e1, B:70:0x01e7, B:71:0x01eb, B:73:0x01f1, B:75:0x01f9, B:76:0x020b, B:64:0x01c7, B:55:0x018e, B:61:0x01b6, B:56:0x019f, B:58:0x01ac, B:28:0x00fd, B:30:0x0109), top: B:88:0x009a, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x013d A[SYNTHETIC] */
    public static CheckoutData Z0(GalaxyPlaceOrderMainViewModel this$0, Object it) {
        double d12;
        Object obj;
        double d13;
        JSONArray jSONArray;
        List listM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32005660")) {
            return (CheckoutData) iSurgeon.surgeon$dispatch("-32005660", new Object[]{this$0, it});
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(it, "it");
        CheckoutData checkoutData = (CheckoutData) it;
        String str = this$0.B;
        com.aliexpress.service.utils.l.a(str, TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC, new Object[0]);
        ex0.a aVar = ex0.a.f52455a;
        if (aVar.b()) {
            this$0.i0(new ax0.c("checkoutEnd"));
        }
        this$0.H0().m(0);
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this$0.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        ke.i.H(galaxyPlaceOrderEngine.b().getPage(), "PlaceOrderRequestSuccess", PlaceOrderPageFlash.BIZ_CODE, this$0.L1(null));
        PageConfig pageConfigD = this$0.I().d();
        JSONObject priceLogInfo = pageConfigD != null ? pageConfigD.getPriceLogInfo() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "926449719")) {
            iSurgeon2.surgeon$dispatch("926449719", new Object[]{this$0, priceLogInfo});
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                if (priceLogInfo != null) {
                    JSONObject jSONObject = priceLogInfo.getJSONObject("placeOrderPriceInfo");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("summary");
                    JSONArray jSONArray3 = jSONObject.getJSONArray("summaryPriceInfo");
                    if (jSONArray2 != null && jSONArray2.size() > 0) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                        String summaryPrice = jSONObject2.getString("summaryAmount");
                        kotlin.jvm.internal.i.e(summaryPrice, "summaryPrice");
                        List listM2 = w.M(summaryPrice, new String[]{"!"}, 0, 6);
                        if (listM2.size() >= 3) {
                            obj = listM2.get(0);
                            try {
                                kotlin.text.j jVarFind$default = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), kotlin.text.t.p((String) listM2.get(2), ",", TrackImpl.PARAM_INTERNAL_SPM_SPLIT), 0, 2, null);
                                d13 = jVarFind$default != null ? Double.parseDouble(jVarFind$default.getValue()) : 0.0d;
                            } catch (Exception e12) {
                                TLog.loge("TrackHelper", "parse price error:" + e12);
                            }
                            jSONArray = jSONObject2.getJSONArray("productPrice");
                            if (jSONArray != null && jSONArray.size() > 0) {
                                for (Object obj2 : jSONArray) {
                                    if (obj2 instanceof String) {
                                        listM = w.M((CharSequence) obj2, new String[]{"!"}, 0, 6);
                                        if (!listM.isEmpty()) {
                                            arrayList.add(new TrackHelper.FirebaseItem((String) listM.get(0), ""));
                                        }
                                    }
                                }
                            }
                            TrackHelper.o((String) obj, d13, arrayList);
                        } else {
                            obj = "";
                        }
                        jSONArray = jSONObject2.getJSONArray("productPrice");
                        if (jSONArray != null) {
                            while (r0.hasNext()) {
                                if (obj2 instanceof String) {
                                    listM = w.M((CharSequence) obj2, new String[]{"!"}, 0, 6);
                                    if (!listM.isEmpty()) {
                                        arrayList.add(new TrackHelper.FirebaseItem((String) listM.get(0), ""));
                                    }
                                }
                            }
                        }
                        TrackHelper.o((String) obj, d13, arrayList);
                    } else if (jSONArray3 != null && jSONArray3.size() > 0) {
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(0);
                        String string = jSONObject3.getString("payCurrency");
                        kotlin.jvm.internal.i.e(string, "totalPriceInfo.getString(\"payCurrency\")");
                        try {
                            String string2 = jSONObject3.getString("finalPriceStr");
                            kotlin.jvm.internal.i.e(string2, "totalPriceInfo.getString(\"finalPriceStr\")");
                            try {
                                kotlin.text.j jVarFind$default2 = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), kotlin.text.t.p(string2, ",", TrackImpl.PARAM_INTERNAL_SPM_SPLIT), 0, 2, null);
                                d12 = jVarFind$default2 != null ? Double.parseDouble(jVarFind$default2.getValue()) : 0.0d;
                            } catch (Exception e13) {
                                TLog.loge("TrackHelper", "parse price error:" + e13);
                            }
                        } catch (Exception e14) {
                            TLog.loge("TrackHelper", "parse finalPriceStr error:" + e14);
                        }
                        JSONArray jSONArray4 = jSONObject3.getJSONArray("productPriceInfo");
                        if (jSONArray4 != null && jSONArray4.size() > 0) {
                            for (Object obj3 : jSONArray4) {
                                if (obj3 instanceof JSONObject) {
                                    arrayList.add(new TrackHelper.FirebaseItem(((JSONObject) obj3).getString("productId"), ""));
                                }
                            }
                        }
                        TrackHelper.o(string, d12, arrayList);
                    }
                }
            } catch (Exception e15) {
                TLog.loge(str, "trackFirebaseBeginCheckout error:" + e15);
            }
        }
        IAdcService iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("sourceType", "nnRefresh");
        kotlin.l lVar = kotlin.l.f58020a;
        iAdcService.postGlobalEvent("AEGlobalPlaceOrderSuccessEvent", jSONObjectA);
        EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", 100)));
        if (aVar.c()) {
            b.b.b("AECreateOrderEvent", 1607698, EventCenter.b());
        }
        return checkoutData;
    }

    public static void a1(GalaxyPlaceOrderMainViewModel this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42751611")) {
            iSurgeon.surgeon$dispatch("42751611", new Object[]{this$0});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.H0().m(0);
        }
    }

    public static uu1.o b1(GalaxyPlaceOrderMainViewModel$checkout$4 galaxyPlaceOrderMainViewModel$checkout$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1175074578") ? (uu1.o) iSurgeon.surgeon$dispatch("1175074578", new Object[]{galaxyPlaceOrderMainViewModel$checkout$4, obj}) : galaxyPlaceOrderMainViewModel$checkout$4.invoke(obj);
    }

    public static void c1(GalaxyPlaceOrderMainViewModel$streamRefresh$1 galaxyPlaceOrderMainViewModel$streamRefresh$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807592774")) {
            iSurgeon.surgeon$dispatch("-807592774", new Object[]{galaxyPlaceOrderMainViewModel$streamRefresh$1, obj});
        } else {
            galaxyPlaceOrderMainViewModel$streamRefresh$1.invoke(obj);
        }
    }

    public static Map d1(GalaxyPlaceOrderMainViewModel$checkout$3 tmp0, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757030482")) {
            return (Map) iSurgeon.surgeon$dispatch("-757030482", new Object[]{tmp0, obj});
        }
        kotlin.jvm.internal.i.f(tmp0, "$tmp0");
        return tmp0.invoke(obj);
    }

    public static void e1(GalaxyPlaceOrderMainViewModel$normalRefresh$1 galaxyPlaceOrderMainViewModel$normalRefresh$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293621131")) {
            iSurgeon.surgeon$dispatch("-293621131", new Object[]{galaxyPlaceOrderMainViewModel$normalRefresh$1, obj});
        } else {
            galaxyPlaceOrderMainViewModel$normalRefresh$1.invoke(obj);
        }
    }

    public static void f1(final uu1.m mVar, final bx0.c viewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252371725")) {
            iSurgeon.surgeon$dispatch("252371725", new Object[]{viewModel, mVar});
        } else {
            kotlin.jvm.internal.i.f(viewModel, "$viewModel");
            viewModel.X(new kv1.p<Boolean, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$collectData$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kv1.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Boolean bool, Map<String, ? extends Object> map) {
                    invoke(bool.booleanValue(), map);
                    return kotlin.l.f58020a;
                }

                public final void invoke(boolean z12, @Nullable Map<String, ? extends Object> map) {
                    Object obj;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1343543163")) {
                        iSurgeon2.surgeon$dispatch("-1343543163", new Object[]{this, Boolean.valueOf(z12), map});
                        return;
                    }
                    if (!z12) {
                        mVar.tryOnError(new GalaxyComponentInterceptException((map == null || (obj = map.get("errorCode")) == null) ? "COMP_INTERCEPT" : obj.toString(), viewModel, map));
                        return;
                    }
                    uu1.m<Map<String, Object>> mVar2 = mVar;
                    if (map == null) {
                        map = i0.e();
                    }
                    mVar2.onNext(map);
                }
            });
        }
    }

    public static void g1(GalaxyPlaceOrderMainViewModel$loadFillCardPage$2 galaxyPlaceOrderMainViewModel$loadFillCardPage$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725267848")) {
            iSurgeon.surgeon$dispatch("-1725267848", new Object[]{galaxyPlaceOrderMainViewModel$loadFillCardPage$2, obj});
        } else {
            galaxyPlaceOrderMainViewModel$loadFillCardPage$2.invoke(obj);
        }
    }

    public static void h1(GalaxyPlaceOrderMainViewModel this$0, x0 x0Var, FrameLayout frameLayout, JSONObject jSONObject, int i12, d5.c cVar) {
        ArrayList arrayList;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708277440")) {
            iSurgeon.surgeon$dispatch("-708277440", new Object[]{this$0, x0Var, frameLayout, jSONObject, Integer.valueOf(i12), cVar});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        Activity activityZ1 = this$0.Z1();
        if (activityZ1 == null || (arrayList = cVar.f50858a) == null || (aHETemplateItem = (AHETemplateItem) y.I(arrayList)) == null) {
            return;
        }
        f0<AHERootView> f0VarD = x0Var.d(activityZ1, frameLayout, aHETemplateItem);
        kotlin.jvm.internal.i.e(f0VarD, "engineRouter.createView(…vity, aheContainer, item)");
        AHERootView aHERootView = f0VarD.f7227a;
        if (aHERootView != null) {
            x0Var.r(activityZ1, jSONObject, aHERootView, AHEWidgetNode.AHEMeasureSpec.c(i12, UCCore.VERIFY_POLICY_QUICK), o6.d.e(), null);
            x0Var.h().F(aHERootView);
            frameLayout.addView(aHERootView);
        }
    }

    public static void i1(GalaxyPlaceOrderMainViewModel$streamRefresh$3 galaxyPlaceOrderMainViewModel$streamRefresh$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68426232")) {
            iSurgeon.surgeon$dispatch("68426232", new Object[]{galaxyPlaceOrderMainViewModel$streamRefresh$3, obj});
        } else {
            galaxyPlaceOrderMainViewModel$streamRefresh$3.invoke(obj);
        }
    }

    public static void j1(GalaxyPlaceOrderMainViewModel this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634312362")) {
            iSurgeon.surgeon$dispatch("-634312362", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        this$0.K = true;
        Map<String, String> mapL1 = this$0.L1(null);
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this$0.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        ke.i.B(galaxyPlaceOrderEngine.b(), false, mapL1);
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this$0.F;
        if (galaxyPlaceOrderEngine2 == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        ke.i.H(galaxyPlaceOrderEngine2.b().getPage(), "RenderSuccess", PlaceOrderPageFlash.BIZ_CODE, mapL1);
        fd0.b bVarA = fd0.a.f52770a.a();
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this$0.F;
        if (galaxyPlaceOrderEngine3 == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        bVarA.b(galaxyPlaceOrderEngine3.b().getPage());
        ex0.e eVar = ex0.e.f52465a;
        ComponentCallbacks2 componentCallbacks2Z1 = this$0.Z1();
        kotlin.jvm.internal.i.d(componentCallbacks2Z1, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
        String page = ((ke.e) componentCallbacks2Z1).getPage();
        kotlin.jvm.internal.i.e(page, "mAvt as PageTrack).page");
        eVar.f(page, true);
        WhiteScreenRecorder whiteScreenRecorder = this$0.f34539s;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_SUCCESS);
        }
    }

    public static void m1(GalaxyPlaceOrderMainViewModel$normalRefresh$2 galaxyPlaceOrderMainViewModel$normalRefresh$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144388372")) {
            iSurgeon.surgeon$dispatch("144388372", new Object[]{galaxyPlaceOrderMainViewModel$normalRefresh$2, obj});
        } else {
            galaxyPlaceOrderMainViewModel$normalRefresh$2.invoke(obj);
        }
    }

    public static uu1.o n1(GalaxyPlaceOrderMainViewModel$checkout$5 galaxyPlaceOrderMainViewModel$checkout$5, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1911974543") ? (uu1.o) iSurgeon.surgeon$dispatch("-1911974543", new Object[]{galaxyPlaceOrderMainViewModel$checkout$5, obj}) : galaxyPlaceOrderMainViewModel$checkout$5.invoke(obj);
    }

    public static final void o1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel) {
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570414365")) {
            iSurgeon.surgeon$dispatch("570414365", new Object[]{galaxyPlaceOrderMainViewModel});
            return;
        }
        galaxyPlaceOrderMainViewModel.J = null;
        Iterator<T> it = galaxyPlaceOrderMainViewModel.N1().iterator();
        while (it.hasNext()) {
            try {
                ((bx0.c) it.next()).X0();
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        galaxyPlaceOrderMainViewModel.N1().clear();
        e0<List<AHETemplateItem>> e0VarB1 = galaxyPlaceOrderMainViewModel.B1();
        EmptyList emptyList = EmptyList.INSTANCE;
        e0VarB1.m(emptyList);
        galaxyPlaceOrderMainViewModel.n().m(emptyList);
        galaxyPlaceOrderMainViewModel.L().m(emptyList);
        galaxyPlaceOrderMainViewModel.H().m(emptyList);
        galaxyPlaceOrderMainViewModel.I().m(null);
    }

    public static final boolean p1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel) {
        PODialogData dialogData;
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790786466")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-790786466", new Object[]{galaxyPlaceOrderMainViewModel})).booleanValue();
        }
        PageConfig pageConfigD = galaxyPlaceOrderMainViewModel.I().d();
        if (pageConfigD != null) {
            PageConfig.CODInfo codInfo = pageConfigD.getCodInfo();
            if ((codInfo != null ? kotlin.jvm.internal.i.a(codInfo.getNeedValidatePhone(), Boolean.TRUE) : false) || ((dialogData = pageConfigD.getDialogData()) != null && kotlin.jvm.internal.i.a(dialogData.getPopupIf(), "submit") && !kotlin.jvm.internal.i.a(pageConfigD.getLocalParams().get("CONTINUE_CHECKOUT_GREEN_LIGHT"), Boolean.TRUE))) {
                return true;
            }
        }
        return false;
    }

    public static final void q1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel, String str) {
        Map<String, String> mapI;
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608419438")) {
            iSurgeon.surgeon$dispatch("1608419438", new Object[]{galaxyPlaceOrderMainViewModel, str});
            return;
        }
        galaxyPlaceOrderMainViewModel.H0().m(0);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1142074733")) {
            mapI = (Map) iSurgeon2.surgeon$dispatch("1142074733", new Object[]{galaxyPlaceOrderMainViewModel});
        } else {
            PageConfig pageConfigD = galaxyPlaceOrderMainViewModel.I().d();
            String validateBeforeParams = pageConfigD != null ? pageConfigD.getValidateBeforeParams() : null;
            PageConfig pageConfigD2 = galaxyPlaceOrderMainViewModel.I().d();
            String validateBeforeMethodCode = pageConfigD2 != null ? pageConfigD2.getValidateBeforeMethodCode() : null;
            try {
                AEFrontPaymentEngine aEFrontPaymentEngine = galaxyPlaceOrderMainViewModel.I;
                if (aEFrontPaymentEngine == null) {
                    kotlin.jvm.internal.i.o("mFrontPaymentEngine");
                    throw null;
                }
                zw0.a.f75758d.a().g(aEFrontPaymentEngine.u());
                Result.m197constructorimpl(kotlin.l.f58020a);
                mapI = i0.i(new Pair("bindCardParams", validateBeforeParams), new Pair("paymentOption", validateBeforeMethodCode), new Pair("frontComponentDataJsonStr", validateBeforeParams), new Pair("paymentComponentData", validateBeforeParams), new Pair("lastAction", "placeorder"));
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        galaxyPlaceOrderMainViewModel.Q().m(mapI);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (java.lang.String.valueOf(r3 != null ? r3.get("errorCode") : null).equals("USER_NOT_AGREE_DIALOG") != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r1(com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel r12, java.lang.Throwable r13) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel.r1(com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel, java.lang.Throwable):void");
    }

    public static final void s1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel, PageConfig pageConfig) {
        PageConfig.Popup popup;
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061326266")) {
            iSurgeon.surgeon$dispatch("1061326266", new Object[]{galaxyPlaceOrderMainViewModel, pageConfig});
        } else {
            if (pageConfig == null || (popup = pageConfig.getPopup()) == null) {
                return;
            }
            galaxyPlaceOrderMainViewModel.M().m(popup);
        }
    }

    public static final Pair t1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel) {
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416050912")) {
            return (Pair) iSurgeon.surgeon$dispatch("1416050912", new Object[]{galaxyPlaceOrderMainViewModel});
        }
        for (bx0.c cVar : galaxyPlaceOrderMainViewModel.N1()) {
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            cVar.V(new kv1.p<Boolean, Object, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$validateFloorsSilently$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kv1.p
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ kotlin.l mo0invoke(Boolean bool, Object obj) {
                    invoke(bool.booleanValue(), obj);
                    return kotlin.l.f58020a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void invoke(boolean z12, @Nullable Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1542130534")) {
                        iSurgeon2.surgeon$dispatch("1542130534", new Object[]{this, Boolean.valueOf(z12), obj});
                        return;
                    }
                    ref$BooleanRef.element = z12;
                    ref$ObjectRef.element = obj != null ? obj.toString() : 0;
                }
            });
            if (!ref$BooleanRef.element) {
                return new Pair(Boolean.FALSE, ref$ObjectRef.element);
            }
        }
        return new Pair(Boolean.TRUE, null);
    }

    public static final void u1(GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel, t tVar) {
        String strD;
        galaxyPlaceOrderMainViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907190081")) {
            iSurgeon.surgeon$dispatch("907190081", new Object[]{galaxyPlaceOrderMainViewModel, tVar});
            return;
        }
        PageConfig pageConfigD = galaxyPlaceOrderMainViewModel.I().d();
        if ((pageConfigD != null && pageConfigD.isFillCardMode()) || (strD = tVar.d()) == null || w.E(strD)) {
            return;
        }
        zw0.a.f75758d.a().h(strD, galaxyPlaceOrderMainViewModel.C);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683555214")) {
            iSurgeon.surgeon$dispatch("-1683555214", new Object[]{this, aVar});
        }
    }

    public final View A1(List<? extends RightBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459240448")) {
            return (View) iSurgeon.surgeon$dispatch("-459240448", new Object[]{this, list});
        }
        View viewInflate = LayoutInflater.from(Z1()).inflate(2131558767, (ViewGroup) null, false);
        RightBean rightBean = (RightBean) y.J(0, list);
        RightBean rightBean2 = (RightBean) y.J(1, list);
        if (rightBean != null) {
            ((RemoteImageView) viewInflate.findViewById(2131363920)).load(rightBean.icon);
            TextView textView = (TextView) viewInflate.findViewById(2131366812);
            textView.setText(rightBean.text);
            try {
                String str = rightBean.color;
                if (str != null && str.length() != 0) {
                    textView.setTextColor(Color.parseColor(rightBean.color));
                }
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        if (rightBean2 != null) {
            ((RemoteImageView) viewInflate.findViewById(2131363921)).load(rightBean2.icon);
            TextView textView2 = (TextView) viewInflate.findViewById(2131366813);
            textView2.setText(rightBean2.text);
            try {
                String str2 = rightBean2.color;
                if (str2 != null && str2.length() != 0) {
                    textView2.setTextColor(Color.parseColor(rightBean2.color));
                }
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th3) {
                Result.m197constructorimpl(kotlin.g.a(th3));
            }
        }
        if (rightBean == null || rightBean2 == null) {
            viewInflate.findViewById(2131364538).setVisibility(8);
        }
        return viewInflate;
    }

    @NotNull
    public final e0<List<AHETemplateItem>> B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1359117775") ? (e0) iSurgeon.surgeon$dispatch("-1359117775", new Object[]{this}) : this.f34537q;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1463947350") ? (e0) iSurgeon.surgeon$dispatch("-1463947350", new Object[]{this}) : this.f34527g;
    }

    @NotNull
    public final e0<String> D1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1581116704") ? (e0) iSurgeon.surgeon$dispatch("1581116704", new Object[]{this}) : this.f34542v;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119846670") ? (e0) iSurgeon.surgeon$dispatch("-119846670", new Object[]{this}) : this.f34528h;
    }

    @NotNull
    public final e0<IAncItemModel> F1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-407042513") ? (e0) iSurgeon.surgeon$dispatch("-407042513", new Object[]{this}) : this.f34543w;
    }

    public final boolean G1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690368507") ? ((Boolean) iSurgeon.surgeon$dispatch("1690368507", new Object[]{this})).booleanValue() : this.f34540t;
    }

    @Override // cx0.h
    @NotNull
    public final e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255309462") ? (e0) iSurgeon.surgeon$dispatch("-1255309462", new Object[]{this}) : this.f34531k;
    }

    @NotNull
    public final e0<Boolean> H1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "214142360") ? (e0) iSurgeon.surgeon$dispatch("214142360", new Object[]{this}) : this.f34535o;
    }

    @Override // cx0.h
    @NotNull
    public final e0<PageConfig> I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-271021014") ? (e0) iSurgeon.surgeon$dispatch("-271021014", new Object[]{this}) : this.f34532l;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: I1, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1677947590") ? (e0) iSurgeon.surgeon$dispatch("1677947590", new Object[]{this}) : this.f34529i;
    }

    public final void J1(@NotNull GalaxyPlaceOrderEngine galaxyPlaceOrderEngine, @NotNull AEBasicActivity aEBasicActivity, @NotNull GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853284774")) {
            iSurgeon.surgeon$dispatch("-853284774", new Object[]{this, galaxyPlaceOrderEngine, aEBasicActivity, galaxyPlaceOrderRepositoryImpl});
            return;
        }
        this.F = galaxyPlaceOrderEngine;
        this.D = galaxyPlaceOrderRepositoryImpl;
        this.E = galaxyPlaceOrderEngine.d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "340814834")) {
            iSurgeon2.surgeon$dispatch("340814834", new Object[]{this, aEBasicActivity});
        } else {
            this.f34538r = aEBasicActivity;
        }
        Activity activityZ1 = Z1();
        AEBasicActivity aEBasicActivity2 = activityZ1 instanceof AEBasicActivity ? (AEBasicActivity) activityZ1 : null;
        this.f34539s = aEBasicActivity2 != null ? aEBasicActivity2.getWhiteScreenRecorder() : null;
        this.I = galaxyPlaceOrderEngine.e();
        e();
        this.H = ib0.a.c().i(this.A, 0L);
    }

    public final boolean K1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "500210977") ? ((Boolean) iSurgeon.surgeon$dispatch("500210977", new Object[]{this})).booleanValue() : this.L;
    }

    @NotNull
    public final Map<String, String> L1(@Nullable Map<String, String> map) {
        Map<? extends String, ? extends String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738362055")) {
            return (Map) iSurgeon.surgeon$dispatch("-1738362055", new Object[]{this, map});
        }
        Map<String, String> mapV2 = v2();
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        mapV2.putAll(ke.i.p(galaxyPlaceOrderEngine.b()));
        if (map != null) {
            mapV2.putAll(map);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2128647503")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("-2128647503", new Object[]{this, null, null});
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", Long.valueOf(System.currentTimeMillis()));
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.F;
            if (galaxyPlaceOrderEngine2 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            jSONObject.put("sessionId", galaxyPlaceOrderEngine2.b().getPageId());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("clientBizAttribute", jSONObject.toJSONString());
            linkedHashMap.put("serverBizAttribute", null);
            map2 = linkedHashMap;
        }
        mapV2.putAll(map2);
        return mapV2;
    }

    @Override // cx0.h
    @NotNull
    public final e0<PageConfig.Popup> M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "488408763") ? (e0) iSurgeon.surgeon$dispatch("488408763", new Object[]{this}) : this.f34536p;
    }

    public final void M1(final boolean z12) {
        uu1.r rVarA;
        int i12 = 1;
        int i13 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246203060")) {
            iSurgeon.surgeon$dispatch("246203060", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        Map<String, String> mapL1 = L1(null);
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        ke.i.h(galaxyPlaceOrderEngine.b().getPage(), "RenderStart", PlaceOrderPageFlash.BIZ_CODE, mapL1);
        if (z12) {
            H0().m(2);
        } else {
            H0().m(1);
        }
        WhiteScreenRecorder whiteScreenRecorder = this.f34539s;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_START);
        }
        io.reactivex.disposables.a aVar = this.E;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("mDisposable");
            throw null;
        }
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl = this.D;
        if (galaxyPlaceOrderRepositoryImpl == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        uu1.l<R> lVarB = galaxyPlaceOrderRepositoryImpl.A().b(this.G.h());
        if (MtopStreamUtil.f34599a.i()) {
            rVarA = ex0.f.a();
        } else {
            rVarA = wu1.a.f72510a;
            ar1.e.b(rVarA);
        }
        aVar.b(lVarB.g(rVarA).i(new com.alibaba.aliexpress.android.search.activate.nav.activate.g(new kv1.l<t, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$normalRefresh$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(t tVar) {
                invoke2(tVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(t tVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "465059514")) {
                    iSurgeon2.surgeon$dispatch("465059514", new Object[]{this, tVar});
                    return;
                }
                com.aliexpress.service.utils.l.a(this.this$0.B, AHEAePaymentPageRefreshEventHandler.AHE_EVENT_REFRESH, new Object[0]);
                IProcedure activityProcedure = ProcedureManagerProxy.PROXY.getActivityProcedure(this.this$0.Z1());
                PageConfig pageConfigC = tVar.c();
                activityProcedure.addProperty(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, pageConfigC != null ? pageConfigC.getTraceID() : null);
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.this$0.F;
                if (galaxyPlaceOrderEngine2 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                Map<String, Object> mapC = galaxyPlaceOrderEngine2.c();
                PageConfig pageConfigC2 = tVar.c();
                mapC.put("renderTraceId", pageConfigC2 != null ? pageConfigC2.getTraceID() : null);
                gd0.e.f53606a.a().q(PlaceOrderPageFlash.BIZ_CODE);
                ex0.e eVar = ex0.e.f52465a;
                ComponentCallbacks2 componentCallbacks2Z1 = this.this$0.Z1();
                kotlin.jvm.internal.i.d(componentCallbacks2Z1, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
                String page = ((ke.e) componentCallbacks2Z1).getPage();
                kotlin.jvm.internal.i.e(page, "mAvt as PageTrack).page");
                eVar.c(page);
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                galaxyPlaceOrderMainViewModel.K = true;
                if (z12) {
                    galaxyPlaceOrderMainViewModel.V1();
                }
                this.this$0.H0().m(4);
                this.this$0.S1(tVar);
                GalaxyPlaceOrderMainViewModel.u1(this.this$0, tVar);
                Map<String, String> mapL2 = this.this$0.L1(null);
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.this$0.F;
                if (galaxyPlaceOrderEngine3 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                ke.i.B(galaxyPlaceOrderEngine3.b(), false, mapL2);
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.this$0.F;
                if (galaxyPlaceOrderEngine4 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                ke.i.H(galaxyPlaceOrderEngine4.b().getPage(), "RenderSuccess", PlaceOrderPageFlash.BIZ_CODE, mapL2);
                fd0.b bVarA = fd0.a.f52770a.a();
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine5 = this.this$0.F;
                if (galaxyPlaceOrderEngine5 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                bVarA.b(galaxyPlaceOrderEngine5.b().getPage());
                ComponentCallbacks2 componentCallbacks2Z2 = this.this$0.Z1();
                kotlin.jvm.internal.i.d(componentCallbacks2Z2, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
                String page2 = ((ke.e) componentCallbacks2Z2).getPage();
                kotlin.jvm.internal.i.e(page2, "mAvt as PageTrack).page");
                eVar.f(page2, true);
                HashMap map = new HashMap();
                map.put("networkCost", Double.valueOf(eVar.b()));
                ke.i.k("Page_PlaceOrder", null, map);
                WhiteScreenRecorder whiteScreenRecorder2 = this.this$0.f34539s;
                if (whiteScreenRecorder2 != null) {
                    whiteScreenRecorder2.i(WhiteScreenRecorder.RequestStage.STAGE_SUCCESS);
                }
            }
        }, i12), new com.alibaba.global.verifysdk.sms.j(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$normalRefresh$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                invoke2(th2);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1455285803")) {
                    iSurgeon2.surgeon$dispatch("-1455285803", new Object[]{this, it});
                    return;
                }
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                galaxyPlaceOrderMainViewModel.K = true;
                if (z12) {
                    GalaxyPlaceOrderMainViewModel.o1(galaxyPlaceOrderMainViewModel);
                    this.this$0.H0().m(5);
                } else {
                    galaxyPlaceOrderMainViewModel.H0().m(5);
                }
                if (it instanceof LimitException) {
                    this.this$0.w1().j(((LimitException) it).getDialogData());
                } else {
                    AEApp aEApp = com.aidc.immortal.a.f8351a;
                    String message = it.getMessage();
                    if (message == null) {
                        message = com.aidc.immortal.a.f8351a.getString(R.string.system_unknown_error);
                    }
                    ToastUtil.b(aEApp, 0, message);
                }
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.this$0.F;
                if (galaxyPlaceOrderEngine2 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                String page = galaxyPlaceOrderEngine2.b().getPage();
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel2 = this.this$0;
                com.aliexpress.module.placeorder.engine.data.a.C0308a c0308a = com.aliexpress.module.placeorder.engine.data.a.f34507a;
                kotlin.jvm.internal.i.e(it, "it");
                ke.i.H(page, "RenderFailure", PlaceOrderPageFlash.BIZ_CODE, galaxyPlaceOrderMainViewModel2.d2(i0.k(new Pair("errorCode", c0308a.b(it)), new Pair("errorMessage", it.getMessage()))));
                ex0.e eVar = ex0.e.f52465a;
                ComponentCallbacks2 componentCallbacks2Z1 = this.this$0.Z1();
                kotlin.jvm.internal.i.d(componentCallbacks2Z1, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
                String page2 = ((ke.e) componentCallbacks2Z1).getPage();
                kotlin.jvm.internal.i.e(page2, "mAvt as PageTrack).page");
                eVar.f(page2, false);
                WhiteScreenRecorder whiteScreenRecorder2 = this.this$0.f34539s;
                if (whiteScreenRecorder2 != null) {
                    whiteScreenRecorder2.i(WhiteScreenRecorder.RequestStage.STAGE_FAILED);
                }
                WhiteScreenRecorder whiteScreenRecorder3 = this.this$0.f34539s;
                if (whiteScreenRecorder3 != null) {
                    whiteScreenRecorder3.h(-200, c0308a.b(it));
                }
            }
        }, i13), Functions.f56072c));
    }

    @Override // cx0.h
    @NotNull
    public final List<bx0.c> N1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "233646650") ? (List) iSurgeon.surgeon$dispatch("233646650", new Object[]{this}) : this.f34546z;
    }

    @Override // cx0.h
    public final boolean O1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1257590136") ? ((Boolean) iSurgeon.surgeon$dispatch("-1257590136", new Object[]{this})).booleanValue() : this.f34541u;
    }

    @Override // cx0.h
    public final void P(@NotNull com.aliexpress.module.placeorder.biz.ui.s sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274504379")) {
            iSurgeon.surgeon$dispatch("-274504379", new Object[]{this, sVar});
        } else {
            this.G = sVar;
        }
    }

    @Override // cx0.h
    public final void P1(@NotNull Map<String, String> map) {
        int i12 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251914807")) {
            iSurgeon.surgeon$dispatch("-251914807", new Object[]{this, map});
            return;
        }
        String str = map.get("frontComponentDataJsonStr");
        if (str == null && (str = map.get("bindCardParams")) == null) {
            str = "";
        }
        String str2 = map.get("paymentOption");
        String str3 = str2 != null ? str2 : "";
        PageConfig pageConfigD = I().d();
        if (pageConfigD != null) {
            pageConfigD.setValidateBeforeParams(str);
        }
        PageConfig pageConfigD2 = I().d();
        if (pageConfigD2 != null) {
            pageConfigD2.setValidateBeforeMethodCode(str3);
        }
        this.O = map;
        try {
            Map<String, Map<String, Object>> mapC = zw0.a.f75758d.a().c();
            if (mapC != null) {
                AEFrontPaymentEngine aEFrontPaymentEngine = this.I;
                if (aEFrontPaymentEngine == null) {
                    kotlin.jvm.internal.i.o("mFrontPaymentEngine");
                    throw null;
                }
                aEFrontPaymentEngine.J(mapC);
            }
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        bx0.c cVarY1 = y1();
        if (cVarY1 == null) {
            H0().m(5);
            return;
        }
        Pair pair = new Pair("frontComponentDataJsonStr", str);
        String str4 = map.get("bindCardParams");
        if (str4 != null) {
            str = str4;
        }
        Map<String, ? extends Object> mapI = i0.i(pair, new Pair("paymentComponentData", str), new Pair("paymentOption", str3), new Pair("additionalParams", null), new Pair("extraParam", null));
        H0().m(2);
        io.reactivex.disposables.a aVar = this.E;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("mDisposable");
            throw null;
        }
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl = this.D;
        if (galaxyPlaceOrderRepositoryImpl == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        uu1.l<t> lVarY = galaxyPlaceOrderRepositoryImpl.y(cVarY1, mapI);
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        aVar.b(lVarY.g(rVar).i(new com.alibaba.global.verifysdk.sms.n(new kv1.l<t, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(t tVar) {
                invoke2(tVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(t data) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "959524013")) {
                    iSurgeon2.surgeon$dispatch("959524013", new Object[]{this, data});
                    return;
                }
                this.this$0.H0().m(0);
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                galaxyPlaceOrderMainViewModel.N = true;
                kotlin.jvm.internal.i.e(data, "data");
                galaxyPlaceOrderMainViewModel.S1(data);
            }
        }, i12), new com.aliexpress.module.launcher.biz.task.c(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$handleFillCardPageReturn$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th3) {
                invoke2(th3);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-211106296")) {
                    iSurgeon2.surgeon$dispatch("-211106296", new Object[]{this, it});
                    return;
                }
                this.this$0.H0().m(0);
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                galaxyPlaceOrderMainViewModel.N = false;
                galaxyPlaceOrderMainViewModel.getClass();
                GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel2 = this.this$0;
                kotlin.jvm.internal.i.e(it, "it");
                GalaxyPlaceOrderMainViewModel.r1(galaxyPlaceOrderMainViewModel2, it);
            }
        }), Functions.f56072c));
    }

    @Override // cx0.h
    @NotNull
    public final e0<Map<String, String>> Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197412934") ? (e0) iSurgeon.surgeon$dispatch("197412934", new Object[]{this}) : this.f34544x;
    }

    public final void Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239565466")) {
            iSurgeon.surgeon$dispatch("-239565466", new Object[]{this});
            return;
        }
        Iterator<T> it = N1().iterator();
        while (it.hasNext()) {
            try {
                ((bx0.c) it.next()).X0();
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "340814834")) {
            iSurgeon2.surgeon$dispatch("340814834", new Object[]{this, null});
        } else {
            this.f34538r = null;
        }
        AEFrontPaymentEngine aEFrontPaymentEngine = this.I;
        if (aEFrontPaymentEngine != null) {
            aEFrontPaymentEngine.E();
        } else {
            kotlin.jvm.internal.i.o("mFrontPaymentEngine");
            throw null;
        }
    }

    @Override // cx0.h
    @NotNull
    public final e0<Boolean> R0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-970340221") ? (e0) iSurgeon.surgeon$dispatch("-970340221", new Object[]{this}) : this.f34545y;
    }

    public final void R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448136435")) {
            iSurgeon.surgeon$dispatch("1448136435", new Object[]{this});
            return;
        }
        t tVar = this.J;
        if (tVar != null) {
            S1(tVar);
        }
    }

    public final void S1(t tVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36307443")) {
            iSurgeon.surgeon$dispatch("36307443", new Object[]{this, tVar});
            return;
        }
        this.J = tVar;
        ex0.d dVar = ex0.d.f52462a;
        JSONObject jSONObjectA = dVar.a();
        PageConfig pageConfigC = tVar.c();
        dVar.c(dVar.b(jSONObjectA, pageConfigC != null ? pageConfigC.getGlobal_price_local_config() : null));
        Iterator<T> it = N1().iterator();
        while (it.hasNext()) {
            try {
                ((bx0.c) it.next()).X0();
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        N1().clear();
        List<jt.b> listB = tVar.b().b();
        List<bx0.c> listN1 = N1();
        List<jt.b> list = listB;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof bx0.c) {
                arrayList.add(obj);
            }
        }
        listN1.addAll(arrayList);
        for (jt.b bVar : list) {
            if (bVar instanceof bx0.c) {
                bx0.c cVar = (bx0.c) bVar;
                cVar.e1(tVar.c());
                cVar.f1(H0().d());
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
                if (galaxyPlaceOrderEngine == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                cVar.d1(galaxyPlaceOrderEngine);
                bx0.c cVar2 = (bx0.c) y.Q(N1());
                cVar.a1(cVar2 != null ? cVar2.getFloorName() : null);
                cVar.setDispatchHandler(this);
                cVar.Y0();
            }
        }
        B1().m(tVar.a());
        e0<List<IAncItemModel>> e0VarN = n();
        List<jt.b> listE = tVar.b().e();
        kotlin.jvm.internal.i.d(listE, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.module.placeorder.engine.component.galaxy.POBridgeGalaxyFloorViewModel>");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listE) {
            bx0.b bVar2 = (bx0.b) obj2;
            bx0.c cVar3 = bVar2 instanceof bx0.c ? (bx0.c) bVar2 : null;
            if (cVar3 == null || !cVar3.W0()) {
                arrayList2.add(obj2);
            }
        }
        e0VarN.m(arrayList2);
        e0<List<IAncItemModel>> e0VarL = L();
        List<jt.b> listC = tVar.b().c();
        kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.module.placeorder.engine.component.galaxy.POBridgeGalaxyFloorViewModel>");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listC) {
            bx0.b bVar3 = (bx0.b) obj3;
            bx0.c cVar4 = bVar3 instanceof bx0.c ? (bx0.c) bVar3 : null;
            if (cVar4 == null || !cVar4.W0()) {
                arrayList3.add(obj3);
            }
        }
        e0VarL.m(arrayList3);
        e0<List<IAncItemModel>> e0VarH = H();
        List<jt.b> listD = tVar.b().d();
        kotlin.jvm.internal.i.d(listD, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.module.placeorder.engine.component.galaxy.POBridgeGalaxyFloorViewModel>");
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listD) {
            bx0.b bVar4 = (bx0.b) obj4;
            bx0.c cVar5 = bVar4 instanceof bx0.c ? (bx0.c) bVar4 : null;
            if (cVar5 == null || !cVar5.W0()) {
                arrayList4.add(obj4);
            }
        }
        e0VarH.m(arrayList4);
        PageConfig pageConfigC2 = tVar.c();
        if (pageConfigC2 != null) {
            pageConfigC2.setAsyncCacheId(this.C);
        }
        I().m(tVar.c());
    }

    @Override // cx0.h
    @NotNull
    public final e0<PODialogData> T1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430909450") ? (e0) iSurgeon.surgeon$dispatch("430909450", new Object[]{this}) : this.f34534n;
    }

    public final void U1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95421383")) {
            iSurgeon.surgeon$dispatch("95421383", new Object[]{this});
        } else {
            this.Q = true;
        }
    }

    public final void V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982585412")) {
            iSurgeon.surgeon$dispatch("982585412", new Object[]{this, Boolean.TRUE});
        } else {
            this.f34541u = true;
        }
    }

    public final void W1(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57780785")) {
            iSurgeon.surgeon$dispatch("57780785", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f34540t = z12;
        }
    }

    public final void X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776498749")) {
            iSurgeon.surgeon$dispatch("776498749", new Object[]{this, Boolean.TRUE});
        } else {
            this.L = true;
        }
    }

    public final void Y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947332285")) {
            iSurgeon.surgeon$dispatch("1947332285", new Object[]{this, Boolean.FALSE});
        } else {
            this.M = false;
        }
    }

    @Override // cx0.h
    @Nullable
    public final Activity Z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345679100") ? (Activity) iSurgeon.surgeon$dispatch("1345679100", new Object[]{this}) : this.f34538r;
    }

    public final boolean a2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615692380")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-615692380", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424139443") ? (LiveData) iSurgeon.surgeon$dispatch("-424139443", new Object[]{this}) : this.f34522b;
    }

    @Override // cx0.h
    public final boolean b2() {
        t tVar;
        PageConfig pageConfigC;
        Integer streamEnd;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089352503")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1089352503", new Object[]{this})).booleanValue();
        }
        return !G1() || ((this.K || !((tVar = this.J) == null || (pageConfigC = tVar.c()) == null || (streamEnd = pageConfigC.getStreamEnd()) == null || streamEnd.intValue() != 1)) && !this.M);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<com.alibaba.arch.h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19962810") ? (LiveData) iSurgeon.surgeon$dispatch("-19962810", new Object[]{this}) : this.f34523c;
    }

    public final void c2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875181117")) {
            iSurgeon.surgeon$dispatch("1875181117", new Object[]{this});
        } else {
            this.H = System.currentTimeMillis();
            ib0.a.c().x(this.A, this.H);
        }
    }

    @NotNull
    public final Map<String, String> d2(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-918244918")) {
            return (Map) iSurgeon.surgeon$dispatch("-918244918", new Object[]{this, map});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
            if (galaxyPlaceOrderEngine == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            linkedHashMap.put("contextID", galaxyPlaceOrderEngine.b().getPageId());
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.F;
            if (galaxyPlaceOrderEngine2 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj = galaxyPlaceOrderEngine2.c().get("renderTraceId");
            linkedHashMap.put("renderTraceId", obj != null ? obj.toString() : null);
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.F;
            if (galaxyPlaceOrderEngine3 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj2 = galaxyPlaceOrderEngine3.c().get("asyncTraceId");
            linkedHashMap.put("asyncTraceId", obj2 != null ? obj2.toString() : null);
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.F;
            if (galaxyPlaceOrderEngine4 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj3 = galaxyPlaceOrderEngine4.c().get("submitTraceId");
            linkedHashMap.put("submitTraceId   ", obj3 != null ? obj3.toString() : null);
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine5 = this.F;
            if (galaxyPlaceOrderEngine5 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj4 = galaxyPlaceOrderEngine5.c().get("orderIds");
            linkedHashMap.put("orderIds", obj4 != null ? obj4.toString() : null);
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine6 = this.F;
            if (galaxyPlaceOrderEngine6 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj5 = galaxyPlaceOrderEngine6.c().get("saasRegion");
            linkedHashMap.put("saasRegion", obj5 != null ? obj5.toString() : null);
            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine7 = this.F;
            if (galaxyPlaceOrderEngine7 == null) {
                kotlin.jvm.internal.i.o("mOpenContext");
                throw null;
            }
            Object obj6 = galaxyPlaceOrderEngine7.c().get("siteType");
            linkedHashMap.put("siteType", obj6 != null ? obj6.toString() : null);
            if (map != null) {
                linkedHashMap.putAll(map);
            } else {
                map = null;
            }
            Result.m197constructorimpl(map);
            return linkedHashMap;
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
            return linkedHashMap;
        }
    }

    @Override // eg0.e
    public final boolean dispatch(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762288604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("762288604", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        return handleEvent(event);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0246  */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$streamRefresh$2, kotlin.jvm.internal.Lambda] */
    @Override // cx0.h
    public final void e() {
        boolean z12;
        uu1.r rVarA;
        String strL;
        String str;
        Intent intent;
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        int i12;
        String stringExtra;
        Intent intent2;
        Map<String, Object> mapC;
        Object obj;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173314841")) {
            iSurgeon.surgeon$dispatch("173314841", new Object[]{this});
            return;
        }
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl = this.D;
        if (galaxyPlaceOrderRepositoryImpl == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        RenderRequestParam renderRequestParamD = galaxyPlaceOrderRepositoryImpl.d();
        if (!kotlin.jvm.internal.i.a(renderRequestParamD != null ? renderRequestParamD.b() : null, "fillCardPage")) {
            GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl2 = this.D;
            if (galaxyPlaceOrderRepositoryImpl2 == null) {
                kotlin.jvm.internal.i.o("mRepository");
                throw null;
            }
            RenderRequestParam renderRequestParamD2 = galaxyPlaceOrderRepositoryImpl2.d();
            if (!(renderRequestParamD2 != null ? kotlin.jvm.internal.i.a(renderRequestParamD2.f(), Boolean.TRUE) : false)) {
                GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl3 = this.D;
                if (galaxyPlaceOrderRepositoryImpl3 == null) {
                    kotlin.jvm.internal.i.o("mRepository");
                    throw null;
                }
                RenderRequestParam renderRequestParamD3 = galaxyPlaceOrderRepositoryImpl3.d();
                if (renderRequestParamD3 == null || (strL = renderRequestParamD3.l()) == null) {
                    z12 = false;
                } else {
                    if (strL.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (!z12) {
                    if (!G1()) {
                        M1(false);
                        return;
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-275686535")) {
                        iSurgeon2.surgeon$dispatch("-275686535", new Object[]{this});
                        return;
                    }
                    Map<String, String> mapL1 = L1(null);
                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
                    if (galaxyPlaceOrderEngine == null) {
                        kotlin.jvm.internal.i.o("mOpenContext");
                        throw null;
                    }
                    ke.i.h(galaxyPlaceOrderEngine.b().getPage(), "RenderStreamRStart", PlaceOrderPageFlash.BIZ_CODE, mapL1);
                    final Ref$LongRef ref$LongRef = new Ref$LongRef();
                    ref$LongRef.element = System.currentTimeMillis();
                    H0().m(1);
                    WhiteScreenRecorder whiteScreenRecorder = this.f34539s;
                    if (whiteScreenRecorder != null) {
                        whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_START);
                    }
                    io.reactivex.disposables.a aVar = this.E;
                    if (aVar == null) {
                        kotlin.jvm.internal.i.o("mDisposable");
                        throw null;
                    }
                    GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl4 = this.D;
                    if (galaxyPlaceOrderRepositoryImpl4 == null) {
                        kotlin.jvm.internal.i.o("mRepository");
                        throw null;
                    }
                    uu1.l<t> lVarB = galaxyPlaceOrderRepositoryImpl4.B();
                    if (MtopStreamUtil.f34599a.i()) {
                        rVarA = ex0.f.a();
                    } else {
                        rVarA = wu1.a.f72510a;
                        ar1.e.b(rVarA);
                    }
                    aVar.b(new io.reactivex.internal.operators.observable.h(lVarB.g(rVarA).b(this.G.h()), new com.alibaba.global.payment.ui.widgets.a(new kv1.l<io.reactivex.disposables.b, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$streamRefresh$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ kotlin.l invoke(io.reactivex.disposables.b bVar) {
                            invoke2(bVar);
                            return kotlin.l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(io.reactivex.disposables.b bVar) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1804543314")) {
                                iSurgeon3.surgeon$dispatch("1804543314", new Object[]{this, bVar});
                            } else {
                                ref$LongRef.element = System.currentTimeMillis();
                            }
                        }
                    })).i(new b(new kv1.l<t, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$streamRefresh$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ kotlin.l invoke(t tVar) {
                            invoke2(tVar);
                            return kotlin.l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(t tVar) {
                            String string;
                            Integer streamEnd;
                            boolean z13 = false;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1726415426")) {
                                iSurgeon3.surgeon$dispatch("1726415426", new Object[]{this, tVar});
                                return;
                            }
                            com.aliexpress.service.utils.l.a(this.this$0.B, AHEAePaymentPageRefreshEventHandler.AHE_EVENT_REFRESH, new Object[0]);
                            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.this$0.F;
                            if (galaxyPlaceOrderEngine2 == null) {
                                kotlin.jvm.internal.i.o("mOpenContext");
                                throw null;
                            }
                            Map<String, Object> mapC2 = galaxyPlaceOrderEngine2.c();
                            PageConfig pageConfigC = tVar.c();
                            mapC2.put("renderTraceId", pageConfigC != null ? pageConfigC.getTraceID() : null);
                            IProcedure activityProcedure = ProcedureManagerProxy.PROXY.getActivityProcedure(this.this$0.Z1());
                            PageConfig pageConfigC2 = tVar.c();
                            activityProcedure.addProperty(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, pageConfigC2 != null ? pageConfigC2.getTraceID() : null).addProperty("responseAsync", Boolean.valueOf(MtopStreamUtil.f34599a.h()));
                            gd0.e.f53606a.a().q(PlaceOrderPageFlash.BIZ_CODE);
                            GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                            PageConfig pageConfigC3 = tVar.c();
                            if (pageConfigC3 != null && (streamEnd = pageConfigC3.getStreamEnd()) != null && 1 == streamEnd.intValue()) {
                                z13 = true;
                            }
                            galaxyPlaceOrderMainViewModel.K = z13;
                            PageConfig pageConfigC4 = tVar.c();
                            if ((pageConfigC4 != null ? pageConfigC4.getStreamSequence() : null) == null) {
                                PageConfig pageConfigC5 = tVar.c();
                                if ((pageConfigC5 != null ? pageConfigC5.getStreamEnd() : null) == null) {
                                    this.this$0.K = true;
                                }
                            }
                            PageConfig pageConfigC6 = tVar.c();
                            Integer streamSequence = pageConfigC6 != null ? pageConfigC6.getStreamSequence() : null;
                            Map<String, String> mapL2 = this.this$0.L1(null);
                            if (streamSequence == null || (string = streamSequence.toString()) == null) {
                                string = "0";
                            }
                            mapL2.put("streamSequence", string);
                            mapL2.put("streamEnd", String.valueOf(this.this$0.K));
                            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.this$0.F;
                            if (galaxyPlaceOrderEngine3 == null) {
                                kotlin.jvm.internal.i.o("mOpenContext");
                                throw null;
                            }
                            ke.i.H(galaxyPlaceOrderEngine3.b().getPage(), "StreamReceive", PlaceOrderPageFlash.BIZ_CODE, mapL2);
                            ex0.e eVar = ex0.e.f52465a;
                            ComponentCallbacks2 componentCallbacks2Z1 = this.this$0.Z1();
                            kotlin.jvm.internal.i.d(componentCallbacks2Z1, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
                            String page = ((ke.e) componentCallbacks2Z1).getPage();
                            kotlin.jvm.internal.i.e(page, "mAvt as PageTrack).page");
                            eVar.c(page);
                            this.this$0.H0().m(4);
                            this.this$0.S1(tVar);
                            GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel2 = this.this$0;
                            if (galaxyPlaceOrderMainViewModel2.K) {
                                GalaxyPlaceOrderMainViewModel.u1(galaxyPlaceOrderMainViewModel2, tVar);
                            }
                            HashMap map = new HashMap();
                            map.put("networkCost", Double.valueOf(eVar.b()));
                            ke.i.k("Page_PlaceOrder", null, map);
                        }
                    }, i13), new androidx.credentials.playservices.e(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$streamRefresh$3
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) throws Throwable {
                            invoke2(th2);
                            return kotlin.l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable it) throws Throwable {
                            Throwable th2;
                            String string;
                            PageConfig pageConfigC;
                            Integer streamSequence;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "30688093")) {
                                iSurgeon3.surgeon$dispatch("30688093", new Object[]{this, it});
                                return;
                            }
                            com.aliexpress.module.placeorder.engine.data.a.C0308a c0308a = com.aliexpress.module.placeorder.engine.data.a.f34507a;
                            kotlin.jvm.internal.i.e(it, "it");
                            String strB = c0308a.b(it);
                            if (this.this$0.b2()) {
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.this$0.F;
                                if (galaxyPlaceOrderEngine2 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                th2 = null;
                                ke.i.H(galaxyPlaceOrderEngine2.b().getPage(), "RenderOKButDiffError", PlaceOrderPageFlash.BIZ_CODE, this.this$0.d2(i0.k(new Pair("errorCode", strB), new Pair("errorMessage", it.getMessage()))));
                            } else {
                                th2 = null;
                                if (it instanceof LimitException) {
                                    this.this$0.H0().m(5);
                                    this.this$0.w1().j(((LimitException) it).getDialogData());
                                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.this$0.F;
                                    if (galaxyPlaceOrderEngine3 == null) {
                                        kotlin.jvm.internal.i.o("mOpenContext");
                                        throw null;
                                    }
                                    ke.i.H(galaxyPlaceOrderEngine3.b().getPage(), "RenderFailure", PlaceOrderPageFlash.BIZ_CODE, this.this$0.d2(i0.k(new Pair("errorCode", strB), new Pair("errorMessage", it.getMessage()))));
                                } else if (MtopStreamUtil.f34599a.k() || c0308a.a(strB)) {
                                    this.this$0.M1(true);
                                } else {
                                    GalaxyPlaceOrderMainViewModel.o1(this.this$0);
                                    this.this$0.H0().m(5);
                                    AEApp aEApp = com.aidc.immortal.a.f8351a;
                                    String message = it.getMessage();
                                    if (message == null) {
                                        message = com.aidc.immortal.a.f8351a.getString(R.string.system_unknown_error);
                                    }
                                    ToastUtil.b(aEApp, 0, message);
                                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.this$0.F;
                                    if (galaxyPlaceOrderEngine4 == null) {
                                        kotlin.jvm.internal.i.o("mOpenContext");
                                        throw null;
                                    }
                                    ke.i.H(galaxyPlaceOrderEngine4.b().getPage(), "RenderFailure", PlaceOrderPageFlash.BIZ_CODE, this.this$0.d2(i0.k(new Pair("errorCode", strB), new Pair("errorMessage", it.getMessage()))));
                                }
                            }
                            GalaxyPlaceOrderEngine galaxyPlaceOrderEngine5 = this.this$0.F;
                            if (galaxyPlaceOrderEngine5 == null) {
                                kotlin.jvm.internal.i.o("mOpenContext");
                                throw th2;
                            }
                            String page = galaxyPlaceOrderEngine5.b().getPage();
                            GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                            Pair pair = new Pair("errorCode", strB);
                            Pair pair2 = new Pair("errorMessage", it.getMessage());
                            t tVar = this.this$0.J;
                            if (tVar == null || (pageConfigC = tVar.c()) == null || (streamSequence = pageConfigC.getStreamSequence()) == null || (string = streamSequence.toString()) == null) {
                                string = "0";
                            }
                            ke.i.H(page, "StreamFailed", PlaceOrderPageFlash.BIZ_CODE, galaxyPlaceOrderMainViewModel.d2(i0.k(pair, pair2, new Pair("streamSequenceBefore", string))));
                            ex0.e eVar = ex0.e.f52465a;
                            ComponentCallbacks2 componentCallbacks2Z1 = this.this$0.Z1();
                            kotlin.jvm.internal.i.d(componentCallbacks2Z1, "null cannot be cast to non-null type com.alibaba.aliexpress.masonry.track.PageTrack");
                            String page2 = ((ke.e) componentCallbacks2Z1).getPage();
                            kotlin.jvm.internal.i.e(page2, "mAvt as PageTrack).page");
                            eVar.f(page2, false);
                            WhiteScreenRecorder whiteScreenRecorder2 = this.this$0.f34539s;
                            if (whiteScreenRecorder2 != null) {
                                whiteScreenRecorder2.i(WhiteScreenRecorder.RequestStage.STAGE_FAILED);
                            }
                            WhiteScreenRecorder whiteScreenRecorder3 = this.this$0.f34539s;
                            if (whiteScreenRecorder3 != null) {
                                whiteScreenRecorder3.h(-200, c0308a.b(it));
                            }
                        }
                    }), new yu1.a() { // from class: com.aliexpress.module.placeorder.engine.galaxy.c
                        @Override // yu1.a
                        public final void run() {
                            GalaxyPlaceOrderMainViewModel.j1(this.f34557a);
                        }
                    }));
                    return;
                }
            }
            M1(false);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-891699058")) {
            iSurgeon3.surgeon$dispatch("-891699058", new Object[]{this});
            return;
        }
        final zw0.a aVarA = zw0.a.f75758d.a();
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl5 = this.D;
        if (galaxyPlaceOrderRepositoryImpl5 == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        RenderRequestParam renderRequestParamD4 = galaxyPlaceOrderRepositoryImpl5.d();
        if (renderRequestParamD4 == null || (mapC = renderRequestParamD4.c()) == null || (obj = mapC.get("asyncCacheId")) == null || (stringExtra = obj.toString()) == null) {
            Activity activityZ1 = Z1();
            if (activityZ1 == null || (intent = activityZ1.getIntent()) == null) {
                str = null;
            } else {
                String stringExtra2 = intent.getStringExtra("asyncCacheId");
                str = stringExtra2;
            }
        } else {
            str = stringExtra2;
        }
        if (str == null || str.length() == 0) {
            H0().m(5);
            return;
        }
        this.K = true;
        String strD = aVarA.d(str);
        if (strD == null || strD.length() == 0) {
            H0().m(5);
            return;
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(JSON.parseObject(strD));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM197constructorimpl;
        if (jSONObject != null) {
            try {
                Object javaObject = JSON.toJavaObject(jSONObject.getJSONObject(ProtocolConst.KEY_GLOBAL), PageConfig.class);
                ((PageConfig) javaObject).setOriginal(jSONObject.getJSONObject(ProtocolConst.KEY_GLOBAL));
                objM197constructorimpl2 = Result.m197constructorimpl((PageConfig) javaObject);
            } catch (Throwable th3) {
                objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                objM197constructorimpl2 = null;
            }
            PageConfig pageConfig = (PageConfig) objM197constructorimpl2;
            GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl6 = this.D;
            if (galaxyPlaceOrderRepositoryImpl6 == null) {
                kotlin.jvm.internal.i.o("mRepository");
                throw null;
            }
            i12 = 2;
            t tVar = new t(galaxyPlaceOrderRepositoryImpl6.e().b(jSONObject, "FillCardCache"), pageConfig);
            if (pageConfig != null) {
                pageConfig.setFillCardMode(true);
            }
            if (pageConfig != null) {
                pageConfig.setCheckoutMode("fillCardPage");
            }
            H0().m(4);
            S1(tVar);
        } else {
            i12 = 2;
        }
        String strE = aVarA.e(str);
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl7 = this.D;
        if (galaxyPlaceOrderRepositoryImpl7 == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        RenderRequestParam renderRequestParamD5 = galaxyPlaceOrderRepositoryImpl7.d();
        if (renderRequestParamD5 == null || (stringExtra = renderRequestParamD5.e()) == null) {
            Activity activityZ2 = Z1();
            stringExtra = (activityZ2 == null || (intent2 = activityZ2.getIntent()) == null) ? null : intent2.getStringExtra("methodCode");
        }
        Pair pair = new Pair("paymentComponentData", strE);
        Pair pair2 = new Pair("frontComponentDataJsonStr", strE);
        Pair pair3 = new Pair("paymentOption", stringExtra);
        PageConfig pageConfigD = I().d();
        Pair pair4 = new Pair("additionalParams", pageConfigD != null ? pageConfigD.getAdditionalParams() : null);
        Pair pair5 = new Pair("extraParam", "{\"checkoutMode\":\"fillCardPage\"}");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = pair;
        pairArr[1] = pair2;
        pairArr[i12] = pair3;
        pairArr[3] = pair4;
        pairArr[4] = pair5;
        Map<String, ? extends Object> mapI = i0.i(pairArr);
        H0().m(Integer.valueOf(i12));
        bx0.c cVarY1 = y1();
        if (cVarY1 == null) {
            H0().m(5);
            return;
        }
        io.reactivex.disposables.a aVar2 = this.E;
        if (aVar2 == null) {
            kotlin.jvm.internal.i.o("mDisposable");
            throw null;
        }
        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl8 = this.D;
        if (galaxyPlaceOrderRepositoryImpl8 == null) {
            kotlin.jvm.internal.i.o("mRepository");
            throw null;
        }
        uu1.l<t> lVarY = galaxyPlaceOrderRepositoryImpl8.y(cVarY1, mapI);
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        aVar2.b(lVarY.g(rVar).i(new com.aliexpress.android.aesearch.recommend.module.waterfall.i(new kv1.l<t, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$loadFillCardPage$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(t tVar2) {
                invoke2(tVar2);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(t tVar2) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-2122139302")) {
                    iSurgeon4.surgeon$dispatch("-2122139302", new Object[]{this, tVar2});
                    return;
                }
                this.this$0.H0().m(0);
                PageConfig pageConfigC = tVar2.c();
                if (pageConfigC != null) {
                    pageConfigC.setFillCardMode(true);
                }
                PageConfig pageConfigC2 = tVar2.c();
                if (pageConfigC2 != null) {
                    pageConfigC2.setCheckoutMode("fillCardPage");
                }
                this.this$0.S1(tVar2);
                String strD2 = tVar2.d();
                if (strD2 != null) {
                    if (w.E(strD2)) {
                        strD2 = null;
                    }
                    if (strD2 != null) {
                        aVarA.f(strD2);
                    }
                }
            }
        }), new com.aliexpress.module.navigation.ahe.n(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$loadFillCardPage$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th4) {
                invoke2(th4);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-937980811")) {
                    iSurgeon4.surgeon$dispatch("-937980811", new Object[]{this, th4});
                } else {
                    TLog.loge("placeOrder", this.this$0.B, "loadFillCardPage: adjustOrder failed", th4);
                    this.this$0.H0().m(5);
                }
            }
        }), Functions.f56072c));
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<List<IAncItemModel>>> g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748969303") ? (LiveData) iSurgeon.surgeon$dispatch("-748969303", new Object[]{this}) : this.f34524d;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1688200711") ? (e0) iSurgeon.surgeon$dispatch("-1688200711", new Object[]{this}) : this.f34530j;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1247135453") ? (LiveData) iSurgeon.surgeon$dispatch("-1247135453", new Object[]{this}) : this.f34521a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v30, types: [com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$fillCardCheckout$2] */
    /* JADX WARN: Type inference failed for: r3v33, types: [com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$checkout$9] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // eg0.e
    public final boolean handleEvent(@NotNull final eg0.a<?> event) throws Exception {
        uu1.r rVarA;
        JSONObject fields;
        LinkedHashMap linkedHashMap;
        ax0.i mVar;
        ax0.i iVarN0;
        IGalaxyComponent data;
        JSONObject fields2;
        JSONObject jSONObject;
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605137310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-605137310", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        if (event instanceof ax0.f) {
            String str = event.strArg0;
            if (kotlin.jvm.internal.i.a(str, "RELOAD")) {
                R1();
                return true;
            }
            if (kotlin.jvm.internal.i.a(str, "NORMAL")) {
                this.f34543w.m(((ax0.f) event).object);
                return true;
            }
        } else if ((event instanceof ax0.g) || (event instanceof ax0.l)) {
            String str2 = event.name;
            if (str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != -1986416409) {
                    if (iHashCode != 2497103) {
                        if (iHashCode == 1054633244 && str2.equals(StateEvent.LOADING)) {
                            H0().m(2);
                            return true;
                        }
                    } else if (str2.equals(StateEvent.QUIT)) {
                        H1().m(Boolean.TRUE);
                        return true;
                    }
                } else if (str2.equals("NORMAL")) {
                    H0().m(0);
                }
            }
        } else if (event instanceof ax0.e) {
            if (b2()) {
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
                if (galaxyPlaceOrderEngine == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                if (!galaxyPlaceOrderEngine.f().isDestroyed()) {
                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.F;
                    if (galaxyPlaceOrderEngine2 == null) {
                        kotlin.jvm.internal.i.o("mOpenContext");
                        throw null;
                    }
                    if (!galaxyPlaceOrderEngine2.f().isFinishing()) {
                        ax0.e eVar = (ax0.e) event;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-14148200")) {
                            iSurgeon2.surgeon$dispatch("-14148200", new Object[]{this, eVar});
                            return true;
                        }
                        bx0.c cVar = (bx0.c) eVar.object;
                        JSONObject jSONObject2 = (cVar == null || (data = cVar.getData()) == null || (fields2 = data.getFields()) == null || (jSONObject = fields2.getJSONObject("utParams")) == null) ? null : jSONObject.getJSONObject(UTDataCollectorNodeColumn.ARGS);
                        if (jSONObject2 != null) {
                            linkedHashMap = new LinkedHashMap(h0.a(jSONObject2.size()));
                            Iterator<T> it = jSONObject2.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                linkedHashMap.put(key, value != null ? value.toString() : null);
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.F;
                        if (galaxyPlaceOrderEngine3 == null) {
                            kotlin.jvm.internal.i.o("mOpenContext");
                            throw null;
                        }
                        String page = galaxyPlaceOrderEngine3.b().getPage();
                        Map<String, String> mapL1 = L1(linkedHashMap);
                        mapL1.put("actionType", eVar.name);
                        kotlin.l lVar = kotlin.l.f58020a;
                        ke.i.H(page, PlaceOrderPageFlash.BIZ_CODE, PlaceOrderPageFlash.BIZ_CODE, mapL1);
                        if (!y51.c.b().a().b()) {
                            GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl = this.D;
                            if (galaxyPlaceOrderRepositoryImpl == null) {
                                kotlin.jvm.internal.i.o("mRepository");
                                throw null;
                            }
                            RenderRequestParam renderRequestParamD = galaxyPlaceOrderRepositoryImpl.d();
                            if (kotlin.jvm.internal.i.a(renderRequestParamD != null ? renderRequestParamD.b() : null, "fillCardPage")) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-569501909")) {
                                    iSurgeon3.surgeon$dispatch("-569501909", new Object[]{this, eVar});
                                    return true;
                                }
                                bx0.c cVarY1 = y1();
                                if (cVarY1 == null || (iVarN0 = cVarY1.N0()) == null) {
                                    mVar = iVarN0;
                                    mVar = new ax0.m();
                                }
                                mVar = iVarN0;
                                H0().m(2);
                                mVar.a(new GalaxyPlaceOrderMainViewModel$fillCardCheckout$1(this, eVar), new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$fillCardCheckout$2
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(1);
                                    }

                                    @Override // kv1.l
                                    public /* bridge */ /* synthetic */ kotlin.l invoke(String str3) {
                                        invoke2(str3);
                                        return kotlin.l.f58020a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull String errorCode) {
                                        ISurgeon iSurgeon4 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon4, "398172665")) {
                                            iSurgeon4.surgeon$dispatch("398172665", new Object[]{this, errorCode});
                                            return;
                                        }
                                        kotlin.jvm.internal.i.f(errorCode, "errorCode");
                                        this.this$0.H0().m(0);
                                        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.this$0.F;
                                        if (galaxyPlaceOrderEngine4 == null) {
                                            kotlin.jvm.internal.i.o("mOpenContext");
                                            throw null;
                                        }
                                        String page2 = galaxyPlaceOrderEngine4.b().getPage();
                                        GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                                        ke.i.H(page2, "PlaceOrderBlockReasonTrack", PlaceOrderPageFlash.BIZ_CODE, galaxyPlaceOrderMainViewModel.L1(galaxyPlaceOrderMainViewModel.d2(i0.k(new Pair("errorCode", "PAY_INVALID:".concat(errorCode))))));
                                    }
                                });
                                return true;
                            }
                            H0().m(2);
                            io.reactivex.disposables.a aVar = this.E;
                            if (aVar == null) {
                                kotlin.jvm.internal.i.o("mDisposable");
                                throw null;
                            }
                            List<bx0.c> listN1 = N1();
                            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listN1));
                            Iterator<T> it2 = listN1.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(x1((bx0.c) it2.next()));
                            }
                            uu1.l<R> lVarB = new ObservableZip(null, arrayList, new com.alibaba.aliexpress.android.search.activate.net.d(GalaxyPlaceOrderMainViewModel$checkout$3.INSTANCE, i12), uu1.e.f71004a).b(this.G.i());
                            final GalaxyPlaceOrderMainViewModel$checkout$4 galaxyPlaceOrderMainViewModel$checkout$4 = new GalaxyPlaceOrderMainViewModel$checkout$4(this);
                            uu1.l lVarE = lVarB.e(new yu1.h() { // from class: com.aliexpress.module.placeorder.engine.galaxy.e
                                @Override // yu1.h
                                public final Object apply(Object obj) {
                                    return GalaxyPlaceOrderMainViewModel.b1(galaxyPlaceOrderMainViewModel$checkout$4, obj);
                                }
                            });
                            final GalaxyPlaceOrderMainViewModel$checkout$5 galaxyPlaceOrderMainViewModel$checkout$5 = new GalaxyPlaceOrderMainViewModel$checkout$5(this, eVar);
                            uu1.l lVarB2 = lVarE.e(new yu1.h() { // from class: com.aliexpress.module.placeorder.engine.galaxy.f
                                @Override // yu1.h
                                public final Object apply(Object obj) {
                                    return GalaxyPlaceOrderMainViewModel.n1(galaxyPlaceOrderMainViewModel$checkout$5, obj);
                                }
                            }).b(this.G.g());
                            uu1.r rVar = wu1.a.f72510a;
                            ar1.e.b(rVar);
                            uu1.l<R> lVarB3 = new io.reactivex.internal.operators.observable.r(new io.reactivex.internal.operators.observable.k(lVarB2.g(rVar), new androidx.credentials.playservices.k(this)), new yu1.h() { // from class: com.aliexpress.module.placeorder.engine.galaxy.g
                                @Override // yu1.h
                                public final Object apply(Object obj) {
                                    return GalaxyPlaceOrderMainViewModel.Z0(this.f34565a, obj);
                                }
                            }).b(this.G.j());
                            com.aliexpress.android.placeorder.ui.popup.b bVar = new com.aliexpress.android.placeorder.ui.popup.b(new kv1.l<CheckoutData, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$checkout$8
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(1);
                                }

                                @Override // kv1.l
                                public /* bridge */ /* synthetic */ kotlin.l invoke(CheckoutData checkoutData) {
                                    invoke2(checkoutData);
                                    return kotlin.l.f58020a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(CheckoutData checkoutData) {
                                    String strL;
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "-58116183")) {
                                        iSurgeon4.surgeon$dispatch("-58116183", new Object[]{this, checkoutData});
                                        return;
                                    }
                                    PageConfig pageConfigD = this.this$0.I().d();
                                    Pair pair = new Pair("actionBarTitle", pageConfigD != null ? pageConfigD.getMTopHeadTitle() : null);
                                    PageConfig pageConfigD2 = this.this$0.I().d();
                                    LinkedHashMap linkedHashMapK = i0.k(pair, new Pair("PaDSelected", pageConfigD2 != null ? Boolean.valueOf(pageConfigD2.getPaDSelected()).toString() : null));
                                    GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl2 = this.this$0.D;
                                    if (galaxyPlaceOrderRepositoryImpl2 == null) {
                                        kotlin.jvm.internal.i.o("mRepository");
                                        throw null;
                                    }
                                    RenderRequestParam renderRequestParamD2 = galaxyPlaceOrderRepositoryImpl2.d();
                                    if (renderRequestParamD2 != null && (strL = renderRequestParamD2.l()) != null && strL.equals("3")) {
                                        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl3 = this.this$0.D;
                                        if (galaxyPlaceOrderRepositoryImpl3 == null) {
                                            kotlin.jvm.internal.i.o("mRepository");
                                            throw null;
                                        }
                                        RenderRequestParam renderRequestParamD3 = galaxyPlaceOrderRepositoryImpl3.d();
                                        linkedHashMapK.put(PlaceOrderActivity.STEP_MODE_KEY, renderRequestParamD3 != null ? renderRequestParamD3.l() : null);
                                    }
                                    linkedHashMapK.putAll(checkoutData.getPaymentParams());
                                    AEFrontPaymentEngine aEFrontPaymentEngine = this.this$0.I;
                                    if (aEFrontPaymentEngine != null) {
                                        aEFrontPaymentEngine.h(linkedHashMapK, JSON.toJSONString(i0.i(new Pair("cashierToken", checkoutData.getPaymentId()), new Pair("orderIds", checkoutData.getOrderIds()))));
                                    } else {
                                        kotlin.jvm.internal.i.o("mFrontPaymentEngine");
                                        throw null;
                                    }
                                }
                            });
                            final ?? r6 = new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel$checkout$9
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                {
                                    super(1);
                                }

                                @Override // kv1.l
                                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                                    invoke2(th2);
                                    return kotlin.l.f58020a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Throwable it3) {
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "726907866")) {
                                        iSurgeon4.surgeon$dispatch("726907866", new Object[]{this, it3});
                                        return;
                                    }
                                    GalaxyPlaceOrderMainViewModel galaxyPlaceOrderMainViewModel = this.this$0;
                                    kotlin.jvm.internal.i.e(it3, "it");
                                    GalaxyPlaceOrderMainViewModel.r1(galaxyPlaceOrderMainViewModel, it3);
                                    this.this$0.H0().m(3);
                                }
                            };
                            aVar.b(lVarB3.i(bVar, new yu1.g() { // from class: com.aliexpress.module.placeorder.engine.galaxy.h
                                @Override // yu1.g
                                public final void accept(Object obj) {
                                    GalaxyPlaceOrderMainViewModel.U0(r6, obj);
                                }
                            }, new yu1.a() { // from class: com.aliexpress.module.placeorder.engine.galaxy.i
                                @Override // yu1.a
                                public final void run() {
                                    GalaxyPlaceOrderMainViewModel.a1(this.f34567a);
                                }
                            }));
                            return true;
                        }
                    }
                }
            }
        } else if (event instanceof ax0.k) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1620821063")) {
                iSurgeon4.surgeon$dispatch("1620821063", new Object[]{this});
                return true;
            }
            if (this.N) {
                this.N = false;
                i0(new ax0.n("autoSubmit"));
                return true;
            }
        } else if (event instanceof ax0.a) {
            if (b2()) {
                GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl2 = this.D;
                if (galaxyPlaceOrderRepositoryImpl2 == null) {
                    kotlin.jvm.internal.i.o("mRepository");
                    throw null;
                }
                if (galaxyPlaceOrderRepositoryImpl2.h()) {
                    H0().m(2);
                    ax0.a aVar2 = (ax0.a) event;
                    T t7 = aVar2.object;
                    String string = (t7 == 0 || (fields = ((bx0.c) t7).getData().getFields()) == null) ? null : fields.getString("methodCode");
                    AEFrontPaymentEngine aEFrontPaymentEngine = this.I;
                    if (aEFrontPaymentEngine == null) {
                        kotlin.jvm.internal.i.o("mFrontPaymentEngine");
                        throw null;
                    }
                    Pair pair = new Pair("paymentComponentData", aEFrontPaymentEngine.t());
                    Pair pair2 = new Pair("paymentOption", string);
                    PageConfig pageConfigD = I().d();
                    LinkedHashMap linkedHashMapK = i0.k(pair, pair2, new Pair("additionalParams", pageConfigD != null ? pageConfigD.getAdditionalParams() : null));
                    GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl3 = this.D;
                    if (galaxyPlaceOrderRepositoryImpl3 == null) {
                        kotlin.jvm.internal.i.o("mRepository");
                        throw null;
                    }
                    RenderRequestParam renderRequestParamD2 = galaxyPlaceOrderRepositoryImpl3.d();
                    if (kotlin.jvm.internal.i.a(renderRequestParamD2 != null ? renderRequestParamD2.b() : null, "fillCardPage")) {
                        linkedHashMapK.put("extraParam", "{\"checkoutMode\":\"fillCardPage\"}");
                    }
                    this.L = false;
                    this.M = true;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    T t12 = aVar2.object;
                    bx0.c cVar2 = t12 instanceof bx0.c ? (bx0.c) t12 : null;
                    if (cVar2 != null) {
                        io.reactivex.disposables.a aVar3 = this.E;
                        if (aVar3 == null) {
                            kotlin.jvm.internal.i.o("mDisposable");
                            throw null;
                        }
                        GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl4 = this.D;
                        if (galaxyPlaceOrderRepositoryImpl4 == null) {
                            kotlin.jvm.internal.i.o("mRepository");
                            throw null;
                        }
                        uu1.l<R> lVarB4 = galaxyPlaceOrderRepositoryImpl4.y(cVar2, linkedHashMapK).b(this.G.f());
                        if (MtopStreamUtil.f34599a.i()) {
                            rVarA = ex0.f.a();
                        } else {
                            rVarA = wu1.a.f72510a;
                            ar1.e.b(rVarA);
                        }
                        aVar3.b(lVarB4.g(rVarA).i(new com.alibaba.global.payment.ui.viewmodel.i0(new kv1.l<t, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel.handleEvent.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            public /* bridge */ /* synthetic */ kotlin.l invoke(t tVar) {
                                invoke2(tVar);
                                return kotlin.l.f58020a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(t tVar) {
                                PageConfig pageConfigC;
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "-286655336")) {
                                    iSurgeon5.surgeon$dispatch("-286655336", new Object[]{this, tVar});
                                    return;
                                }
                                com.aliexpress.service.utils.l.a(GalaxyPlaceOrderMainViewModel.this.B, TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC, new Object[0]);
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = GalaxyPlaceOrderMainViewModel.this.F;
                                if (galaxyPlaceOrderEngine4 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                Map<String, Object> mapC = galaxyPlaceOrderEngine4.c();
                                PageConfig pageConfigC2 = tVar.c();
                                mapC.put("asyncTraceId", pageConfigC2 != null ? pageConfigC2.getTraceID() : null);
                                Map<String, String> mapL2 = GalaxyPlaceOrderMainViewModel.this.L1(null);
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine5 = GalaxyPlaceOrderMainViewModel.this.F;
                                if (galaxyPlaceOrderEngine5 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                ke.i.H(galaxyPlaceOrderEngine5.b().getPage(), "asyncSuccess", PlaceOrderPageFlash.BIZ_CODE, mapL2);
                                PageConfig pageConfigC3 = tVar.c();
                                if ((pageConfigC3 != null ? pageConfigC3.getStreamSequence() : null) == null || ((pageConfigC = tVar.c()) != null && !pageConfigC.getAsyncMtopStream())) {
                                    GalaxyPlaceOrderMainViewModel.this.Y1();
                                }
                                GalaxyPlaceOrderMainViewModel.this.X1();
                                GalaxyPlaceOrderMainViewModel.this.H0().m(0);
                                GalaxyPlaceOrderMainViewModel.this.S1(tVar);
                                GalaxyPlaceOrderMainViewModel.u1(GalaxyPlaceOrderMainViewModel.this, tVar);
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine6 = GalaxyPlaceOrderMainViewModel.this.F;
                                if (galaxyPlaceOrderEngine6 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                ke.i.B(galaxyPlaceOrderEngine6.b(), false, mapL2);
                                defpackage.f fVar = defpackage.f.f52519a;
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine7 = GalaxyPlaceOrderMainViewModel.this.F;
                                if (galaxyPlaceOrderEngine7 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                String page2 = galaxyPlaceOrderEngine7.b().getPage();
                                kotlin.jvm.internal.i.e(page2, "mOpenContext.pageTrack().page");
                                String str3 = event.name;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = str3;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                PageConfig pageConfigC4 = tVar.c();
                                defpackage.f.d(fVar, page2, str4, jCurrentTimeMillis2, null, pageConfigC4 != null ? pageConfigC4.getTraceID() : null, null, 40);
                                GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl5 = GalaxyPlaceOrderMainViewModel.this.D;
                                if (galaxyPlaceOrderRepositoryImpl5 == null) {
                                    kotlin.jvm.internal.i.o("mRepository");
                                    throw null;
                                }
                                galaxyPlaceOrderRepositoryImpl5.a(true);
                                GalaxyPlaceOrderMainViewModel.s1(GalaxyPlaceOrderMainViewModel.this, tVar.c());
                            }
                        }), new com.alibaba.sky.util.b(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel.handleEvent.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                                invoke2(th2);
                                return kotlin.l.f58020a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable it3) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "1546653235")) {
                                    iSurgeon5.surgeon$dispatch("1546653235", new Object[]{this, it3});
                                    return;
                                }
                                GalaxyPlaceOrderMainViewModel.this.Y1();
                                com.aliexpress.module.placeorder.engine.data.a.C0308a c0308a = com.aliexpress.module.placeorder.engine.data.a.f34507a;
                                kotlin.jvm.internal.i.e(it3, "it");
                                String strB = c0308a.b(it3);
                                GalaxyPlaceOrderRepositoryImpl galaxyPlaceOrderRepositoryImpl5 = GalaxyPlaceOrderMainViewModel.this.D;
                                if (galaxyPlaceOrderRepositoryImpl5 == null) {
                                    kotlin.jvm.internal.i.o("mRepository");
                                    throw null;
                                }
                                galaxyPlaceOrderRepositoryImpl5.a(false);
                                if (GalaxyPlaceOrderMainViewModel.this.K1()) {
                                    GalaxyPlaceOrderMainViewModel.this.H0().m(0);
                                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = GalaxyPlaceOrderMainViewModel.this.F;
                                    if (galaxyPlaceOrderEngine4 != null) {
                                        ke.i.H(galaxyPlaceOrderEngine4.b().getPage(), "RenderOKButDiffError", PlaceOrderPageFlash.BIZ_CODE, GalaxyPlaceOrderMainViewModel.this.d2(i0.k(new Pair("errorCode", strB), new Pair("errorMessage", it3.getMessage()))));
                                        return;
                                    } else {
                                        kotlin.jvm.internal.i.o("mOpenContext");
                                        throw null;
                                    }
                                }
                                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine5 = GalaxyPlaceOrderMainViewModel.this.F;
                                if (galaxyPlaceOrderEngine5 == null) {
                                    kotlin.jvm.internal.i.o("mOpenContext");
                                    throw null;
                                }
                                ke.i.H(galaxyPlaceOrderEngine5.b().getPage(), "asyncFailure", PlaceOrderPageFlash.BIZ_CODE, GalaxyPlaceOrderMainViewModel.this.d2(i0.k(new Pair("errorCode", strB), new Pair("errorMessage", it3.getMessage()))));
                                if (ex0.a.f52455a.a()) {
                                    GalaxyPlaceOrderMainViewModel.this.R1();
                                }
                                GalaxyPlaceOrderMainViewModel.this.H0().m(3);
                                AEApp aEApp = com.aidc.immortal.a.f8351a;
                                String message = it3.getMessage();
                                if (message == null) {
                                    message = com.aidc.immortal.a.f8351a.getString(R.string.system_unknown_error);
                                }
                                Toast.makeText(aEApp, message, 0).show();
                                if (u.b(com.aidc.immortal.a.f8351a)) {
                                    defpackage.f fVar = defpackage.f.f52519a;
                                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine6 = GalaxyPlaceOrderMainViewModel.this.F;
                                    if (galaxyPlaceOrderEngine6 == null) {
                                        kotlin.jvm.internal.i.o("mOpenContext");
                                        throw null;
                                    }
                                    String page2 = galaxyPlaceOrderEngine6.b().getPage();
                                    String str3 = event.name;
                                    String str4 = str3 == null ? "" : str3;
                                    AeResultException aeResultException = it3 instanceof AeResultException ? (AeResultException) it3 : null;
                                    String str5 = aeResultException != null ? aeResultException.traceId : null;
                                    String str6 = strB == null ? "" : strB;
                                    String message2 = it3.getMessage();
                                    kotlin.jvm.internal.i.e(page2, "page");
                                    defpackage.f.b(fVar, page2, str4, str6, message2, str5, null, 32);
                                }
                            }
                        }), new yu1.a() { // from class: com.aliexpress.module.placeorder.engine.galaxy.j
                            @Override // yu1.a
                            public final void run() {
                                GalaxyPlaceOrderMainViewModel.Y0(this.f34568a);
                            }
                        }));
                    }
                    GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.F;
                    if (galaxyPlaceOrderEngine4 != null) {
                        ke.i.H(galaxyPlaceOrderEngine4.b().getPage(), "asyncRequest", PlaceOrderPageFlash.BIZ_CODE, L1(null));
                        return true;
                    }
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
            }
        } else if (event instanceof ax0.d) {
            cx0.f fVar = this.G;
            T t13 = ((ax0.d) event).object;
            kotlin.jvm.internal.i.e(t13, "event.`object`");
            fVar.k((PODialogData) t13);
            return true;
        }
        return true;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2050450763") ? (LiveData) iSurgeon.surgeon$dispatch("-2050450763", new Object[]{this}) : this.f34525e;
    }

    @Override // cx0.h
    public final void i0(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588379855")) {
            iSurgeon.surgeon$dispatch("588379855", new Object[]{this, aVar});
            return;
        }
        Iterator<T> it = N1().iterator();
        while (it.hasNext()) {
            try {
                Result.m197constructorimpl(Boolean.valueOf(((bx0.c) it.next()).handleEvent(aVar)));
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270163412")) {
            iSurgeon.surgeon$dispatch("270163412", new Object[]{this, iVar});
        } else {
            e();
        }
    }

    @Override // cx0.h
    public final void l1(@NotNull t data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1688018976")) {
            iSurgeon.surgeon$dispatch("-1688018976", new Object[]{this, data});
        } else {
            kotlin.jvm.internal.i.f(data, "data");
            S1(data);
        }
    }

    @Override // cx0.h
    public final boolean q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017700796")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2017700796", new Object[]{this})).booleanValue();
        }
        return (this.Q || this.f34526f) ? false : true;
    }

    @Override // eg0.e
    public final void setDispatchHandler(@NotNull eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991396447")) {
            iSurgeon.surgeon$dispatch("991396447", new Object[]{this, eVar});
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x035f A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:27:0x0069, B:29:0x009d, B:30:0x00ac, B:32:0x00b2, B:34:0x00c4, B:38:0x00cd, B:40:0x00e8, B:42:0x00ee, B:46:0x00f6, B:48:0x0119, B:50:0x011f, B:52:0x0125, B:54:0x013a, B:56:0x016d, B:59:0x0173, B:60:0x017e, B:62:0x018d, B:63:0x019e, B:65:0x01ad, B:66:0x01be, B:68:0x01cd, B:69:0x01de, B:71:0x01ed, B:72:0x01f0, B:74:0x0202, B:77:0x0208, B:79:0x020f, B:81:0x0215, B:86:0x0220, B:85:0x021e, B:87:0x0222, B:89:0x026d, B:91:0x0273, B:93:0x027a, B:95:0x0286, B:97:0x028f, B:99:0x02a7, B:104:0x02e7, B:156:0x03f8, B:158:0x0402, B:159:0x041d, B:160:0x0423, B:103:0x02cf, B:106:0x02ed, B:108:0x02f4, B:110:0x02fd, B:112:0x0309, B:114:0x0312, B:116:0x0335, B:118:0x033b, B:120:0x0344, B:122:0x0350, B:124:0x0356, B:129:0x036a, B:131:0x0370, B:144:0x03c4, B:146:0x03ca, B:148:0x03cf, B:150:0x03d8, B:153:0x03e0, B:155:0x03ef, B:133:0x037b, B:134:0x0382, B:136:0x0388, B:143:0x03a0, B:126:0x035f, B:39:0x00d4), top: B:170:0x0069 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [fx0.e] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    public final boolean v1() {
        Object objM197constructorimpl;
        ?? G;
        String string;
        RemoteImageView remoteImageView;
        char c12;
        final FrameLayout frameLayout;
        Long lI;
        PageConfig pageConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864472979")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1864472979", new Object[]{this})).booleanValue();
        }
        if (this.Q || this.f34526f) {
            return false;
        }
        PageConfig pageConfigD = I().d();
        if ((pageConfigD != null ? pageConfigD.getRightsData() : null) == null) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1781730030")) {
            iSurgeon2.surgeon$dispatch("-1781730030", new Object[]{this});
            return true;
        }
        PageConfig pageConfigD2 = I().d();
        String rightsData = pageConfigD2 != null ? pageConfigD2.getRightsData() : null;
        if (rightsData != null && Z1() != null) {
            try {
                PODialogData pODialogData = (PODialogData) JSON.parseObject(rightsData, PODialogData.class);
                String title = pODialogData.getTitle();
                String content = pODialogData.getContent();
                String string2 = com.aidc.immortal.a.f8351a.getString(2131890235);
                kotlin.jvm.internal.i.e(string2, "getContext().getString(R…aceorder_seduction_no_v1)");
                String string3 = com.aidc.immortal.a.f8351a.getString(2131890242);
                kotlin.jvm.internal.i.e(string3, "getContext().getString(R…ceorder_seduction_yes_v1)");
                List<PODialogData.ActionBtn> actionBtns = pODialogData.getActionBtns();
                if (actionBtns != null) {
                    List<PODialogData.ActionBtn> list = actionBtns;
                    G = new ArrayList(kotlin.collections.s.m(list));
                    for (PODialogData.ActionBtn actionBtn : list) {
                        String title2 = actionBtn.getTitle();
                        Integer style = actionBtn.getStyle();
                        G.add(new fx0.e.a(title2, style != null ? style.intValue() : 0));
                    }
                } else {
                    G = kotlin.collections.r.g(new fx0.e.a(string2, 1), new fx0.e.a(string3, 0));
                }
                String helpText = pODialogData.getHelpText();
                if (helpText == null || w.E(helpText)) {
                    helpText = null;
                }
                Activity activityZ1 = Z1();
                kotlin.jvm.internal.i.c(activityZ1);
                fx0.e eVarX = new fx0.e(activityZ1).y(17, title).q(17, content).x(helpText, new p(this));
                t tVar = this.J;
                fx0.e eVarU = eVarX.r((tVar == null || (pageConfigC = tVar.c()) == null) ? null : pageConfigC.getCustomType()).u(G, new q(pODialogData, this));
                if (pODialogData.getTemplate() != null) {
                    Activity activityZ2 = Z1();
                    kotlin.jvm.internal.i.c(activityZ2);
                    final int iB = o6.d.b(327.0f, activityZ2);
                    Activity activityZ3 = Z1();
                    kotlin.jvm.internal.i.c(activityZ3);
                    int iB2 = o6.d.b(12.0f, activityZ3);
                    eVarU.t(iB);
                    ViewParent parent = ((FrameLayout) eVarU.i().findViewById(2131363027)).getParent();
                    LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
                    if (linearLayout != null) {
                        linearLayout.setPadding(0, linearLayout.getPaddingTop(), 0, linearLayout.getPaddingBottom());
                    }
                    TextView textView = (TextView) eVarU.i().findViewById(2131368062);
                    if (textView != null) {
                        textView.getLayoutParams().width = -1;
                        textView.setPadding(iB2, textView.getPaddingTop(), iB2, textView.getPaddingBottom());
                    }
                    TextView textView2 = (TextView) eVarU.i().findViewById(2131367211);
                    if (textView2 != null) {
                        textView2.getLayoutParams().width = -1;
                        textView2.setPadding(iB2, textView2.getPaddingTop(), iB2, textView2.getPaddingBottom());
                    }
                    TextView textView3 = (TextView) eVarU.i().findViewById(2131367111);
                    if (textView3 != null) {
                        textView3.getLayoutParams().width = -1;
                        textView3.setPadding(iB2, textView3.getPaddingTop(), iB2, textView3.getPaddingBottom());
                    }
                    FrameLayout frameLayout2 = (FrameLayout) eVarU.i().findViewById(2131364063);
                    if (frameLayout2 != null) {
                        frameLayout2.setPadding(iB2, 0, iB2, 0);
                    }
                    View childAt = ((FrameLayout) eVarU.i().findViewById(2131364063)).getChildAt(0);
                    LinearLayout linearLayout2 = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                    if (linearLayout2 != null) {
                        int childCount = linearLayout2.getChildCount();
                        for (int i12 = 0; i12 < childCount; i12++) {
                            View childAt2 = linearLayout2.getChildAt(i12);
                            ViewGroup.LayoutParams layoutParams = childAt2 != null ? childAt2.getLayoutParams() : null;
                            if (layoutParams != null) {
                                layoutParams.width = -1;
                            }
                        }
                    }
                    Activity activityZ4 = Z1();
                    kotlin.jvm.internal.i.c(activityZ4);
                    FrameLayout frameLayout3 = new FrameLayout(activityZ4);
                    frameLayout3.setLayoutParams(new ViewGroup.LayoutParams(iB, -2));
                    final x0 x0Var = new x0(new AHEEngineConfig.a("placeorder").k(true).d().a());
                    PODialogData.AHETemplate template = pODialogData.getTemplate();
                    kotlin.jvm.internal.i.c(template);
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = template.getName();
                    aHETemplateItem.templateUrl = template.getUrl();
                    String version = template.getVersion();
                    aHETemplateItem.version = (version == null || (lI = kotlin.text.s.i(version)) == null) ? 0L : lI.longValue();
                    final JSONObject object = JSON.parseObject(rightsData);
                    AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                    if (aHETemplateItemF != null) {
                        c12 = 0;
                        if (aHETemplateItemF.version == aHETemplateItem.version) {
                            Activity activityZ5 = Z1();
                            kotlin.jvm.internal.i.c(activityZ5);
                            f0<AHERootView> f0VarD = x0Var.d(activityZ5, frameLayout3, aHETemplateItemF);
                            kotlin.jvm.internal.i.e(f0VarD, "engineRouter.createView(…ontainer, cachedTemplate)");
                            AHERootView aHERootView = f0VarD.f7227a;
                            if (aHERootView != null) {
                                Activity activityZ6 = Z1();
                                kotlin.jvm.internal.i.c(activityZ6);
                                x0Var.r(activityZ6, object, aHERootView, AHEWidgetNode.AHEMeasureSpec.c(iB, UCCore.VERIFY_POLICY_QUICK), o6.d.e(), null);
                                x0Var.h().F(aHERootView);
                                frameLayout3.addView(aHERootView);
                            }
                            frameLayout = frameLayout3;
                        }
                        eVarU.s(frameLayout);
                    } else {
                        c12 = 0;
                    }
                    frameLayout = frameLayout3;
                    x0Var.o(new d5.g() { // from class: com.aliexpress.module.placeorder.engine.galaxy.d
                        @Override // d5.g
                        public final void onNotificationListener(d5.c cVar) {
                            GalaxyPlaceOrderMainViewModel.h1(this.f34558a, x0Var, frameLayout, object, iB, cVar);
                        }
                    });
                    AHETemplateItem[] aHETemplateItemArr = new AHETemplateItem[1];
                    aHETemplateItemArr[c12] = aHETemplateItem;
                    x0Var.e(kotlin.collections.r.c(aHETemplateItemArr));
                    eVarU.s(frameLayout);
                } else {
                    JSONObject ext = pODialogData.getExt();
                    List<? extends RightBean> array = JSON.parseArray(ext != null ? ext.getString("rights") : null, RightBean.class);
                    JSONObject ext2 = pODialogData.getExt();
                    JSONObject jSONObject = ext2 != null ? ext2.getJSONObject("primaryRights") : null;
                    View viewInflate = LayoutInflater.from(Z1()).inflate(2131559100, (ViewGroup) null, false);
                    kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                    ViewGroup viewGroup = (LinearLayout) viewInflate;
                    PageConfig pageConfigD3 = I().d();
                    if (kotlin.jvm.internal.i.a(pageConfigD3 != null ? pageConfigD3.getCustomType() : null, "us")) {
                        viewGroup.setBackground(null);
                        viewGroup.setPadding(0, 0, 0, 0);
                    } else {
                        PageConfig pageConfigD4 = I().d();
                        if (kotlin.jvm.internal.i.a(pageConfigD4 != null ? pageConfigD4.getRetainDialogStyle() : null, "v2")) {
                            viewGroup.setBackground(null);
                            viewGroup.setPadding(0, 0, 0, 0);
                        }
                    }
                    if (jSONObject != null && array != null) {
                        View viewA1 = A1(array);
                        if (viewA1 != null) {
                            viewGroup.addView(viewA1, new LinearLayout.LayoutParams(-1, -2));
                        }
                    } else if (array != null) {
                        for (RightBean rightBean : array) {
                            int size = array.size();
                            View viewZ1 = z1(rightBean, size != 2 ? size != 3 ? 280.0f : 80.0f : 111.0f);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
                            layoutParams2.weight = 1.0f;
                            layoutParams2.setMarginStart(c1.c.a(4.0f));
                            layoutParams2.setMarginEnd(c1.c.a(4.0f));
                            kotlin.l lVar = kotlin.l.f58020a;
                            viewGroup.addView(viewZ1, layoutParams2);
                        }
                    }
                    if (viewGroup.getChildCount() > 0) {
                        eVarU.s(viewGroup);
                    }
                    if (jSONObject != null && (string = jSONObject.getString("icon")) != null && string.length() != 0 && (remoteImageView = (RemoteImageView) eVarU.i().findViewById(2131365811)) != null) {
                        remoteImageView.setVisibility(0);
                        remoteImageView.load(string);
                    }
                }
                fx0.e.p(eVarU, 2);
                eVarU.z();
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
                if (galaxyPlaceOrderEngine == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                ke.i.f(galaxyPlaceOrderEngine.b().getPage(), "SureToLeave_Window", d2(null));
                this.f34526f = true;
                objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
                Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
                if (thM200exceptionOrNullimpl != null) {
                    thM200exceptionOrNullimpl.printStackTrace();
                    this.f34526f = true;
                    Activity activityZ7 = Z1();
                    if (activityZ7 != null) {
                        activityZ7.finish();
                    }
                }
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // cx0.h
    @NotNull
    public final Map<String, String> v2() {
        HashMap linkedHashMap;
        JSONObject trackInfo;
        String string;
        String jSONString;
        JSONObject jSONObject;
        Map<String, Object> localParams;
        JSONObject trackInfo2;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471417362")) {
            return (Map) iSurgeon.surgeon$dispatch("-471417362", new Object[]{this});
        }
        String jSONString2 = null;
        Map<String, String> mapD2 = d2(null);
        if (MtopStreamUtil.f34599a.m()) {
            PageConfig pageConfigD = I().d();
            linkedHashMap = this.P;
            if (pageConfigD != null && (trackInfo2 = pageConfigD.getTrackInfo()) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<T> it = trackInfo2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null || (string2 = value.toString()) == null) {
                        string2 = "";
                    }
                    linkedHashMap2.put(key, string2);
                }
                if (linkedHashMap != null) {
                    linkedHashMap.putAll(linkedHashMap2);
                }
            }
        } else {
            PageConfig pageConfigD2 = I().d();
            if (pageConfigD2 == null || (trackInfo = pageConfigD2.getTrackInfo()) == null) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                Iterator<T> it2 = trackInfo.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    Object key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 == null || (string = value2.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(key2, string);
                }
            }
        }
        PageConfig pageConfigD3 = I().d();
        if (pageConfigD3 != null) {
            mapD2.put("semiDisplay", String.valueOf(pageConfigD3.getSemiDisplay()));
        }
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine = this.F;
        if (galaxyPlaceOrderEngine == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        Object obj = galaxyPlaceOrderEngine.c().get("siteType");
        if (obj != null) {
            mapD2.put("siteType", obj.toString());
        }
        GalaxyPlaceOrderEngine galaxyPlaceOrderEngine2 = this.F;
        if (galaxyPlaceOrderEngine2 == null) {
            kotlin.jvm.internal.i.o("mOpenContext");
            throw null;
        }
        Object obj2 = galaxyPlaceOrderEngine2.c().get("pdp-spm");
        if (obj2 != null) {
            mapD2.put("pdp-spm", obj2.toString());
        }
        mapD2.put("stream-request", String.valueOf(G1()));
        mapD2.putAll(ex0.e.f52465a.a());
        if (linkedHashMap != null) {
            mapD2.putAll(linkedHashMap);
        }
        PageConfig pageConfigD4 = I().d();
        JSONObject priceLogInfo = pageConfigD4 != null ? pageConfigD4.getPriceLogInfo() : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1657469411")) {
            jSONString = (String) iSurgeon2.surgeon$dispatch("1657469411", new Object[]{this, linkedHashMap, priceLogInfo});
        } else {
            try {
                HashMap map = new HashMap();
                if (priceLogInfo != null && (jSONObject = priceLogInfo.getJSONObject("placeOrderPriceInfo")) != null) {
                    map.put("curPagePriceInfo", jSONObject.clone());
                }
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine3 = this.F;
                if (galaxyPlaceOrderEngine3 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                Object obj3 = galaxyPlaceOrderEngine3.c().get("lastPagePriceInfo");
                String string3 = obj3 != null ? obj3.toString() : null;
                map.put("shipTo", tg0.e.q().g());
                if (string3 != null) {
                    map.put("lastPagePriceInfo", JSON.parseObject(string3));
                }
                jSONString = JSON.toJSONString(map);
            } catch (Exception e12) {
                TLog.loge("GalaxyPlaceOrderMainViewModel", "parse priceConsistencyInfo error", e12);
                jSONString = null;
            }
        }
        if (jSONString != null) {
            mapD2.put("priceConsistencyInfo", jSONString);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-383041765")) {
            jSONString2 = (String) iSurgeon3.surgeon$dispatch("-383041765", new Object[]{this});
        } else {
            try {
                HashMap map2 = new HashMap();
                PageConfig pageConfigD5 = I().d();
                Object obj4 = (pageConfigD5 == null || (localParams = pageConfigD5.getLocalParams()) == null) ? null : localParams.get("shippingUTParamsList");
                if (obj4 instanceof ArrayList) {
                    HashMap map3 = new HashMap();
                    map3.put("currentPageType", "placeOrder");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : (Iterable) obj4) {
                        String str = obj5 instanceof String ? (String) obj5 : null;
                        if (str != null) {
                            arrayList.add(JSON.parseObject(str));
                        }
                    }
                    map3.put("productLogisticInfo", arrayList);
                    map2.put("curPageLogisticsInfo", map3);
                }
                GalaxyPlaceOrderEngine galaxyPlaceOrderEngine4 = this.F;
                if (galaxyPlaceOrderEngine4 == null) {
                    kotlin.jvm.internal.i.o("mOpenContext");
                    throw null;
                }
                Object obj6 = galaxyPlaceOrderEngine4.c().get("lastPageLogisticsInfo");
                String string4 = obj6 != null ? obj6.toString() : null;
                map2.put("shipTo", tg0.e.q().g());
                if (string4 != null) {
                    map2.put("lastPageLogisticsInfo", JSON.parseObject(string4));
                }
                jSONString2 = JSON.toJSONString(map2);
            } catch (Exception e13) {
                TLog.loge("GalaxyPlaceOrderMainViewModel", "parse shippingConsistencyInfo error", e13);
            }
        }
        if (jSONString2 != null) {
            mapD2.put("logisticsConsistencyInfo", jSONString2);
        }
        mapD2.put("currencyCode", bb0.b.j().getAppCurrencyCode());
        return mapD2;
    }

    @Override // cx0.h
    @NotNull
    public final e0<PODialogData> w1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-186074207") ? (e0) iSurgeon.surgeon$dispatch("-186074207", new Object[]{this}) : this.f34533m;
    }

    public final uu1.l<Map<String, Object>> x1(bx0.c cVar) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1809491915") ? (uu1.l) iSurgeon.surgeon$dispatch("1809491915", new Object[]{this, cVar}) : new ObservableCreate(new androidx.credentials.playservices.h(cVar, i12));
    }

    public final bx0.c y1() {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713659275")) {
            return (bx0.c) iSurgeon.surgeon$dispatch("-713659275", new Object[]{this});
        }
        Iterator<T> it = N1().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.text.t.t(((bx0.c) next).getFloorName(), "aeg_payment_checkout_std", false)) {
                return (bx0.c) next;
            }
        }
        next = null;
        return (bx0.c) next;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    public final View z1(RightBean rightBean, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596932148")) {
            return (View) iSurgeon.surgeon$dispatch("596932148", new Object[]{this, rightBean, Float.valueOf(f12)});
        }
        View viewInflate = LayoutInflater.from(Z1()).inflate(2131558766, (ViewGroup) null, false);
        ((RemoteImageView) viewInflate.findViewById(2131363920)).load(rightBean.icon);
        PageConfig pageConfigD = I().d();
        if (kotlin.jvm.internal.i.a(pageConfigD != null ? pageConfigD.getCustomType() : null, "us")) {
            viewInflate.setMinimumHeight(c1.c.a(59.0f));
            viewInflate.setPadding(0, 0, 0, 0);
        } else {
            PageConfig pageConfigD2 = I().d();
            if (kotlin.jvm.internal.i.a(pageConfigD2 != null ? pageConfigD2.getRetainDialogStyle() : null, "v2")) {
                viewInflate.setMinimumHeight(c1.c.a(59.0f));
                viewInflate.setPadding(0, 0, 0, 0);
            }
        }
        TextView textView = (TextView) viewInflate.findViewById(2131366812);
        textView.setMaxWidth(c1.c.a(f12));
        textView.setText(rightBean.text);
        try {
            textView.setTextColor(Color.parseColor(rightBean.color));
            Result.m197constructorimpl(kotlin.l.f58020a);
            return viewInflate;
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
            return viewInflate;
        }
    }
}
