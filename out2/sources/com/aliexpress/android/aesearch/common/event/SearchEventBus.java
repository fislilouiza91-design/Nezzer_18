package com.aliexpress.android.aesearch.common.event;

import ag0.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.k1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.z1;
import ky.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchEventBus {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HashMap<String, k1<Object>> a = new HashMap<>();

    @NotNull
    public final HashMap<Object, ArrayList<a>> b = new HashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final z1 b;

        public a(@NotNull String str, @NotNull z1 z1Var) {
            this.a = str;
            this.b = z1Var;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1741026757") ? (String) iSurgeon.surgeon$dispatch("-1741026757", new Object[]{this}) : this.a;
        }

        @NotNull
        public final i1 b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "45819159") ? (i1) iSurgeon.surgeon$dispatch("45819159", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1873494859")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1873494859", new Object[]{this, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "2131933804") ? ((Integer) iSurgeon.surgeon$dispatch("2131933804", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1132089576")) {
                return (String) iSurgeon.surgeon$dispatch("-1132089576", new Object[]{this});
            }
            return "Subscription(eventName=" + this.a + ", job=" + this.b + ')';
        }
    }

    public static final void a(SearchEventBus searchEventBus, String str, Object obj, Exception exc) {
        searchEventBus.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948619025")) {
            iSurgeon.surgeon$dispatch("-948619025", new Object[]{searchEventBus, str, obj, exc});
            return;
        }
        StringBuilder sbC = i.c("event=", str, ", observer=", obj.getClass().getSimpleName(), ", error=");
        sbC.append(exc.getMessage());
        qx.a.a.a("Page_ProductList", "80002", sbC.toString(), null);
    }

    public final k1<Object> b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456660891")) {
            return (k1) iSurgeon.surgeon$dispatch("456660891", new Object[]{this, str});
        }
        HashMap<String, k1<Object>> map = this.a;
        q1 q1VarA = map.get(str);
        if (q1VarA == null) {
            q1VarA = r1.a(16, 5);
            map.put(str, q1VarA);
        }
        return (k1) q1VarA;
    }

    public final void c(@Nullable Object obj, @NotNull String str) {
        String simpleName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812436370")) {
            iSurgeon.surgeon$dispatch("-1812436370", new Object[]{this, str, obj});
            return;
        }
        kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(b.a("EventBus"));
            sb.append(": ");
            if (obj != null) {
                try {
                    simpleName = obj.toString();
                } catch (Throwable unused) {
                    simpleName = obj.getClass().getSimpleName();
                }
            } else {
                simpleName = null;
            }
            StringBuilder sb2 = new StringBuilder("publish: ");
            sb2.append(str);
            sb2.append(simpleName != null ? ", data=".concat(simpleName) : InitSecurityBridge.BLANK_STRING);
            sb.append(sb2.toString());
            System.out.println((Object) sb.toString());
        }
        k1<Object> k1Var = this.a.get(str);
        if (k1Var != null) {
            k1Var.a(obj);
        }
    }

    public final void d(@NotNull String str, @NotNull Object obj, @NotNull e0 e0Var, @NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115466173")) {
            iSurgeon.surgeon$dispatch("2115466173", new Object[]{this, str, obj, e0Var, aVar});
        } else {
            kotlin.jvm.internal.i.f(e0Var, "scope");
            f(obj, str, e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b(str), new SearchEventBus$subscribe$job$2(aVar, this, str, obj, null)), e0Var));
        }
    }

    public final <T> void e(@NotNull String str, @NotNull Object obj, @NotNull e0 e0Var, @NotNull kv1.l<? super T, l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115495964")) {
            iSurgeon.surgeon$dispatch("2115495964", new Object[]{this, str, obj, e0Var, lVar});
        } else {
            kotlin.jvm.internal.i.f(e0Var, "scope");
            f(obj, str, e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b(str), new SearchEventBus$subscribe$job$1(lVar, this, str, obj, null)), e0Var));
        }
    }

    public final void f(Object obj, String str, z1 z1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597737533")) {
            iSurgeon.surgeon$dispatch("-1597737533", new Object[]{this, obj, str, z1Var});
            return;
        }
        HashMap<Object, ArrayList<a>> map = this.b;
        ArrayList<a> arrayList = map.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(obj, arrayList);
        }
        arrayList.add(new a(str, z1Var));
    }

    public final void g(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830079252")) {
            iSurgeon.surgeon$dispatch("-1830079252", new Object[]{this, obj, "event_search_data_received"});
            return;
        }
        kotlin.jvm.internal.i.f(obj, "observer");
        HashMap<Object, ArrayList<a>> map = this.b;
        ArrayList<a> arrayList = map.get(obj);
        if (arrayList == null) {
            return;
        }
        Iterator<a> it = arrayList.iterator();
        kotlin.jvm.internal.i.e(it, "list.iterator()");
        while (it.hasNext()) {
            a next = it.next();
            kotlin.jvm.internal.i.e(next, "iter.next()");
            a aVar = next;
            if (kotlin.jvm.internal.i.a(aVar.a(), "event_search_data_received")) {
                aVar.b().f((CancellationException) null);
                it.remove();
            }
        }
        if (arrayList.isEmpty()) {
            map.remove(obj);
        }
    }

    public final void h(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453653503")) {
            iSurgeon.surgeon$dispatch("453653503", new Object[]{this, obj});
            return;
        }
        kotlin.jvm.internal.i.f(obj, "observer");
        ArrayList<a> arrayListRemove = this.b.remove(obj);
        if (arrayListRemove != null) {
            Iterator<T> it = arrayListRemove.iterator();
            while (it.hasNext()) {
                ((a) it.next()).b().f((CancellationException) null);
            }
        }
    }
}
