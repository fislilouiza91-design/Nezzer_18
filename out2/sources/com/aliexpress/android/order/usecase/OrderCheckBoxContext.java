package com.aliexpress.android.order.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.CheckBoxState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import x70.k;
import x70.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderCheckBoxContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;

    @NotNull
    public String c = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String e = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final ArrayList f = new ArrayList();

    @NotNull
    public final ArrayList g = new ArrayList();

    @NotNull
    public final ArrayList h = new ArrayList();

    @NotNull
    public final ArrayList i = new ArrayList();

    @NotNull
    public String j = InitSecurityBridge.BLANK_STRING;
    public boolean k;

    public OrderCheckBoxContext(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-327051806")) {
            iSurgeon.surgeon$dispatch("-327051806", new Object[]{this});
            return;
        }
        this.f.clear();
        this.g.clear();
        this.j = InitSecurityBridge.BLANK_STRING;
        this.k = false;
    }

    @NotNull
    public final List b(@NotNull ArrayList arrayList) {
        x70.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380621407")) {
            return (List) iSurgeon.surgeon$dispatch("-380621407", new Object[]{this, arrayList});
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (this.f.contains(kVar.a())) {
                bVar = new x70.b(kVar.a(), CheckBoxState.CHECKED, null);
            } else if (kVar.c()) {
                bVar = new x70.b(kVar.a(), CheckBoxState.DISABLED, kVar.d());
            } else if (this.j.length() <= 0 || i.a(kVar.e(), this.j)) {
                bVar = new x70.b(kVar.a(), CheckBoxState.UNCHECKED, null);
            } else {
                String strA = kVar.a();
                CheckBoxState checkBoxState = CheckBoxState.DISABLED;
                String str = this.e;
                bVar = new x70.b(strA, checkBoxState, str.length() != 0 ? str : null);
            }
            arrayList2.add(bVar);
        }
        return arrayList2;
    }

    @NotNull
    public final List<k> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1871878534") ? (List) iSurgeon.surgeon$dispatch("1871878534", new Object[]{this}) : y.i0(this.g);
    }

    @NotNull
    public final l d(@NotNull final k kVar) {
        int iB = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367277746")) {
            return (l) iSurgeon.surgeon$dispatch("-367277746", new Object[]{this, kVar});
        }
        i.f(kVar, "order");
        if (kVar.c()) {
            return new l.a(kVar.d());
        }
        if (this.j.length() > 0 && !i.a(kVar.e(), this.j)) {
            return new l.a(null);
        }
        ArrayList arrayList = this.f;
        boolean zContains = arrayList.contains(kVar.a());
        ArrayList arrayList2 = this.g;
        if (zContains) {
            arrayList.remove(kVar.a());
            v.u(arrayList2, new kv1.l<k, Boolean>() { // from class: com.aliexpress.android.order.usecase.OrderCheckBoxContext$handleCheckboxClicked$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull k kVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "973496232")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("973496232", new Object[]{this, kVar2});
                    }
                    i.f(kVar2, "it");
                    return Boolean.valueOf(i.a(kVar2.a(), kVar.a()));
                }
            });
            this.k = false;
            if (arrayList.isEmpty()) {
                this.j = InitSecurityBridge.BLANK_STRING;
            }
            return l.d.a;
        }
        if (arrayList.size() + 1 > this.a) {
            return new l.b(this.c);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            iB += ((k) it.next()).b();
        }
        if (kVar.b() + iB > this.b) {
            return new l.c(this.d);
        }
        this.j = kVar.e();
        arrayList.add(kVar.a());
        arrayList2.add(kVar);
        return l.d.a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1177497999") ? ((Boolean) iSurgeon.surgeon$dispatch("-1177497999", new Object[]{this})).booleanValue() : this.k;
    }

    public final void f(@NotNull k kVar) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613155109")) {
            iSurgeon.surgeon$dispatch("613155109", new Object[]{this, kVar});
            return;
        }
        i.f(kVar, "order");
        ArrayList arrayList = this.h;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (i.a(((k) it.next()).a(), kVar.a())) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.set(i, kVar);
        } else {
            arrayList.add(kVar);
        }
    }

    @NotNull
    public final l g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738658582")) {
            return (l) iSurgeon.surgeon$dispatch("-738658582", new Object[]{this});
        }
        boolean z = this.k;
        this.k = !z;
        if (z) {
            a();
            return l.d.a;
        }
        List<k> listI0 = y.i0(this.i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1488905979")) {
            return (l) iSurgeon2.surgeon$dispatch("-1488905979", new Object[]{this, listI0});
        }
        i.f(listI0, "allOrders");
        for (k kVar : listI0) {
            if (!kVar.c() && (this.j.length() <= 0 || i.a(kVar.e(), this.j))) {
                ArrayList arrayList = this.f;
                if (arrayList.contains(kVar.a())) {
                    continue;
                } else {
                    if (arrayList.size() + 1 > this.a) {
                        return new l.b(this.c);
                    }
                    ArrayList arrayList2 = this.g;
                    Iterator it = arrayList2.iterator();
                    int iB = 0;
                    while (it.hasNext()) {
                        iB += ((k) it.next()).b();
                    }
                    if (kVar.b() + iB > this.b) {
                        return new l.c(this.d);
                    }
                    if (this.j.length() == 0) {
                        this.j = kVar.e();
                    }
                    arrayList.add(kVar.a());
                    arrayList2.add(kVar);
                }
            }
        }
        return l.d.a;
    }

    public final void h(int i, @NotNull String str, int i2, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668487330")) {
            iSurgeon.surgeon$dispatch("-1668487330", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, str2, str3});
            return;
        }
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final void i(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640556895")) {
            iSurgeon.surgeon$dispatch("640556895", new Object[]{this, arrayList});
            return;
        }
        ArrayList arrayList2 = this.i;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }
}
