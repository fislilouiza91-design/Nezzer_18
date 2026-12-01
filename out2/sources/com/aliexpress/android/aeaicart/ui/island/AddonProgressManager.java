package com.aliexpress.android.aeaicart.ui.island;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;
import com.aliexpress.android.aeaicart.usecase.r;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\bJ\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/island/AddonProgressManager;", "Lcom/aliexpress/service/eventcenter/a;", "Landroidx/lifecycle/v;", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddonProgressManager implements com.aliexpress.service.eventcenter.a, v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public static final HashMap<String, WeakReference<AddonProgressManager>> i = new HashMap<>();

    @NotNull
    public final Context a;

    @NotNull
    public final Map<String, String> b;

    @Nullable
    public IShopCartService.IAddonViewListener c;

    @NotNull
    public final String d;

    @Nullable
    public final String e;

    @NotNull
    public final AppCompatActivity f;

    @Nullable
    public View g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final void a(@NotNull Context context, @NotNull Map map, @Nullable IShopCartService.IAddonViewListener iAddonViewListener) {
            AddonProgressManager addonProgressManager;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1372935448")) {
                return;
            }
            if (context instanceof AppCompatActivity) {
                StringBuilder sb = new StringBuilder();
                sb.append(context.hashCode());
                sb.append(map);
                String string = sb.toString();
                HashMap<String, WeakReference<AddonProgressManager>> map2 = AddonProgressManager.i;
                WeakReference<AddonProgressManager> weakReference = map2.get(string);
                if (weakReference != null && (addonProgressManager = weakReference.get()) != null) {
                    addonProgressManager.b();
                }
                map2.remove(string);
                map2.put(string, new WeakReference<>(new AddonProgressManager(context, map, iAddonViewListener)));
            }
        }
    }

    public AddonProgressManager(@NotNull Context context, @NotNull Map<String, String> map, @Nullable IShopCartService.IAddonViewListener iAddonViewListener) {
        this.a = context;
        this.b = map;
        this.c = iAddonViewListener;
        String str = map.get("hostPage");
        this.d = str == null ? InitSecurityBridge.BLANK_STRING : str;
        this.e = map.get("style");
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        this.f = appCompatActivity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061398500")) {
            iSurgeon.surgeon$dispatch("2061398500", new Object[]{this});
        } else {
            EventCenter.b().e(this, new EventType[]{EventType.build("CartEvent", 3001), EventType.build("CartEvent", 3002)});
        }
        appCompatActivity.getLifecycle().a(this);
        if (com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.Default.INSTANCE) == null) {
            IShopCartService.IAddonViewListener iAddonViewListener2 = this.c;
            if (iAddonViewListener2 != null) {
                iAddonViewListener2.onRemoveView((View) null);
                return;
            }
            return;
        }
        try {
            a();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void a() {
        IGalaxyComponent iGalaxyComponent;
        JSONArray jSONArray;
        JSONObject fields;
        JSONObject fields2;
        List<IGalaxyComponent> listC;
        Object next;
        List<IGalaxyComponent> listC2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863762348")) {
            iSurgeon.surgeon$dispatch("863762348", new Object[]{this});
            return;
        }
        Map<String, Object> mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.Default.INSTANCE);
        Object obj = mapA != null ? mapA.get("ultronContext") : null;
        t20.a aVar = obj instanceof t20.a ? (t20.a) obj : null;
        if (aVar != null && (listC2 = aVar.c()) != null) {
            listC2.size();
        }
        if (aVar == null || (listC = aVar.c()) == null) {
            iGalaxyComponent = null;
        } else {
            Iterator<T> it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((IGalaxyComponent) next).getType(), "cart_island"));
            iGalaxyComponent = (IGalaxyComponent) next;
        }
        Objects.toString((iGalaxyComponent == null || (fields2 = iGalaxyComponent.getFields()) == null) ? null : fields2.keySet());
        Object obj2 = (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.get("fusionGuideAtmos");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map == null) {
            c(null);
            return;
        }
        Object obj3 = map.get("actionEnrich");
        Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
        Object obj4 = map2 != null ? map2.get("showScene") : null;
        List list = obj4 instanceof List ? (List) obj4 : null;
        Objects.toString(list);
        String str = this.d;
        if (list != null) {
            y.A(list, str);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty() || !list.contains(str)) {
            c(null);
            return;
        }
        JSONObject jSONObject = new JSONObject(map);
        JSONObject jSONObject2 = jSONObject.getJSONObject("guideProgressAtmos");
        Objects.toString(jSONObject2 != null ? jSONObject2.keySet() : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("guideProgressAtmos");
        if (jSONObject3 != null && (jSONArray = jSONObject3.getJSONArray("progressAtmosList")) != null) {
            jSONArray.size();
        }
        c(jSONObject);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215073726")) {
            iSurgeon.surgeon$dispatch("215073726", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().f(this);
            this.f.getLifecycle().c(this);
            this.c = null;
            this.g = null;
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(JSONObject jSONObject) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161144176")) {
            iSurgeon.surgeon$dispatch("-161144176", new Object[]{this, jSONObject});
            return;
        }
        View view2 = this.g;
        IShopCartService.IAddonViewListener iAddonViewListener = this.c;
        if (jSONObject == null) {
            if (iAddonViewListener != null) {
                iAddonViewListener.onRemoveView(view2);
            }
            this.g = null;
            return;
        }
        if (view2 != null) {
            d(jSONObject);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1289752686")) {
            view = (View) iSurgeon2.surgeon$dispatch("-1289752686", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(this.a).inflate(2131559433, (ViewGroup) null, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            view = (ViewGroup) viewInflate;
            View viewFindViewById = view.findViewById(2131363969);
            kotlin.jvm.internal.i.d(viewFindViewById, "null cannot be cast to non-null type com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar");
            this.g = (AddonUniProgressBar) viewFindViewById;
        }
        this.g = view;
        d(jSONObject);
        IShopCartService.IAddonViewListener iAddonViewListener2 = this.c;
        if (iAddonViewListener2 != null) {
            iAddonViewListener2.onAddView(view);
        }
        view.getClass();
        view.getWidth();
        view.getHeight();
    }

    public final void d(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802987923")) {
            iSurgeon.surgeon$dispatch("-802987923", new Object[]{this, jSONObject});
            return;
        }
        AppCompatActivity appCompatActivity = this.f;
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        View view = this.g;
        AddonUniProgressBar addonUniProgressBar = view != null ? (AddonUniProgressBar) view.findViewById(2131363969) : null;
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("guideProgressAtmos") : null;
        JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("progressAtmosList") : null;
        if (jSONArray != null) {
            jSONArray.size();
        }
        if (addonUniProgressBar == null || jSONArray == null) {
            return;
        }
        final String strA = AddonUniProgressBar.INSTANCE.a(jSONArray);
        final String str = "island_progress";
        try {
            addonUniProgressBar.updateData(jSONObject, this.d, this.e, r.a.a("island_progress", strA) && !addonUniProgressBar.isAnimating(), new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.ui.island.AddonProgressManager$updateView$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m114invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m114invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1980465523")) {
                        iSurgeon2.surgeon$dispatch("1980465523", new Object[]{this});
                    } else {
                        r.a.b(str, strA);
                    }
                }
            });
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
        addonUniProgressBar.getVisibility();
        Object parent = addonUniProgressBar.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view2.getVisibility();
        }
    }

    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241144432")) {
            iSurgeon.surgeon$dispatch("241144432", new Object[]{this, event});
            return;
        }
        if (event != null && kotlin.jvm.internal.i.a(event.getEventName(), "CartEvent")) {
            int eventId = event.getEventId();
            if (eventId == 3001 || eventId == 3002) {
                a();
            }
        }
    }

    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876681192")) {
            iSurgeon.surgeon$dispatch("-876681192", new Object[]{this, xVar, event});
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            b();
        }
    }
}
