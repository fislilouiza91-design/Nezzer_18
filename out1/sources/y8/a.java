package y8;

import aa0.w0;
import android.os.Handler;
import android.os.Looper;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.shopcart.service.IShopCartService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCombineShopCartManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombineShopCartManager.kt\ncom/alibaba/aliexpress/android/search/core/combine/CombineShopCartManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1855#2,2:158\n*S KotlinDebug\n*F\n+ 1 CombineShopCartManager.kt\ncom/alibaba/aliexpress/android/search/core/combine/CombineShopCartManager\n*L\n117#1:158,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17238a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ArrayList f17240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final vm.b f17241d;

    static {
        new Handler(Looper.getMainLooper());
        f17240c = new ArrayList();
        f17241d = new vm.b("AEDefaultCartDataDidUpdate", new w0(4));
    }

    public static EventStatus a(xm.a aVar) {
        AHERuntimeContext aHERuntimeContext;
        g gVarV;
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867887342")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1867887342", new Object[]{aVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1505770353")) {
            iSurgeon2.surgeon$dispatch("-1505770353", new Object[]{f17238a});
        } else {
            IShopCartService serviceInstance = c.getServiceInstance(IShopCartService.class);
            if (serviceInstance != null) {
                HashMap map = new HashMap();
                map.put("siteType", "island");
                JSONObject floatingbarData = serviceInstance.getFloatingbarData(map);
                JSONObject jSONObject = floatingbarData != null ? floatingbarData.getJSONObject("selectedItem") : null;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator it = f17240c.iterator();
                while (it.hasNext()) {
                    AHERootView aHERootView = (AHERootView) ((WeakReference) it.next()).get();
                    if (aHERootView != null) {
                        AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
                        JSONObject data = aHERootView.getData();
                        JSONObject jSONObject2 = data != null ? data.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status) : null;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.put("shoppingCartData", (Object) jSONObject);
                        AHEWidgetNode expandWidgetNode = aHERootView.getExpandWidgetNode();
                        if (expandWidgetNode != null && (aHERuntimeContext = expandWidgetNode.getAHERuntimeContext()) != null && (gVarV = aHERuntimeContext.v()) != null && (aHEngineE = gVarV.e()) != null) {
                            aHEngineE.Q(expandWidgetNode, aHEWidgetRefreshOptionA);
                        }
                    }
                }
            }
        }
        return EventStatus.SUCCESS;
    }

    public final void b(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691133305")) {
            iSurgeon.surgeon$dispatch("-691133305", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView != null) {
            ArrayList arrayList = f17240c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (aHERootView == ((WeakReference) arrayList.get(i10)).get()) {
                    return;
                }
            }
            arrayList.add(new WeakReference(aHERootView));
        }
    }

    public final void c(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1104140320")) {
            iSurgeon.surgeon$dispatch("-1104140320", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView == null) {
            return;
        }
        ArrayList arrayList = f17240c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (aHERootView == ((WeakReference) arrayList.get(i10)).get()) {
                arrayList.remove(i10);
                return;
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763449303")) {
            iSurgeon.surgeon$dispatch("1763449303", new Object[]{this});
        } else {
            if (f17239b) {
                return;
            }
            e.a().b(f17241d);
            f17239b = true;
        }
    }
}
