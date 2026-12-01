package f20;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.kr.view.KRLayoutTabItemView;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b a;
    public final ContextWrapper b;
    public final HashMap<Integer, ArrayList<View>> c = new HashMap<>();

    public c(ContextWrapper contextWrapper) {
        this.b = contextWrapper;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064084178")) {
            iSurgeon.surgeon$dispatch("-1064084178", new Object[]{this});
            return;
        }
        synchronized (this.c) {
            this.c.clear();
        }
    }

    public final View b(int i) {
        View viewRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-673608599")) {
            return (View) iSurgeon.surgeon$dispatch("-673608599", new Object[]{this, Integer.valueOf(i)});
        }
        synchronized (this.c) {
            try {
                ArrayList<View> arrayList = this.c.get(Integer.valueOf(i));
                viewRemove = (arrayList == null || arrayList.size() <= 0) ? null : arrayList.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return viewRemove;
    }

    public final void c(int i, w40.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794573185")) {
            iSurgeon.surgeon$dispatch("1794573185", new Object[]{this, Integer.valueOf(i), aVar});
        } else {
            d(i, aVar, 1);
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
    public final void d(int i, w40.a aVar, int i2) {
        View viewA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063724268")) {
            iSurgeon.surgeon$dispatch("1063724268", new Object[]{this, Integer.valueOf(i), aVar, Integer.valueOf(i2), InitSecurityBridge.BLANK_STRING});
            return;
        }
        System.out.println(j.d(i, "inflateView start: resId=", i2, ", count=", ", resName="));
        HashMap<Integer, ArrayList<View>> map = this.c;
        ArrayList<View> arrayList = map.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                b bVar = this.a;
                zq0.j jVar = this.b;
                if (bVar == null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2070824547")) {
                        jVar = (Context) iSurgeon2.surgeon$dispatch("2070824547", new Object[]{this, jVar});
                    } else if (jVar instanceof Application) {
                        jVar = new zq0.j(jVar);
                    }
                    viewA = aVar.a(jVar);
                } else {
                    viewA = bVar.a(jVar, i, aVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
                viewA = null;
            }
            if (viewA != null && !arrayList.contains(viewA)) {
                arrayList.add(viewA);
            }
        }
        map.put(Integer.valueOf(i), arrayList);
        System.out.println(j.d(i, "inflateView end: resId=", i2, ", count=", ", resName="));
    }

    public final void e(KRLayoutTabItemView.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202776670")) {
            iSurgeon.surgeon$dispatch("-202776670", new Object[]{this, 2131559627, aVar, 8});
        } else {
            d(2131559627, aVar, 8);
        }
    }

    public final void f(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437680746")) {
            iSurgeon.surgeon$dispatch("437680746", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }
}
