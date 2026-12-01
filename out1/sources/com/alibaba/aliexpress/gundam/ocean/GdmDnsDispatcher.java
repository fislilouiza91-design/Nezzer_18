package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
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
    public static GdmDnsDispatcher f7770h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f7771a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f7772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f7773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IpState f7775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public tc.a.C0196a f7777g;

    public enum IpState {
        NORMAL,
        FIRSTRETRY,
        SECONDRETRY,
        FINAL
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7778a;

        static {
            int[] iArr = new int[IpState.values().length];
            f7778a = iArr;
            try {
                iArr[IpState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7778a[IpState.FIRSTRETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7778a[IpState.SECONDRETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public GdmDnsDispatcher() {
        HashMap map = new HashMap();
        this.f7772b = map;
        this.f7773c = new LinkedList();
        this.f7774d = 0;
        this.f7775e = IpState.NORMAL;
        this.f7777g = null;
        map.clear();
        this.f7776f = ic.a.c().a();
    }

    public static GdmDnsDispatcher c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658455959")) {
            return (GdmDnsDispatcher) iSurgeon.surgeon$dispatch("1658455959", new Object[0]);
        }
        if (f7770h == null) {
            synchronized (GdmDnsDispatcher.class) {
                try {
                    if (f7770h == null) {
                        f7770h = new GdmDnsDispatcher();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7770h;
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
                this.f7772b.clear();
                this.f7771a.clear();
                this.f7771a.addAll(arrayList);
                Collections.sort(this.f7771a);
                l.h("GdmDnsDispatcher", "addCachedIps end:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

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
                    linkedList.add(new d(null, null, 0, "http"));
                    return linkedList;
                }
                if (this.f7773c.size() > 0) {
                    int i10 = a.f7778a[this.f7775e.ordinal()];
                    if (i10 == 1) {
                        this.f7774d++;
                        this.f7775e = IpState.FIRSTRETRY;
                    } else if (i10 == 2) {
                        int i11 = this.f7774d + 1;
                        this.f7774d = i11;
                        if (i11 > 5) {
                            this.f7775e = IpState.SECONDRETRY;
                            this.f7774d = 0;
                            this.f7773c.clear();
                            this.f7772b.clear();
                        }
                    } else if (i10 == 3) {
                        int i12 = this.f7774d + 1;
                        this.f7774d = i12;
                        if (i12 > 10) {
                            this.f7775e = IpState.FINAL;
                            this.f7774d = 0;
                            this.f7773c.clear();
                            this.f7772b.clear();
                        }
                    }
                    l.h("GdmDnsDispatcher", "mIpState :" + this.f7775e + "  failedIpRetryTimes:" + this.f7774d, new Object[0]);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedList<d> linkedList2 = (LinkedList) this.f7772b.get(str);
                if (linkedList2 != null && linkedList2.size() > 0) {
                    l.h("GdmDnsDispatcher", "findCachedIp hitmap:" + linkedList2.toString() + " url:" + str, new Object[0]);
                    return linkedList2;
                }
                LinkedList<d> linkedList3 = new LinkedList<>();
                LinkedList linkedList4 = new LinkedList();
                for (d dVar : this.f7771a) {
                    if (Pattern.matches(dVar.f7788b, str) && (str3 = dVar.f7787a) != null && str3.length() > 0) {
                        if (this.f7773c.size() <= 0 || !this.f7773c.contains(dVar.f7787a)) {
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
                        if (next != null && (str2 = next.f7787a) != null && str2.equals(strA)) {
                            break;
                        }
                    }
                }
                if (!zBooleanValue) {
                    linkedList3.add(new d(ic.a.c().a(), null, 0, "http"));
                }
                linkedList3.add(new d(null, null, 0, "http"));
                if (linkedList3.size() > 0) {
                    this.f7772b.put(str, linkedList3);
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
        if (this.f7775e == IpState.NORMAL) {
            return null;
        }
        LinkedList linkedList = this.f7773c;
        if (linkedList.size() == 0) {
            return null;
        }
        return linkedList;
    }

    public final void e(String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706017372")) {
            iSurgeon.surgeon$dispatch("1706017372", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        synchronized (this) {
            try {
                l.h("GdmDnsDispatcher", "failedIpList begin:" + this.f7773c.toString(), new Object[0]);
                if (str != null && str.length() > 0) {
                    if (z10) {
                        if (this.f7773c.contains(str)) {
                            this.f7773c.clear();
                            this.f7772b.clear();
                        }
                    } else {
                        if (this.f7773c.contains(str)) {
                            return;
                        }
                        this.f7773c.add(str);
                        this.f7772b.clear();
                        l.h("GdmDnsDispatcher", "failedIpList end:" + this.f7773c.toString(), new Object[0]);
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
        if (x.a(this.f7776f, str)) {
            return;
        }
        l.a("GdmDnsDispatcher", "setAccsIp ip valid", new Object[0]);
        this.f7776f = str;
        if (this.f7777g != null) {
            l.a("GdmDnsDispatcher", "setAccsIp listener callback", new Object[0]);
            this.f7777g.a();
        }
    }

    public final void g() {
        tc.a.C0196a c0196a = tc.a.f16107a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344787348")) {
            iSurgeon.surgeon$dispatch("-344787348", new Object[]{this, c0196a});
        } else {
            this.f7777g = c0196a;
        }
    }
}
