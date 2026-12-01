package com.aliexpress.android.aeaicart.viewmodel.island;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.island.IslandBean;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import t20.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartIslandViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<IslandBean> a = new e0<>();
    public boolean b = true;

    public static final void a(CartIslandViewModel cartIslandViewModel, Map map) {
        Object obj;
        Object next;
        JSONObject fields;
        JSONObject global;
        IGalaxyComponent iGalaxyComponent;
        e0<IslandBean> e0Var = cartIslandViewModel.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795388665")) {
            iSurgeon.surgeon$dispatch("795388665", new Object[]{cartIslandViewModel, map});
            return;
        }
        try {
            Object obj2 = map.get("ultronContext");
            a aVar = obj2 instanceof a ? (a) obj2 : null;
            if (aVar == null) {
                e0Var.j((Object) null);
                return;
            }
            EmptyList emptyListC = aVar.c();
            if (emptyListC == null) {
                emptyListC = EmptyList.INSTANCE;
            }
            Iterator<T> it = ((Iterable) emptyListC).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                iGalaxyComponent = (IGalaxyComponent) next;
                if (i.a(iGalaxyComponent.getTag(), "cart_island")) {
                    break;
                }
            } while (!i.a(iGalaxyComponent.getType(), "cart_island"));
            IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) next;
            if (iGalaxyComponent2 == null) {
                e0Var.j((Object) null);
                return;
            }
            JSONObject fields2 = iGalaxyComponent2.getFields();
            IslandBean islandBean = fields2 != null ? (IslandBean) fields2.toJavaObject(IslandBean.class) : null;
            if (islandBean != null) {
                islandBean.isFromCache = cartIslandViewModel.b;
            }
            Object obj3 = map.get("ultronContext");
            a aVar2 = obj3 instanceof a ? (a) obj3 : null;
            String string = (aVar2 == null || (global = aVar2.getGlobal()) == null) ? null : global.getString("customType");
            if (string != null && (fields = iGalaxyComponent2.getFields()) != null) {
                fields.put("customType", string);
            }
            e0Var.j(islandBean);
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                com.aliexpress.service.utils.l.b("CartIslandVM", "parseAndPost error", th, new Object[0]);
                e0Var.j((Object) null);
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public static final void b(CartIslandViewModel cartIslandViewModel, Throwable th) {
        cartIslandViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879969883")) {
            iSurgeon.surgeon$dispatch("879969883", new Object[]{cartIslandViewModel, th});
            return;
        }
        try {
            String message = th.getMessage();
            if (message == null) {
                message = "unknown";
            }
            ke.i.H("Page_IslandCart", "IslandRenderFailure", "Cart", i0.k(new Pair[]{new Pair("errMsg", message)}));
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public static final void c(CartIslandViewModel cartIslandViewModel) {
        cartIslandViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214854849")) {
            iSurgeon.surgeon$dispatch("214854849", new Object[]{cartIslandViewModel});
            return;
        }
        try {
            ke.i.H("Page_IslandCart", "IslandRenderSuccess", "Cart", new LinkedHashMap());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final e0<IslandBean> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1169996133") ? (e0) iSurgeon.surgeon$dispatch("-1169996133", new Object[]{this}) : this.a;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941474880")) {
            iSurgeon.surgeon$dispatch("941474880", new Object[]{this});
        } else {
            com.aliexpress.android.aeaicart.repo.repository.a.a.p(CartScene.Island.INSTANCE, null, new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.island.CartIslandViewModel$loadData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map<String, ? extends Object>) obj);
                    return l.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1714106758")) {
                        iSurgeon2.surgeon$dispatch("1714106758", new Object[]{this, map});
                        return;
                    }
                    i.f(map, "result");
                    CartIslandViewModel.a(this.this$0, map);
                    CartIslandViewModel.c(this.this$0);
                }
            }, new kv1.l<Throwable, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.island.CartIslandViewModel$loadData$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return l.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-969490121")) {
                        iSurgeon2.surgeon$dispatch("-969490121", new Object[]{this, th});
                        return;
                    }
                    i.f(th, "throwable");
                    com.aliexpress.service.utils.l.c("CartIslandVM", i.a.a(th, new StringBuilder("loadData failure: ")), new Object[0]);
                    CartIslandViewModel.b(this.this$0, th);
                }
            });
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321532193")) {
            iSurgeon.surgeon$dispatch("-321532193", new Object[]{this});
        } else {
            this.b = false;
            e();
        }
    }
}
