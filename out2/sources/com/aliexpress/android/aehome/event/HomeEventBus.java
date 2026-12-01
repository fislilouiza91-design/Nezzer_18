package com.aliexpress.android.aehome.event;

import androidx.lifecycle.x;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeEventBus {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Lambda a;

        @NotNull
        public final Object b;

        public a(@NotNull Object obj, @NotNull l lVar) {
            this.a = (Lambda) lVar;
            this.b = obj;
        }

        @NotNull
        public final l<Object, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "447959415") ? (l) iSurgeon.surgeon$dispatch("447959415", new Object[]{this}) : this.a;
        }

        @NotNull
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1652173834") ? iSurgeon.surgeon$dispatch("-1652173834", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1045112038")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1045112038", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-713145647") ? ((Integer) iSurgeon.surgeon$dispatch("-713145647", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1222025901")) {
                return (String) iSurgeon.surgeon$dispatch("-1222025901", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Subscription(handler=");
            sb.append(this.a);
            sb.append(", owner=");
            return h.c(sb, this.b, ')');
        }
    }

    public HomeEventBus(@NotNull EventScope eventScope) {
        i.f(eventScope, "scope");
        this.a = new ConcurrentHashMap();
    }

    public final void a(@Nullable Object obj, @NotNull String str) {
        List listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387934483")) {
            iSurgeon.surgeon$dispatch("387934483", new Object[]{this, str, obj});
            return;
        }
        List list = (List) this.a.get(str);
        if (list == null || (listI0 = y.i0(list)) == null) {
            return;
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a().invoke(obj);
        }
    }

    public final void b(@NotNull final String str, @NotNull x xVar, @NotNull l<Object, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469621047")) {
            iSurgeon.surgeon$dispatch("469621047", new Object[]{this, str, xVar, lVar});
            return;
        }
        final a aVar = new a(xVar, lVar);
        ConcurrentHashMap concurrentHashMap = this.a;
        Object arrayList = concurrentHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(aVar);
        xVar.getLifecycle().a(new androidx.lifecycle.i() { // from class: com.aliexpress.android.aehome.event.HomeEventBus$subscribe$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void onCreate(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-141131954")) {
                    iSurgeon2.surgeon$dispatch("-141131954", new Object[]{this, xVar2});
                }
            }

            public final void onDestroy(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1729092904")) {
                    iSurgeon2.surgeon$dispatch("-1729092904", new Object[]{this, xVar2});
                    return;
                }
                List list = (List) this.a.a.get(str);
                if (list != null) {
                    list.remove(aVar);
                }
            }

            public final void onPause(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-821502636")) {
                    iSurgeon2.surgeon$dispatch("-821502636", new Object[]{this, xVar2});
                }
            }

            public final void onResume(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1051149889")) {
                    iSurgeon2.surgeon$dispatch("-1051149889", new Object[]{this, xVar2});
                }
            }

            public final void onStart(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2126334656")) {
                    iSurgeon2.surgeon$dispatch("2126334656", new Object[]{this, xVar2});
                }
            }

            public final void onStop(@NotNull x xVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2065870932")) {
                    iSurgeon2.surgeon$dispatch("2065870932", new Object[]{this, xVar2});
                }
            }
        });
    }

    public final void c(@NotNull String str, @NotNull Object obj, @NotNull l<Object, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-143328130")) {
            iSurgeon.surgeon$dispatch("-143328130", new Object[]{this, str, obj, lVar});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        Object arrayList = concurrentHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(new a(obj, lVar));
    }

    public final void d(@NotNull final Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934628230")) {
            iSurgeon.surgeon$dispatch("-1934628230", new Object[]{this, obj});
            return;
        }
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            v.u((List) it.next(), new l<a, Boolean>() { // from class: com.aliexpress.android.aehome.event.HomeEventBus$unsubscribeAll$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull HomeEventBus.a aVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1521837280")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("-1521837280", new Object[]{this, aVar});
                    }
                    i.f(aVar, "it");
                    return Boolean.valueOf(aVar.b() == obj);
                }
            });
        }
    }
}
