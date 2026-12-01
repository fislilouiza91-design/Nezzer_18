package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.event.HomeEventBus;
import com.aliexpress.android.aehome.modules.searchBar.SearchBarModule$wireRendererChain$hub$1;
import com.aliexpress.android.aehome.modules.searchBar.types.RefreshReason;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarRefreshHub {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HomeEventBus a;

    @NotNull
    public final SearchBarModule$wireRendererChain$hub$1 b;

    @NotNull
    public final AtomicBoolean c;

    public SearchBarRefreshHub(@NotNull HomeEventBus homeEventBus, @NotNull SearchBarModule$wireRendererChain$hub$1 searchBarModule$wireRendererChain$hub$1) {
        i.f(homeEventBus, "eventBus");
        this.a = homeEventBus;
        this.b = searchBarModule$wireRendererChain$hub$1;
        this.c = new AtomicBoolean(false);
    }

    public static final void a(SearchBarRefreshHub searchBarRefreshHub, Object obj, RefreshReason refreshReason) {
        Map mapE;
        searchBarRefreshHub.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614551376")) {
            iSurgeon.surgeon$dispatch("-1614551376", new Object[]{searchBarRefreshHub, obj, refreshReason});
            return;
        }
        if (obj instanceof Map) {
            i.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            mapE = (Map) obj;
        } else {
            mapE = obj == null ? i0.e() : h0.b(new Pair("payload", obj));
        }
        searchBarRefreshHub.b.invoke(mapE, refreshReason);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273963061")) {
            iSurgeon.surgeon$dispatch("-273963061", new Object[]{this});
            return;
        }
        l<Object, kotlin.l> lVar = new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m240invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m240invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1816885638")) {
                    iSurgeon2.surgeon$dispatch("1816885638", new Object[]{this, obj});
                } else {
                    SearchBarRefreshHub.a(this.this$0, obj, RefreshReason.ShadingPush);
                }
            }
        };
        HomeEventBus homeEventBus = this.a;
        homeEventBus.c("home.page.searchbar.shading.push", this, lVar);
        homeEventBus.c("home.page.wallet.changed", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m241invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m241invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1828201765")) {
                    iSurgeon2.surgeon$dispatch("1828201765", new Object[]{this, obj});
                } else {
                    SearchBarRefreshHub.a(this.this$0, obj, RefreshReason.WalletChange);
                }
            }
        });
        homeEventBus.c("home.page.message.unread.changed", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m242invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m242invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1839517892")) {
                    iSurgeon2.surgeon$dispatch("1839517892", new Object[]{this, obj});
                } else {
                    SearchBarRefreshHub.a(this.this$0, obj, RefreshReason.MessageChange);
                }
            }
        });
        homeEventBus.c("home.page.shipto.changed", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m243invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m243invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1850834019")) {
                    iSurgeon2.surgeon$dispatch("1850834019", new Object[]{this, obj});
                } else {
                    SearchBarRefreshHub.a(this.this$0, obj, RefreshReason.ShipToChange);
                }
            }
        });
        homeEventBus.c("home.page.login.changed", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m244invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m244invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1862150146")) {
                    iSurgeon2.surgeon$dispatch("1862150146", new Object[]{this, obj});
                } else {
                    SearchBarRefreshHub.a(this.this$0, obj, RefreshReason.LoginChange);
                }
            }
        });
        homeEventBus.c("home.page.data.received", this, new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.searchBar.viewmodel.SearchBarRefreshHub$attach$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m245invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m245invoke(@Nullable Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1873466273")) {
                    iSurgeon2.surgeon$dispatch("1873466273", new Object[]{this, obj});
                } else if (this.this$0.c.compareAndSet(false, true)) {
                    invoke(i0.e(), RefreshReason.AppearRefresh);
                }
            }
        });
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773710403")) {
            iSurgeon.surgeon$dispatch("-1773710403", new Object[]{this});
        } else {
            this.a.d(this);
        }
    }
}
