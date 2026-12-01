package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GdmDnsDispatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static GdmDnsDispatcher f9875h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f9876a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f9877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f9878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IpState f9880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public tc.a.C0956a f9882g;

    public enum IpState {
        NORMAL,
        FIRSTRETRY,
        SECONDRETRY,
        FINAL
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9883a;

        static {
            int[] iArr = new int[IpState.values().length];
            f9883a = iArr;
            try {
                iArr[IpState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9883a[IpState.FIRSTRETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9883a[IpState.SECONDRETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public GdmDnsDispatcher() {
        HashMap map = new HashMap();
        this.f9877b = map;
        this.f9878c = new LinkedList();
        this.f9879d = 0;
        this.f9880e = IpState.NORMAL;
        this.f9882g = null;
        map.clear();
        this.f9881f = ic.a.c().a();
    }

    public static GdmDnsDispatcher c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658455959")) {
            return (GdmDnsDispatcher) iSurgeon.surgeon$dispatch("1658455959", new Object[0]);
        }
        if (f9875h == null) {
            synchronized (GdmDnsDispatcher.class) {
                try {
                    if (f9875h == null) {
                        f9875h = new GdmDnsDispatcher();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9875h;
    }

    public final void a(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018277883")) {
            iSurgeon.surgeon$dispatch("1018277883", new Object[]{this, arrayList});
            return;
        }
        synchronized (this) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (arrayList.size() == 0) {
                    return;
                }
                this.f9877b.clear();
                this.f9876a.clear();
                this.f9876a.addAll(arrayList);
                Collections.sort(this.f9876a);
                l.h("GdmDnsDispatcher", "addCachedIps end:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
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
    public final LinkedList<d> b(String str) {
        String str2;
        String str3;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684082733")) {
            return (LinkedList) iSurgeon.surgeon$dispatch("-684082733", new Object[]{this, str});
        }
        synchronized (this) {
            try {
                if (y51.c.b().a().d()) {
                    LinkedList<d> linkedList = new LinkedList<>();
                    linkedList.add(new d(null, null, 0, OConstant.HTTP));
                    return linkedList;
                }
                if (this.f9878c.size() > 0) {
                    int i12 = a.f9883a[this.f9880e.ordinal()];
                    if (i12 == 1) {
                        this.f9879d++;
                        this.f9880e = IpState.FIRSTRETRY;
                    } else if (i12 == 2) {
                        int i13 = this.f9879d + 1;
                        this.f9879d = i13;
                        if (i13 > 5) {
                            this.f9880e = IpState.SECONDRETRY;
                            this.f9879d = 0;
                            this.f9878c.clear();
                            this.f9877b.clear();
                        }
                    } else if (i12 == 3) {
                        int i14 = this.f9879d + 1;
                        this.f9879d = i14;
                        if (i14 > 10) {
                            this.f9880e = IpState.FINAL;
                            this.f9879d = 0;
                            this.f9878c.clear();
                            this.f9877b.clear();
                        }
                    }
                    l.h("GdmDnsDispatcher", "mIpState :" + this.f9880e + "  failedIpRetryTimes:" + this.f9879d, new Object[0]);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedList<d> linkedList2 = (LinkedList) this.f9877b.get(str);
                if (linkedList2 != null && linkedList2.size() > 0) {
                    l.h("GdmDnsDispatcher", "findCachedIp hitmap:" + linkedList2.toString() + " url:" + str, new Object[0]);
                    return linkedList2;
                }
                LinkedList<d> linkedList3 = new LinkedList<>();
                LinkedList linkedList4 = new LinkedList();
                for (d dVar : this.f9876a) {
                    if (Pattern.matches(dVar.f9893b, str) && (str3 = dVar.f9892a) != null && str3.length() > 0) {
                        if (this.f9878c.size() <= 0 || !this.f9878c.contains(dVar.f9892a)) {
                            linkedList3.add(dVar);
                        } else {
                            linkedList4.add(dVar);
                        }
                    }
                }
                if (linkedList4.size() > 0) {
                    linkedList3.addAll(linkedList4);
                }
                String strA = ic.a.c().a();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1383077602")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1383077602", new Object[]{this, linkedList3, strA})).booleanValue();
                } else {
                    if (linkedList3.size() == 0) {
                        zBooleanValue = false;
                        break;
                    }
                    Iterator<d> it = linkedList3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zBooleanValue = false;
                            break;
                        }
                        d next = it.next();
                        if (next != null && (str2 = next.f9892a) != null && str2.equals(strA)) {
                            break;
                        }
                    }
                }
                if (!zBooleanValue) {
                    linkedList3.add(new d(ic.a.c().a(), null, 0, OConstant.HTTP));
                }
                linkedList3.add(new d(null, null, 0, OConstant.HTTP));
                if (linkedList3.size() > 0) {
                    this.f9877b.put(str, linkedList3);
                }
                l.h("GdmDnsDispatcher", "findCachedIp:" + linkedList3.toString(), new Object[0]);
                l.h("GdmDnsDispatcher", "findCachedIp end:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                return linkedList3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final List<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264325016")) {
            return (List) iSurgeon.surgeon$dispatch("-264325016", new Object[]{this});
        }
        if (this.f9880e == IpState.NORMAL) {
            return null;
        }
        LinkedList linkedList = this.f9878c;
        if (linkedList.size() == 0) {
            return null;
        }
        return linkedList;
    }

    public final void e(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706017372")) {
            iSurgeon.surgeon$dispatch("1706017372", new Object[]{this, str, Boolean.valueOf(z12)});
            return;
        }
        synchronized (this) {
            try {
                l.h("GdmDnsDispatcher", "failedIpList begin:" + this.f9878c.toString(), new Object[0]);
                if (str != null && str.length() > 0) {
                    if (z12) {
                        if (this.f9878c.contains(str)) {
                            this.f9878c.clear();
                            this.f9877b.clear();
                        }
                    } else {
                        if (this.f9878c.contains(str)) {
                            return;
                        }
                        this.f9878c.add(str);
                        this.f9877b.clear();
                        l.h("GdmDnsDispatcher", "failedIpList end:" + this.f9878c.toString(), new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685916410")) {
            iSurgeon.surgeon$dispatch("-1685916410", new Object[]{this, str});
            return;
        }
        l.a("GdmDnsDispatcher", "set accs ip:" + str + hashCode(), new Object[0]);
        if (x.a(this.f9881f, str)) {
            return;
        }
        l.a("GdmDnsDispatcher", "setAccsIp ip valid", new Object[0]);
        this.f9881f = str;
        if (this.f9882g != null) {
            l.a("GdmDnsDispatcher", "setAccsIp listener callback", new Object[0]);
            this.f9882g.a();
        }
    }

    public final void g() {
        tc.a.C0956a c0956a = tc.a.f69093a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344787348")) {
            iSurgeon.surgeon$dispatch("-344787348", new Object[]{this, c0956a});
        } else {
            this.f9882g = c0956a;
        }
    }
}
