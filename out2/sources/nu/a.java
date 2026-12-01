package nu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ConcurrentHashMap<Integer, List<View>> b = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<Integer, AtomicInteger> c = new ConcurrentHashMap<>();

    public static View a(a aVar, ViewGroup viewGroup) {
        View viewRemove;
        int size;
        List<View> listPutIfAbsent;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919679156")) {
            return (View) iSurgeon.surgeon$dispatch("919679156", new Object[]{aVar, viewGroup, 2131559527, 4, false});
        }
        ConcurrentHashMap<Integer, List<View>> concurrentHashMap = b;
        List<View> arrayList = concurrentHashMap.get(2131559527);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(2131559527, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        List<View> list = arrayList;
        synchronized (list) {
            viewRemove = !list.isEmpty() ? list.remove(0) : null;
        }
        synchronized (list) {
            size = list.size();
        }
        int i = 4 - size;
        if (i > 0) {
            aVar.b(viewGroup, i);
        }
        return viewRemove;
    }

    public final void b(@NotNull ViewGroup viewGroup, int i) {
        int size;
        Object obj;
        AtomicInteger atomicIntegerPutIfAbsent;
        List<View> listPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177293812")) {
            iSurgeon.surgeon$dispatch("177293812", new Object[]{this, viewGroup, 2131559527, Integer.valueOf(i)});
            return;
        }
        ConcurrentHashMap<Integer, List<View>> concurrentHashMap = b;
        List<View> arrayList = concurrentHashMap.get(2131559527);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(2131559527, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        List<View> list = arrayList;
        ConcurrentHashMap<Integer, AtomicInteger> concurrentHashMap2 = c;
        AtomicInteger atomicInteger = concurrentHashMap2.get(2131559527);
        if (atomicInteger == null && (atomicIntegerPutIfAbsent = concurrentHashMap2.putIfAbsent(2131559527, (atomicInteger = new AtomicInteger(0)))) != null) {
            atomicInteger = atomicIntegerPutIfAbsent;
        }
        AtomicInteger atomicInteger2 = atomicInteger;
        synchronized (list) {
            size = list.size();
        }
        int i2 = atomicInteger2.get();
        if (size + i2 >= i) {
            return;
        }
        int i3 = (i - size) - i2;
        atomicInteger2.addAndGet(i3);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        for (int i4 = 0; i4 < i3; i4++) {
            try {
                obj = Result.constructor-impl(layoutInflaterFrom.inflate(2131559527, viewGroup, false));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                atomicInteger2.addAndGet(-(i3 - i4));
                return;
            }
            View view = (View) obj;
            synchronized (list) {
                i.e(view, "view");
                list.add(view);
            }
            atomicInteger2.decrementAndGet();
        }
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
    public final void c(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754862669")) {
            iSurgeon.surgeon$dispatch("-1754862669", new Object[]{this, aEApp, 2131559527, 4});
        } else {
            i.f(aEApp, "context");
            b(new FrameLayout(aEApp), 4);
        }
    }
}
