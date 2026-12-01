package com.aliexpress.module.cart.dynamic_island;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.w;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.dynamic_island.data.AddItemNoticeBean;
import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;
import com.aliexpress.module.cart.dynamic_island.data.IslandBean;
import com.aliexpress.module.cart.dynamic_island.data.IslandControl;
import com.aliexpress.module.cart.dynamic_island.data.IslandPopUp;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.cart.engine.REFRESH_TYPE;
import com.aliexpress.module.cart.engine.data.RenderRequestParam;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.module.shopcart.service.intf.IDynamicIsland;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import com.uc.webview.export.media.MessageID;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u000eJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/module/cart/dynamic_island/DynamicIslandImpl;", "Lcom/aliexpress/module/shopcart/service/intf/IDynamicIsland;", "Lcom/aliexpress/module/cart/engine/CartPersistenceService$a;", "Lcom/aliexpress/service/eventcenter/a;", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/w;", "Lkotlin/l;", FullExecuteInfo.OperationRecorder.OP_ON_START, "()V", MessageID.onDestroy, "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicIslandImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicIslandImpl.kt\ncom/aliexpress/module/cart/dynamic_island/DynamicIslandImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n766#2:365\n857#2,2:366\n1#3:368\n*S KotlinDebug\n*F\n+ 1 DynamicIslandImpl.kt\ncom/aliexpress/module/cart/dynamic_island/DynamicIslandImpl\n*L\n210#1:365\n210#1:366,2\n*E\n"})
public final class DynamicIslandImpl implements IDynamicIsland, CartPersistenceService.a, com.aliexpress.service.eventcenter.a, x, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final a f29253l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f29254m = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f29255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f29256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Handler f29257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AppCompatActivity f29258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final FrameLayout f29259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ANCCartEngine<CartIslandViewModel> f29260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ke.f f29261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public ViewGroup f29262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public vl0.b f29263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public IslandBean f29264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final b f29265k;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, Boolean> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2090640103") ? (Map) iSurgeon.surgeon$dispatch("-2090640103", new Object[]{this}) : DynamicIslandImpl.f29254m;
        }
    }

    public DynamicIslandImpl(@NotNull Context context, @NotNull Map<String, String> map) {
        Object objM197constructorimpl;
        kotlin.jvm.internal.i.f(context, "context");
        this.f29255a = context;
        this.f29256b = map;
        this.f29257c = new Handler(Looper.getMainLooper());
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        this.f29258d = appCompatActivity;
        this.f29259e = new FrameLayout(context);
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        ISurgeon iSurgeon = $surgeonFlag;
        ke.f aVar2 = InstrumentAPI.support(iSurgeon, "-23490035") ? (ke.f) iSurgeon.surgeon$dispatch("-23490035", new Object[]{this}) : new com.aliexpress.module.cart.dynamic_island.a(this);
        this.f29261g = aVar2;
        ANCCartEngine<CartIslandViewModel> aNCCartEngine = new ANCCartEngine<>(appCompatActivity, aVar, CartPersistenceService.f29308a.D(this), aVar2, CartIslandViewModel.class, true);
        this.f29260f = aNCCartEngine;
        aNCCartEngine.c().put("hostPage", h());
        aNCCartEngine.u(new RenderRequestParam());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1081335457")) {
            iSurgeon2.surgeon$dispatch("1081335457", new Object[]{this});
        } else {
            EventCenter.b().e(this, EventType.build(CartEventConstants.ShopCart.CART_EVENT, 3001), EventType.build(CartEventConstants.ShopCart.CART_EVENT, 3002));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1052263179")) {
            iSurgeon3.surgeon$dispatch("-1052263179", new Object[]{this});
            return;
        }
        try {
            this.f29265k = new b(this);
            e0<wl0.c> e0VarM1 = ((CartIslandViewModel) aNCCartEngine.s()).M1();
            b bVar = this.f29265k;
            kotlin.jvm.internal.i.c(bVar);
            e0VarM1.g(bVar);
            ((CartIslandViewModel) aNCCartEngine.s()).c1().f(this, new c(this));
            appCompatActivity.getLifecycle().a(this);
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
        if (thM200exceptionOrNullimpl == null) {
            return;
        }
        com.aliexpress.service.utils.l.d("DynamicIslandImpl", thM200exceptionOrNullimpl, new Object[0]);
    }

    public static void a(DynamicIslandImpl$initIslandBarView$3 dynamicIslandImpl$initIslandBarView$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384092061")) {
            iSurgeon.surgeon$dispatch("384092061", new Object[]{dynamicIslandImpl$initIslandBarView$3});
        } else {
            dynamicIslandImpl$initIslandBarView$3.invoke();
        }
    }

    public static void b(DynamicIslandImpl$initIslandBarView$3 dynamicIslandImpl$initIslandBarView$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169433269")) {
            iSurgeon.surgeon$dispatch("-169433269", new Object[]{dynamicIslandImpl$initIslandBarView$3});
        } else {
            dynamicIslandImpl$initIslandBarView$3.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a9 A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01bc A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d9 A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f5 A[Catch: all -> 0x01e5, TRY_ENTER, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0206 A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02af  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9 A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0192  */
    /* JADX WARN: Code duplicated, block: B:99:0x019b A[Catch: all -> 0x01e5, TryCatch #4 {all -> 0x01e5, blocks: (B:71:0x0128, B:93:0x0184, B:94:0x018c, B:97:0x0193, B:99:0x019b, B:101:0x01a9, B:112:0x01d9, B:114:0x01dd, B:116:0x01e1, B:120:0x01e9, B:123:0x01f5, B:126:0x0212, B:128:0x0218, B:130:0x021c, B:133:0x0223, B:138:0x0255, B:143:0x028b, B:154:0x02be, B:142:0x0284, B:137:0x024e, B:144:0x0297, B:146:0x02a0, B:148:0x02a4, B:150:0x02aa, B:152:0x02b1, B:124:0x0206, B:102:0x01bc, B:104:0x01c4, B:106:0x01cc, B:153:0x02b9, B:139:0x025d, B:134:0x022f), top: B:187:0x0128, inners: #2, #5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl$dealNoticeDialog$1$2$2] */
    public static final void c(final DynamicIslandImpl dynamicIslandImpl, final IslandBean islandBean) {
        l lVar;
        IslandBean islandBean2;
        char c12;
        Object objM197constructorimpl;
        String str;
        Object obj;
        String strH;
        ISurgeon iSurgeon;
        boolean zBooleanValue;
        AddItemNoticeBean addItemNoticeBean;
        String str2;
        ISurgeon iSurgeon2;
        boolean zSupport;
        LinkedHashMap linkedHashMap;
        boolean zA;
        IslandControl islandControl;
        long jLongValue;
        String str3;
        Long lC;
        IslandPopUp islandPopUp;
        vl0.b bVar;
        AddItemNoticeBean addItemNoticeBean2;
        IslandAtmos islandAtmos;
        IslandBean islandBean3;
        String str4;
        Long lC2;
        ArrayList<IslandAtmos> arrayList;
        int i12 = 3;
        int i13 = 2;
        dynamicIslandImpl.getClass();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-382074227")) {
            iSurgeon3.surgeon$dispatch("-382074227", new Object[]{dynamicIslandImpl, islandBean});
            return;
        }
        if (islandBean == null || (islandBean.addItemNotice == null && ((arrayList = islandBean.islandAtmos) == null || arrayList.isEmpty()))) {
            ViewGroup viewGroup = dynamicIslandImpl.f29262h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            try {
                vl0.b bVar2 = dynamicIslandImpl.f29263i;
                if (bVar2 != null) {
                    bVar2.t();
                    lVar = l.f58020a;
                } else {
                    lVar = null;
                }
                Result.m197constructorimpl(lVar);
                return;
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        FrameLayout frameLayout = dynamicIslandImpl.f29259e;
        if (frameLayout.getChildCount() == 0) {
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            ViewGroup viewGroup2 = dynamicIslandImpl.f29262h;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ol0.e.a(40));
            layoutParams.gravity = 17;
            layoutParams.setMarginStart(ol0.e.a(18));
            layoutParams.setMarginEnd(ol0.e.a(18));
            l lVar2 = l.f58020a;
            frameLayout.addView(viewGroup2, layoutParams);
        }
        final kv1.a<l> aVar = new kv1.a<l>() { // from class: com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl$initIslandBarView$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-920736072")) {
                    iSurgeon4.surgeon$dispatch("-920736072", new Object[]{this});
                    return;
                }
                IslandViewHolder islandViewHolderF = this.this$0.f();
                if (islandViewHolderF != null) {
                    IslandBean islandBean4 = islandBean;
                    islandViewHolderF.e(islandBean4.islandAtmos, islandBean4.islandControl, true);
                }
            }
        };
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "167895664")) {
            iSurgeon4.surgeon$dispatch("167895664", new Object[]{dynamicIslandImpl, islandBean, aVar});
            return;
        }
        AppCompatActivity appCompatActivity = dynamicIslandImpl.f29258d;
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        AddItemNoticeBean addItemNoticeBean3 = islandBean.addItemNotice;
        if (addItemNoticeBean3 == null) {
            aVar.invoke();
            return;
        }
        IslandAtmos islandAtmos2 = addItemNoticeBean3.addItemIsland;
        Handler handler = dynamicIslandImpl.f29257c;
        if (islandAtmos2 != null && addItemNoticeBean3.addItemPopUp == null && ((islandBean3 = dynamicIslandImpl.f29264j) == null || !islandBean3.isFromCache)) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1512939004")) {
                iSurgeon5.surgeon$dispatch("-1512939004", new Object[]{dynamicIslandImpl, islandBean, aVar});
                return;
            }
            vl0.b bVar3 = dynamicIslandImpl.f29263i;
            if (bVar3 != null) {
                AddItemNoticeBean addItemNoticeBean4 = islandBean.addItemNotice;
                bVar3.e(wy1.d.w(q.b(addItemNoticeBean4 != null ? addItemNoticeBean4.addItemIsland : null)), islandBean.islandControl, false);
            }
            ba0.h hVar = new ba0.h(aVar, i12);
            IslandControl islandControl2 = islandBean.islandControl;
            handler.postDelayed(hVar, ((islandControl2 == null || (str4 = islandControl2.showDuration) == null || (lC2 = ol0.e.c(str4)) == null) ? 3L : lC2.longValue()) * ((long) 1000));
            return;
        }
        if (islandAtmos2 == null || addItemNoticeBean3.addItemPopUp == null || ((islandBean2 = dynamicIslandImpl.f29264j) != null && islandBean2.isFromCache)) {
            aVar.invoke();
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-65607699")) {
            iSurgeon6.surgeon$dispatch("-65607699", new Object[]{dynamicIslandImpl, aVar, islandBean});
        } else {
            try {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                kotlin.jvm.internal.i.e(supportFragmentManager, "activity.supportFragmentManager");
                try {
                    List<Fragment> listF = supportFragmentManager.f3002c.f();
                    kotlin.jvm.internal.i.e(listF, "fragmentManager.fragments");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listF) {
                        c12 = 1;
                        try {
                            if (((Fragment) obj2).isVisible()) {
                                arrayList2.add(obj2);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th));
                            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                                objM197constructorimpl = null;
                            }
                            str = (String) objM197constructorimpl;
                            if (dynamicIslandImpl.i(appCompatActivity)) {
                                aVar.invoke();
                                obj = l.f58020a;
                                Result.m197constructorimpl(obj);
                            } else {
                                strH = dynamicIslandImpl.h();
                                iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-1767934431")) {
                                    Object[] objArr = new Object[3];
                                    objArr[0] = dynamicIslandImpl;
                                    objArr[c12] = strH;
                                    objArr[2] = str;
                                    zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-1767934431", objArr)).booleanValue();
                                } else {
                                    zBooleanValue = kotlin.jvm.internal.i.a(strH, "ChoiceTab") ? true : true;
                                }
                                if (zBooleanValue) {
                                    aVar.invoke();
                                    obj = l.f58020a;
                                    Result.m197constructorimpl(obj);
                                } else {
                                    addItemNoticeBean = islandBean.addItemNotice;
                                    if (addItemNoticeBean != null) {
                                        str2 = null;
                                    } else {
                                        str2 = null;
                                    }
                                    iSurgeon2 = $surgeonFlag;
                                    zSupport = InstrumentAPI.support(iSurgeon2, "585647379");
                                    linkedHashMap = f29254m;
                                    if (zSupport) {
                                        Object[] objArr2 = new Object[2];
                                        objArr2[0] = dynamicIslandImpl;
                                        objArr2[c12] = str2;
                                        zA = ((Boolean) iSurgeon2.surgeon$dispatch("585647379", objArr2)).booleanValue();
                                    } else {
                                        zA = kotlin.jvm.internal.i.a(linkedHashMap.get(str2), Boolean.TRUE);
                                    }
                                    if (zA) {
                                    }
                                    aa0.w wVar = new aa0.w(aVar, i13);
                                    islandControl = islandBean.islandControl;
                                    if (islandControl != null) {
                                        jLongValue = 3;
                                    } else {
                                        jLongValue = 3;
                                    }
                                    long j12 = 1000;
                                    handler.postDelayed(wVar, (jLongValue * j12) - j12);
                                }
                            }
                            bVar = dynamicIslandImpl.f29263i;
                            if (bVar != null) {
                                addItemNoticeBean2 = islandBean.addItemNotice;
                                if (addItemNoticeBean2 != null) {
                                    islandAtmos = addItemNoticeBean2.addItemIsland;
                                } else {
                                    islandAtmos = null;
                                }
                                bVar.e(wy1.d.w(q.b(islandAtmos)), islandBean.islandControl, false);
                            }
                        }
                    }
                    c12 = 1;
                    Object obj3 = arrayList2.get(0);
                    AEBasicFragment aEBasicFragment = obj3 instanceof AEBasicFragment ? (AEBasicFragment) obj3 : null;
                    objM197constructorimpl = Result.m197constructorimpl(aEBasicFragment != null ? aEBasicFragment.getPage() : null);
                } catch (Throwable th4) {
                    th = th4;
                    c12 = 1;
                }
                if (Result.m203isFailureimpl(objM197constructorimpl)) {
                    objM197constructorimpl = null;
                }
                str = (String) objM197constructorimpl;
                if (dynamicIslandImpl.i(appCompatActivity)) {
                    strH = dynamicIslandImpl.h();
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1767934431")) {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = dynamicIslandImpl;
                        objArr3[c12] = strH;
                        objArr3[2] = str;
                        zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-1767934431", objArr3)).booleanValue();
                    } else if ((kotlin.jvm.internal.i.a(strH, "ChoiceTab") && !kotlin.jvm.internal.i.a(strH, "Home")) || kotlin.jvm.internal.i.a(str, strH)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        aVar.invoke();
                        obj = l.f58020a;
                        Result.m197constructorimpl(obj);
                    } else {
                        addItemNoticeBean = islandBean.addItemNotice;
                        if (addItemNoticeBean != null || (islandPopUp = addItemNoticeBean.addItemPopUp) == null) {
                            str2 = null;
                        } else {
                            str2 = islandPopUp.popUpId;
                        }
                        iSurgeon2 = $surgeonFlag;
                        zSupport = InstrumentAPI.support(iSurgeon2, "585647379");
                        linkedHashMap = f29254m;
                        if (zSupport) {
                            Object[] objArr4 = new Object[2];
                            objArr4[0] = dynamicIslandImpl;
                            objArr4[c12] = str2;
                            zA = ((Boolean) iSurgeon2.surgeon$dispatch("585647379", objArr4)).booleanValue();
                        } else {
                            zA = kotlin.jvm.internal.i.a(linkedHashMap.get(str2), Boolean.TRUE);
                        }
                        if (!zA || supportFragmentManager.M() || supportFragmentManager.I || appCompatActivity.isDestroyed()) {
                            aa0.w wVar2 = new aa0.w(aVar, i13);
                            islandControl = islandBean.islandControl;
                            if (islandControl != null || (str3 = islandControl.showDuration) == null || (lC = ol0.e.c(str3)) == null) {
                                jLongValue = 3;
                            } else {
                                jLongValue = lC.longValue();
                            }
                            long j13 = 1000;
                            handler.postDelayed(wVar2, (jLongValue * j13) - j13);
                        } else {
                            vl0.a aVarA = vl0.a.f71557k.a(islandBean, dynamicIslandImpl.f29256b, dynamicIslandImpl.j());
                            try {
                                int[] iArr = new int[2];
                                frameLayout.getLocationOnScreen(iArr);
                                aVarA.N2(aVarA.getParams().get("hostPage"), iArr[c12]);
                                Result.m197constructorimpl(l.f58020a);
                            } catch (Throwable th5) {
                                Result.m197constructorimpl(kotlin.g.a(th5));
                            }
                            aVarA.O2(new kv1.a<l>() { // from class: com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl$dealNoticeDialog$1$2$2
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kv1.a
                                public /* bridge */ /* synthetic */ l invoke() {
                                    invoke2();
                                    return l.f58020a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    ISurgeon iSurgeon7 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon7, "408007529")) {
                                        iSurgeon7.surgeon$dispatch("408007529", new Object[]{this});
                                    } else {
                                        aVar.invoke();
                                    }
                                }
                            });
                            try {
                                ke.f fVar = dynamicIslandImpl.f29261g;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.putAll(aVarA.getParams());
                                l lVar3 = l.f58020a;
                                ol0.c.d(fVar, "Show_island_popover", linkedHashMap2, null, null, 24);
                                Result.m197constructorimpl(l.f58020a);
                            } catch (Throwable th6) {
                                Result.m197constructorimpl(kotlin.g.a(th6));
                            }
                            aVarA.show(supportFragmentManager, "showIslandWindow");
                            linkedHashMap.put(str2, Boolean.TRUE);
                            obj = aVarA;
                            Result.m197constructorimpl(obj);
                        }
                    }
                } else {
                    aVar.invoke();
                    obj = l.f58020a;
                    Result.m197constructorimpl(obj);
                }
            } catch (Throwable th7) {
                Result.m197constructorimpl(kotlin.g.a(th7));
            }
        }
        bVar = dynamicIslandImpl.f29263i;
        if (bVar != null) {
            addItemNoticeBean2 = islandBean.addItemNotice;
            if (addItemNoticeBean2 != null) {
                islandAtmos = addItemNoticeBean2.addItemIsland;
            } else {
                islandAtmos = null;
            }
            bVar.e(wy1.d.w(q.b(islandAtmos)), islandBean.islandControl, false);
        }
    }

    public static final void d(DynamicIslandImpl dynamicIslandImpl) {
        LayoutTransition layoutTransition;
        dynamicIslandImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716005144")) {
            iSurgeon.surgeon$dispatch("-1716005144", new Object[]{dynamicIslandImpl});
            return;
        }
        if (dynamicIslandImpl.f29263i == null || dynamicIslandImpl.f29262h == null) {
            Context context = dynamicIslandImpl.f29255a;
            View viewInflate = LayoutInflater.from(context).inflate(2131560256, (ViewGroup) null, false);
            kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            dynamicIslandImpl.f29262h = viewGroup;
            viewGroup.setLayoutDirection(com.aliexpress.service.utils.a.p(context) ? 1 : 0);
            ViewGroup viewGroup2 = dynamicIslandImpl.f29262h;
            kotlin.jvm.internal.i.c(viewGroup2);
            dynamicIslandImpl.f29263i = new vl0.b(viewGroup2, dynamicIslandImpl.j(), dynamicIslandImpl.f29261g, dynamicIslandImpl.f29256b);
            ViewGroup viewGroup3 = dynamicIslandImpl.f29262h;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = dynamicIslandImpl.f29262h;
            if (viewGroup4 != null) {
                viewGroup4.setTag("tag_dynamic_island");
            }
            ViewGroup viewGroup5 = dynamicIslandImpl.f29262h;
            if (viewGroup5 == null || (layoutTransition = viewGroup5.getLayoutTransition()) == null) {
                return;
            }
            layoutTransition.setDuration(400L);
        }
    }

    @NotNull
    public final Context e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662773965") ? (Context) iSurgeon.surgeon$dispatch("662773965", new Object[]{this}) : this.f29255a;
    }

    @Nullable
    public final IslandViewHolder f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1803816609") ? (IslandViewHolder) iSurgeon.surgeon$dispatch("1803816609", new Object[]{this}) : this.f29263i;
    }

    @Nullable
    public final IslandBean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657279891") ? (IslandBean) iSurgeon.surgeon$dispatch("1657279891", new Object[]{this}) : this.f29264j;
    }

    @Override // androidx.p004lifecycle.x
    @NotNull
    public final Lifecycle getLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092142828")) {
            return (Lifecycle) iSurgeon.surgeon$dispatch("2092142828", new Object[]{this});
        }
        Lifecycle lifecycle = this.f29258d.getLifecycle();
        kotlin.jvm.internal.i.e(lifecycle, "activity.lifecycle");
        return lifecycle;
    }

    @Override // com.aliexpress.module.shopcart.service.intf.IFloatingbar
    @NotNull
    public final View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "999630243") ? (View) iSurgeon.surgeon$dispatch("999630243", new Object[]{this}) : this.f29259e;
    }

    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294802823")) {
            return (String) iSurgeon.surgeon$dispatch("-294802823", new Object[]{this});
        }
        String str = this.f29256b.get("hostPage");
        if (kotlin.jvm.internal.i.a(str, "choice")) {
            return "ChoiceTab";
        }
        return kotlin.jvm.internal.i.a(str, "homePage") ? "Home" : "";
    }

    public final boolean i(AppCompatActivity appCompatActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540490067")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-540490067", new Object[]{this, appCompatActivity})).booleanValue();
        }
        try {
            return kotlin.jvm.internal.i.a(this.f29256b.get("hostPage"), CartConst.PAGE_FROM_ADDON) && !appCompatActivity.getLifecycle().b().isAtLeast(Lifecycle.State.RESUMED);
        } catch (Throwable th2) {
            if (s6.a.a(th2) == null) {
                throw new KotlinNothingValueException();
            }
        }
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922574568")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1922574568", new Object[]{this})).booleanValue();
        }
        Map<String, String> map = this.f29256b;
        return kotlin.jvm.internal.i.a(map.get("hostPage"), "mergeOrder") || kotlin.jvm.internal.i.a(map.get("hostPage"), CartConst.PAGE_FROM_ADDON);
    }

    public final void k(@Nullable IslandBean islandBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6112413")) {
            iSurgeon.surgeon$dispatch("6112413", new Object[]{this, islandBean});
        } else {
            this.f29264j = islandBean;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        b bVar = this.f29265k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457952799")) {
            iSurgeon.surgeon$dispatch("-1457952799", new Object[]{this});
            return;
        }
        if (bVar != null) {
            try {
                e0<wl0.c> e0VarM1 = ((CartIslandViewModel) this.f29260f.s()).M1();
                kotlin.jvm.internal.i.c(bVar);
                e0VarM1.k(bVar);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
                return;
            }
        }
        l lVar = null;
        this.f29257c.removeCallbacksAndMessages(null);
        vl0.b bVar2 = this.f29263i;
        if (bVar2 != null) {
            bVar2.h();
            lVar = l.f58020a;
        }
        Result.m197constructorimpl(lVar);
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902133395")) {
            iSurgeon.surgeon$dispatch("-902133395", new Object[]{this, event});
            return;
        }
        if (event != null && kotlin.jvm.internal.i.a(event.getEventName(), CartEventConstants.ShopCart.CART_EVENT)) {
            int eventId = event.getEventId();
            if (eventId == 3001 || eventId == 3002) {
                ANCCartEngine<CartIslandViewModel> aNCCartEngine = this.f29260f;
                ((CartIslandViewModel) aNCCartEngine.s()).Q1();
                com.aliexpress.module.cart.anc.engine.e.x1(aNCCartEngine.s(), REFRESH_TYPE.NONE, true, null, 12);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        vl0.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1269531655")) {
            iSurgeon.surgeon$dispatch("-1269531655", new Object[]{this});
            return;
        }
        IslandBean islandBean = this.f29264j;
        if (islandBean == null || (bVar = this.f29263i) == null) {
            return;
        }
        ArrayList<IslandAtmos> arrayList = islandBean.islandAtmos;
        kotlin.jvm.internal.i.c(islandBean);
        bVar.e(arrayList, islandBean.islandControl, true);
    }

    @Override // com.aliexpress.module.cart.engine.CartPersistenceService.a
    @NotNull
    public final Map<String, String> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62531413") ? (Map) iSurgeon.surgeon$dispatch("62531413", new Object[]{this}) : this.f29256b;
    }
}
