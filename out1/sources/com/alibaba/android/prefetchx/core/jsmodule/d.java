package com.alibaba.android.prefetchx.core.jsmodule;

import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import aq0.a0;
import com.alibaba.android.prefetchx.PFException;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.orange.OrangeConfig;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import uh.f;
import vh.e;
import vh.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile d f9202k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yh.b f9203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yh.c f9204b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wh.b.C0224b f9207e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentSkipListSet f9205c = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentSkipListSet f9206d = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f9208f = new ArrayList(128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f9209g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConcurrentSkipListSet f9210h = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9211i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9212j = 0;

    public class a {

        /* JADX INFO: renamed from: com.alibaba.android.prefetchx.core.jsmodule.d$a$a, reason: collision with other inner class name */
        public class RunnableC0082a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f9214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f9215b;

            public RunnableC0082a(String str, boolean z10, String str2) {
                this.f9214a = str;
                this.f9215b = z10;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                d.a(d.this, this.f9214a, this.f9215b);
            }
        }

        public a() {
        }

        public final void a(String str, String str2, boolean z10) throws Throwable {
            d dVar = d.this;
            if (!dVar.f9207e.d()) {
                uh.a.b.c("getting config change, but JSModule is disabled by orange config.", new Throwable[0]);
                return;
            }
            if ((str2 == null || !str2.contains("x")) && !uh.d.b()) {
                uh.a.b.c(uh.d.c("getting config changed. delay ", Integer.valueOf(dVar.f9207e.b()), " ms & divided into ", Integer.valueOf(Math.max(1, dVar.f9207e.c())), " thread to load. fromCache is ", Boolean.valueOf(z10), ", version is ", str2), new Throwable[0]);
            } else {
                uh.a.b.c(uh.d.c("getting config changed. delay ", Integer.valueOf(dVar.f9207e.b()), " ms & divided into ", Integer.valueOf(Math.max(1, dVar.f9207e.c())), " thread to load. fromCache is ", Boolean.valueOf(z10), ", version is ", str2, ", value is ", str), new Throwable[0]);
            }
            f.a().f16525d.b(dVar.f9207e.b(), new RunnableC0082a(str, z10, str2));
        }
    }

    public class b extends hj.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final JSModulePojo f9217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f9219c;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ g f9220a;

            /* JADX INFO: renamed from: com.alibaba.android.prefetchx.core.jsmodule.d$b$a$a, reason: collision with other inner class name */
            public class RunnableC0083a implements Runnable {
                public RunnableC0083a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = f.a().f16523b;
                    b bVar = b.this;
                    JSModulePojo jSModulePojo = bVar.f9217a;
                    eVar.d(jSModulePojo.jsModuleUrl, new b(bVar.f9218b, jSModulePojo, bVar.f9219c));
                }
            }

            public a(g gVar) {
                this.f9220a = gVar;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean z10 = false;
                g gVar = this.f9220a;
                b bVar = b.this;
                try {
                    if (gVar.f16689b != null) {
                        String str = null;
                        if (TextUtils.isEmpty(null)) {
                            str = new String(gVar.f16689b, "utf-8");
                        }
                        JSModulePojo jSModulePojo = bVar.f9217a;
                        d dVar = bVar.f9219c;
                        jSModulePojo.jsModule = str;
                        jSModulePojo.lastModified = Long.valueOf(new Date().getTime());
                        if (!TextUtils.isEmpty(str)) {
                            uh.a.b.b("load started. from http. ", bVar.f9217a);
                            dVar.f(bVar.f9217a);
                            dVar.f9205c.remove(bVar.f9217a.getKey());
                            dVar.f9206d.add(bVar.f9217a.getKey());
                            dVar.c();
                            vh.b bVar2 = f.a().f16522a;
                            String key = bVar.f9217a.getKey();
                            bVar2.a().setClassLoader(JSModulePojo.class.getClassLoader()).getFileCache().setObjectForKey(key, bVar.f9217a, new vh.a(key));
                        }
                    } else {
                        d.b(bVar.f9219c, bVar.f9217a, "error in http", gVar.a());
                        z10 = true;
                    }
                } catch (UnsupportedEncodingException unused) {
                    d dVar2 = bVar.f9219c;
                    JSModulePojo jSModulePojo2 = bVar.f9217a;
                    dVar2.getClass();
                    d.d(jSModulePojo2, "UnsupportedEncodingException");
                } catch (Exception e10) {
                    d dVar3 = bVar.f9219c;
                    JSModulePojo jSModulePojo3 = bVar.f9217a;
                    String str2 = "unkown exception." + e10.getMessage();
                    dVar3.getClass();
                    d.d(jSModulePojo3, str2);
                }
                if (z10) {
                    int i10 = bVar.f9218b;
                    d dVar4 = bVar.f9219c;
                    dVar4.f9207e.getClass();
                    if (i10 < wh.b.b("jsmodule_retry_download_times", 2.0d).intValue()) {
                        bVar.f9218b++;
                        uh.g gVar2 = f.a().f16525d;
                        RunnableC0083a runnableC0083a = new RunnableC0083a();
                        dVar4.f9207e.getClass();
                        gVar2.b(wh.b.b("jsmodule_retry_download_delay", 15.0d).intValue() * 1000, runnableC0083a);
                        return;
                    }
                }
                if (z10) {
                    int i11 = bVar.f9218b;
                    d dVar5 = bVar.f9219c;
                    dVar5.f9207e.getClass();
                    if (i11 >= wh.b.b("jsmodule_retry_download_times", 2.0d).intValue()) {
                        dVar5.f9205c.remove(bVar.f9217a.getKey());
                    }
                }
            }
        }

        public b(int i10, JSModulePojo jSModulePojo, d dVar) {
            this.f9219c = dVar;
            this.f9217a = jSModulePojo;
            this.f9218b = i10;
        }

        @Override // hj.a
        public final void a(g gVar) {
            f.a().f16525d.a(new a(gVar));
        }
    }

    public class c extends hj.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<JSModulePojo> f9223a;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ g f9225a;

            /* JADX INFO: renamed from: com.alibaba.android.prefetchx.core.jsmodule.d$c$a$a, reason: collision with other inner class name */
            public class RunnableC0084a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ JSModulePojo f9227a;

                public RunnableC0084a(JSModulePojo jSModulePojo) {
                    this.f9227a = jSModulePojo;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    vh.b bVar = f.a().f16522a;
                    JSModulePojo jSModulePojo = this.f9227a;
                    String key = jSModulePojo.getKey();
                    bVar.a().setClassLoader(JSModulePojo.class.getClassLoader()).getFileCache().setObjectForKey(key, jSModulePojo, new vh.a(key));
                }
            }

            public class b implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ JSModulePojo f9228a;

                public b(JSModulePojo jSModulePojo) {
                    this.f9228a = jSModulePojo;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = f.a().f16523b;
                    JSModulePojo jSModulePojo = this.f9228a;
                    String str = jSModulePojo.jsModuleUrl;
                    d dVar = d.this;
                    dVar.f9207e.getClass();
                    eVar.d(str, new b(wh.b.b("jsmodule_retry_download_times", 2.0d).intValue(), jSModulePojo, dVar));
                }
            }

            public a(g gVar) {
                this.f9225a = gVar;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                String str;
                boolean z10;
                List<JSModulePojo> list;
                d dVar;
                g gVar = this.f9225a;
                c cVar = c.this;
                try {
                    if (gVar.f16689b != null) {
                        String str2 = null;
                        if (TextUtils.isEmpty(null)) {
                            str2 = new String(gVar.f16689b, "utf-8");
                        }
                        String[] strArrSplit = str2.split("service.register\\(options.serviceName");
                        List<JSModulePojo> list2 = cVar.f9223a;
                        d dVar2 = d.this;
                        if (list2 != null && strArrSplit.length - 1 == list2.size()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 >= cVar.f9223a.size()) {
                                    str = CodeInputView.EMPTY_TEXT;
                                    z10 = false;
                                    break;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("service.register(options.serviceName");
                                int i11 = i10 + 1;
                                sb2.append(strArrSplit[i11]);
                                String string = sb2.toString();
                                JSModulePojo jSModulePojo = cVar.f9223a.get(i10);
                                if (string.contains(jSModulePojo.name)) {
                                    jSModulePojo.jsModule = string;
                                    jSModulePojo.lastModified = Long.valueOf(new Date().getTime());
                                    uh.a.b.b("load started. from http. ", jSModulePojo);
                                    dVar2.f(jSModulePojo);
                                    dVar2.f9205c.remove(jSModulePojo.getKey());
                                    dVar2.f9206d.add(jSModulePojo.getKey());
                                    dVar2.c();
                                    f.a().f16525d.a(new RunnableC0084a(jSModulePojo));
                                    i10 = i11;
                                } else {
                                    str = "cdnCombo return js not contains pojo name " + jSModulePojo.name;
                                }
                            }
                            if (z10 || (list = cVar.f9223a) == null) {
                            }
                            Iterator<JSModulePojo> it = list.iterator();
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                dVar = d.this;
                                if (!zHasNext) {
                                    break;
                                } else {
                                    d.b(dVar, it.next(), str, gVar.a());
                                }
                            }
                            for (int i12 = 0; i12 < cVar.f9223a.size(); i12++) {
                                JSModulePojo jSModulePojo2 = cVar.f9223a.get(i12);
                                uh.g gVar2 = f.a().f16525d;
                                b bVar = new b(jSModulePojo2);
                                dVar.f9207e.getClass();
                                gVar2.b((dVar.f9207e.a() * i12) + (wh.b.b("jsmodule_retry_download_delay", 15.0d).intValue() * 1000), bVar);
                            }
                            return;
                        }
                        str = "cdnCombo return size not equal pojoList";
                    } else {
                        str = "cdnCombo error in http";
                    }
                } catch (UnsupportedEncodingException unused) {
                    str = "cdnCombo UnsupportedEncodingException";
                } catch (Throwable th2) {
                    str = "cdnCombo unkown exception." + th2.getMessage() + " | " + uh.a.b(th2);
                }
                z10 = true;
                if (z10) {
                }
            }
        }

        public c(List<JSModulePojo> list) {
            this.f9223a = list;
        }

        @Override // hj.a
        public final void a(g gVar) {
            f.a().f16525d.a(new a(gVar));
        }
    }

    public d() {
        if (yh.b.f17331a == null) {
            synchronized (yh.b.class) {
                try {
                    if (yh.b.f17331a == null) {
                        yh.b.f17331a = new yh.b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f9203a = yh.b.f17331a;
        this.f9204b = yh.c.b();
        wh.b.C0224b c0224b = f.a().f16524c.f16815b;
        this.f9207e = c0224b;
        a aVar = new a();
        c0224b.getClass();
        OrangeConfig.getInstance().registerListener(new String[]{"prefetchx_jsmodule_content"}, new wh.c(c0224b, aVar), false);
        f.a().f16525d.b(c0224b.b() + 15000, new yh.d(this));
    }

    public static void a(d dVar, String str, boolean z10) throws Throwable {
        List array = JSON.parseArray(str, yh.a.class);
        ArrayList<JSModulePojo> arrayList = new ArrayList(128);
        if (array != null) {
            Iterator it = array.iterator();
            while (it.hasNext()) {
                ((yh.a) it.next()).getClass();
                arrayList.add(null);
            }
        }
        dVar.f9209g.set(false);
        dVar.f9211i = SystemClock.uptimeMillis();
        dVar.f9208f = new ArrayList(128);
        for (JSModulePojo jSModulePojo : arrayList) {
            if (jSModulePojo != null) {
                ConcurrentSkipListSet concurrentSkipListSet = dVar.f9205c;
                if (!concurrentSkipListSet.contains(jSModulePojo.getKey())) {
                    boolean zEquals = JSModulePojo.LOAD.equals(jSModulePojo.action);
                    ConcurrentSkipListSet concurrentSkipListSet2 = dVar.f9206d;
                    if (zEquals) {
                        if (!concurrentSkipListSet2.contains(jSModulePojo.getKey())) {
                            concurrentSkipListSet.add(jSModulePojo.getKey());
                            dVar.f9210h.add(jSModulePojo.getKey());
                            dVar.f9208f.add(jSModulePojo);
                        }
                    } else if (JSModulePojo.UNLOAD.equals(jSModulePojo.action) && !z10) {
                        try {
                            concurrentSkipListSet.add(jSModulePojo.getKey());
                            uh.a.b.a("unload started. ", jSModulePojo);
                            dVar.g(jSModulePojo);
                            concurrentSkipListSet.remove(jSModulePojo.getKey());
                            concurrentSkipListSet2.remove(jSModulePojo.getKey());
                            f.a().f16522a.a().setClassLoader(vh.b.class.getClassLoader()).getFileCache().removeObjectForKey(jSModulePojo.getKey());
                        } catch (PFException e10) {
                            uh.c.a("-50099", "error in unloadJSModule", e10.getMessage() + uh.a.b(e10));
                        }
                    }
                }
            }
        }
        if (dVar.f9208f.size() > 0) {
            int iC = dVar.f9207e.c();
            if (iC > 1) {
                for (List list : uh.d.a(iC, dVar.f9208f)) {
                    dVar.e(dVar.f9208f);
                }
            } else {
                dVar.e(dVar.f9208f);
            }
        }
        dVar.c();
    }

    public static void b(d dVar, JSModulePojo jSModulePojo, String str, String str2) throws Throwable {
        dVar.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jSModulePojo.action);
        sb2.append(" failed by ");
        sb2.append(str);
        sb2.append(jSModulePojo);
        uh.a.b.c(a0.b(sb2, ", detail is ", str2), new Throwable[0]);
        HashMap map = new HashMap(2);
        map.put("pojo", jSModulePojo.toString());
        map.put("detailMessage", str2);
        uh.c.a("-50003", str, JSON.toJSONString(map));
        WeakReference<JSModulePojo.a> weakReference = jSModulePojo.callback;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        jSModulePojo.callback.get().a();
    }

    public static void d(JSModulePojo jSModulePojo, Object obj) throws Throwable {
        if (jSModulePojo == null) {
            uh.a.b.c("null pojo in fireCallback", new Throwable[0]);
            return;
        }
        try {
            if (!(obj instanceof Boolean)) {
                if (obj instanceof String) {
                    uh.a.b.c(jSModulePojo.action + " failed by " + obj.toString() + jSModulePojo, new Throwable[0]);
                    uh.c.a("-50003", obj.toString(), jSModulePojo.toString());
                    WeakReference<JSModulePojo.a> weakReference = jSModulePojo.callback;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    JSModulePojo.a aVar = jSModulePojo.callback.get();
                    obj.getClass();
                    aVar.a();
                    return;
                }
                return;
            }
            if (((Boolean) obj).booleanValue()) {
                uh.a.b.a(jSModulePojo.action, " success. ", jSModulePojo);
                AppMonitor.Alarm.commitSuccess("PrefetchX", "PrefetchX_JSModule", uh.d.c(jSModulePojo.getKey()));
                WeakReference<JSModulePojo.a> weakReference2 = jSModulePojo.callback;
                if (weakReference2 == null || weakReference2.get() == null) {
                    return;
                }
                jSModulePojo.callback.get().a();
                return;
            }
            uh.a.b.c(jSModulePojo.action + " failed. " + jSModulePojo, new Throwable[0]);
            uh.c.a("-50002", "error in weex call", jSModulePojo.toString());
            WeakReference<JSModulePojo.a> weakReference3 = jSModulePojo.callback;
            if (weakReference3 == null || weakReference3.get() == null) {
                return;
            }
            jSModulePojo.callback.get().a();
        } catch (Throwable th2) {
            uh.a.b.c("exception in PFJSModule.fireCallback, Not so serious, can be ignored. ", th2);
        }
    }

    public final void c() {
        ConcurrentSkipListSet concurrentSkipListSet;
        Iterator it = this.f9210h.iterator();
        boolean z10 = true;
        while (true) {
            boolean zHasNext = it.hasNext();
            concurrentSkipListSet = this.f9206d;
            if (!zHasNext) {
                break;
            } else if (!concurrentSkipListSet.contains((String) it.next())) {
                z10 = false;
            }
        }
        if (this.f9205c.size() == 0 && z10) {
            Integer numValueOf = Integer.valueOf(this.f9210h.size());
            Integer numValueOf2 = Integer.valueOf(concurrentSkipListSet.size());
            Long lValueOf = Long.valueOf(SystemClock.uptimeMillis() - this.f9211i);
            yh.c cVar = this.f9204b;
            uh.a.b.a("i am ready. ", "lastNewConfig ", numValueOf, " items. ", "total ", numValueOf2, " items. ", "cost ", lValueOf, " ms. ", "size ", cVar.a());
            HashMap map = new HashMap();
            map.put("isReady", "true");
            map.put("totalItems", String.valueOf(concurrentSkipListSet.size()));
            map.put("lastNewConfigItems", String.valueOf(this.f9210h.size()));
            map.put("configCostTime", String.valueOf(SystemClock.uptimeMillis() - this.f9211i));
            map.put("size", cVar.a().toString());
            AppMonitor.Alarm.commitSuccess("PrefetchX", "PrefetchX_JSModule", uh.d.c(JSON.toJSONString(map)));
            this.f9209g.set(true);
            this.f9210h = new ConcurrentSkipListSet();
        }
    }

    public final void e(@NonNull ArrayList arrayList) throws Throwable {
        char c10;
        char c11;
        char c12;
        Long l10;
        String str = " ms to start. pojo: ";
        String str2 = "] will send download request. delay ";
        int i10 = 0;
        ArrayList<JSModulePojo> arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JSModulePojo jSModulePojo = (JSModulePojo) it.next();
            if (jSModulePojo == null) {
                uh.a.b.c("DownloadJSModuleToLoadTask param empty", new Throwable[i10]);
            } else {
                String key = jSModulePojo.getKey();
                JSModulePojo jSModulePojo2 = (JSModulePojo) f.a().f16522a.a().setClassLoader(JSModulePojo.class.getClassLoader()).getFileCache().objectForKey(key, JSModulePojo.class);
                boolean z10 = (jSModulePojo2 == null || TextUtils.isEmpty(jSModulePojo2.jsModule) || (l10 = jSModulePojo2.lastModified) == null || 0 == l10.longValue()) ? false : true;
                f.a().f16524c.f16815b.getClass();
                int iIntValue = wh.b.b("jsmodule_max_cache_age", 604800.0d).intValue();
                if (jSModulePojo2 != null && (jSModulePojo2.lastModified == null || new Date().getTime() - jSModulePojo2.lastModified.longValue() > iIntValue * 1000)) {
                    f.a().f16522a.a().setClassLoader(vh.b.class.getClassLoader()).getFileCache().removeObjectForKey(key);
                    z10 = false;
                }
                if (z10) {
                    jSModulePojo.jsModule = jSModulePojo2.jsModule;
                    uh.a.b.b("load started. from cache. ", jSModulePojo);
                    f(jSModulePojo);
                    this.f9205c.remove(jSModulePojo.getKey());
                    this.f9206d.add(jSModulePojo.getKey());
                    c();
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            }
            if (i10 == 0) {
                arrayList2.add(jSModulePojo);
            }
            i10 = 0;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        wh.b.C0224b c0224b = this.f9207e;
        c0224b.getClass();
        if (wh.b.b("jsmodule_cdn_combo_count", 5.0d).intValue() > 1) {
            HashMap map = new HashMap(4);
            Iterator it2 = arrayList2.iterator();
            while (true) {
                c10 = 4;
                c11 = 2;
                String str3 = "no_cdn_combo_url";
                if (!it2.hasNext()) {
                    break;
                }
                JSModulePojo jSModulePojo3 = (JSModulePojo) it2.next();
                String str4 = jSModulePojo3.cdnComobPrefix;
                if (str4 != null && !TextUtils.isEmpty(str4)) {
                    str3 = jSModulePojo3.cdnComobPrefix;
                }
                List arrayList3 = (List) map.get(str3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList(128);
                    map.put(str3, arrayList3);
                }
                arrayList3.add(jSModulePojo3);
            }
            c12 = 1;
            HashMap map2 = new HashMap(16);
            for (String str5 : map.keySet()) {
                if (!"no_cdn_combo_url".equals(str5)) {
                    List list = (List) map.get(str5);
                    String str6 = str;
                    String str7 = str2;
                    Iterator it3 = uh.d.a((int) Math.max(1.0d, Math.ceil(((double) list.size()) / ((double) wh.b.b("jsmodule_cdn_combo_count", 5.0d).intValue()))), list).iterator();
                    while (it3.hasNext()) {
                        List<JSModulePojo> list2 = (List) it3.next();
                        StringBuilder sbB = v.b(str5, "??");
                        ArrayList arrayList4 = new ArrayList(128);
                        for (JSModulePojo jSModulePojo4 : list2) {
                            Iterator it4 = it3;
                            if (!TextUtils.isEmpty(jSModulePojo4.cdnComobUrl)) {
                                sbB.append(jSModulePojo4.cdnComobUrl);
                                sbB.append(",");
                                arrayList4.add(jSModulePojo4);
                            }
                            it3 = it4;
                        }
                        map2.put(sbB.toString(), arrayList4);
                        it3 = it3;
                    }
                    str = str6;
                    str2 = str7;
                }
            }
            String str8 = str;
            String str9 = str2;
            int i11 = 0;
            for (Iterator it5 = map2.keySet().iterator(); it5.hasNext(); it5 = it5) {
                String str10 = (String) it5.next();
                int i12 = this.f9212j + 1;
                this.f9212j = i12;
                int iA = c0224b.a() * i12;
                i11++;
                uh.a.b.b("[", Integer.valueOf(i11), str9, Integer.valueOf(iA), " ms to start. length: ", str10.length() + ", url : " + str10);
                f.a().f16525d.b(iA, new com.alibaba.android.prefetchx.core.jsmodule.a(this, str10, map2, i11));
            }
            List<JSModulePojo> list3 = (List) map.get("no_cdn_combo_url");
            if (list3 != null) {
                for (JSModulePojo jSModulePojo5 : list3) {
                    int i13 = this.f9212j + 1;
                    this.f9212j = i13;
                    int iA2 = c0224b.a() * i13;
                    i11++;
                    uh.a.b.b("[", Integer.valueOf(i11), str9, Integer.valueOf(iA2), str8, jSModulePojo5);
                    f.a().f16525d.b(iA2, new com.alibaba.android.prefetchx.core.jsmodule.b(i11, jSModulePojo5, this));
                }
            }
        } else {
            c10 = 4;
            c11 = 2;
            c12 = 1;
            int i14 = 0;
            for (JSModulePojo jSModulePojo6 : arrayList2) {
                int i15 = this.f9212j + 1;
                this.f9212j = i15;
                int iA3 = c0224b.a() * i15;
                i14++;
                uh.a.b.b("[", Integer.valueOf(i14), "] will send download request. delay ", Integer.valueOf(iA3), " ms to start. pojo: ", jSModulePojo6);
                f.a().f16525d.b(iA3, new com.alibaba.android.prefetchx.core.jsmodule.c(i14, jSModulePojo6, this));
            }
        }
        Integer numValueOf = Integer.valueOf(this.f9212j);
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
        Object[] objArr = new Object[5];
        objArr[0] = "divide into ";
        objArr[c12] = numValueOf;
        objArr[c11] = " part to load. cost ";
        objArr[3] = lValueOf;
        objArr[c10] = " ms";
        uh.a.b.a(objArr);
        this.f9212j = 0;
    }

    public final void f(JSModulePojo jSModulePojo) throws Throwable {
        Pair pair;
        Pair pair2;
        if (jSModulePojo == null) {
            return;
        }
        if (!this.f9207e.d()) {
            uh.a.b.c("Oh! I am disabled", new Throwable[0]);
            d(jSModulePojo, "disabled");
            return;
        }
        if (TextUtils.isEmpty(jSModulePojo.jsModule) && TextUtils.isEmpty(jSModulePojo.jsModuleUrl)) {
            uh.a.b.c("jsModule is empty", new Throwable[0]);
            d(jSModulePojo, "jsModule is empty");
            return;
        }
        yh.c cVar = this.f9204b;
        cVar.getClass();
        String key = jSModulePojo.getKey();
        String str = jSModulePojo.url;
        String str2 = jSModulePojo.name;
        String str3 = jSModulePojo.version;
        String str4 = jSModulePojo.jsModule;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
            pair = new Pair(Boolean.FALSE, "in load. name or version or url is empty");
        } else if (TextUtils.isEmpty(str4)) {
            pair = new Pair(Boolean.FALSE, "in load. jsModule is empty");
        } else {
            int length = str4.length();
            Integer numValueOf = Integer.valueOf(length);
            String strC = yh.c.c(str);
            if (str4.length() > 5242880) {
                pair2 = new Pair(Boolean.FALSE, uh.d.c("too much sizeByHostPath of one jsModule. ", key, ", length is" + numValueOf));
            } else {
                ConcurrentHashMap concurrentHashMap = cVar.f17336d;
                Integer num = (Integer) concurrentHashMap.get(key);
                if (numValueOf.equals(num)) {
                    pair2 = new Pair(Boolean.FALSE, uh.d.c("key has been loaded. ignore this time. ", key));
                } else if (num == null || numValueOf.equals(num)) {
                    concurrentHashMap.put(key, numValueOf);
                    ConcurrentHashMap concurrentHashMap2 = cVar.f17334b;
                    Integer num2 = (Integer) concurrentHashMap2.get(strC);
                    if (num2 == null) {
                        concurrentHashMap2.put(strC, numValueOf);
                    } else {
                        int iIntValue = num2.intValue() + length;
                        Integer numValueOf2 = Integer.valueOf(iIntValue);
                        if (iIntValue > 20971520) {
                            pair2 = new Pair(Boolean.FALSE, uh.d.c("too much sizeByHostPath of hostPath. ", key, ", last sizeByHostPath is ", num2, ", now adding ", numValueOf));
                        } else {
                            concurrentHashMap2.put(strC, numValueOf2);
                        }
                    }
                    ConcurrentHashMap concurrentHashMap3 = cVar.f17335c;
                    Map map = (Map) concurrentHashMap3.get(strC);
                    if (map == null) {
                        HashMap map2 = new HashMap(32);
                        map2.put(key, numValueOf);
                        concurrentHashMap3.put(strC, map2);
                    } else {
                        map.put(key, numValueOf);
                    }
                    ConcurrentHashMap concurrentHashMap4 = cVar.f17337e;
                    concurrentHashMap4.put(key, str3);
                    if (concurrentHashMap4.size() > 300 && !cVar.f17333a) {
                        uh.c.a("-50001", "too many js modules, over 300.", new Object[0]);
                        cVar.f17333a = true;
                    }
                    pair = new Pair(Boolean.TRUE, CodeInputView.EMPTY_TEXT);
                } else {
                    pair2 = new Pair(Boolean.FALSE, uh.d.c("key has been loaded. ignore this time. but size is different! ", key, " lengthFromSize is ", num, " length is ", numValueOf));
                }
            }
            pair = pair2;
        }
        if (!((Boolean) pair.first).booleanValue()) {
            d(jSModulePojo, pair.second);
            return;
        }
        this.f9203a.getClass();
        String str5 = jSModulePojo.version;
        String key2 = jSModulePojo.getKey();
        new HashMap().put("version", str5);
        uh.a.b.c("registerJSService failed, " + key2, new Throwable[0]);
        d(jSModulePojo, Boolean.FALSE);
    }

    public final void g(JSModulePojo jSModulePojo) throws Throwable {
        Pair pair;
        yh.c cVar = this.f9204b;
        cVar.getClass();
        String key = jSModulePojo.getKey();
        String str = jSModulePojo.name;
        String str2 = jSModulePojo.version;
        String str3 = jSModulePojo.url;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            pair = new Pair(Boolean.FALSE, "in unload. name or version or url is empty");
        } else {
            String strC = yh.c.c(str3);
            Map map = (Map) cVar.f17335c.get(strC);
            if (map == null) {
                pair = new Pair(Boolean.TRUE, CodeInputView.EMPTY_TEXT);
            } else {
                Integer num = (Integer) map.remove(key);
                ConcurrentHashMap concurrentHashMap = cVar.f17334b;
                Integer num2 = (Integer) concurrentHashMap.get(strC);
                if (num2 == null) {
                    uh.a.b.c(android.taobao.windvane.jsbridge.api.d.b(key, " is not loaded at sizeByHostPath Map."), new Throwable[0]);
                } else if (num != null) {
                    concurrentHashMap.put(strC, Integer.valueOf(num2.intValue() - num.intValue()));
                }
                cVar.f17336d.remove(key);
                ConcurrentHashMap concurrentHashMap2 = cVar.f17337e;
                String str4 = (String) concurrentHashMap2.get(str);
                if (str4 == null || str4.equals(str2)) {
                    if (str4 != null && !str4.equals(str2)) {
                        concurrentHashMap2.remove(str);
                    }
                    pair = new Pair(Boolean.TRUE, CodeInputView.EMPTY_TEXT);
                } else {
                    pair = new Pair(Boolean.FALSE, "not the same version");
                }
            }
        }
        if (!((Boolean) pair.first).booleanValue()) {
            d(jSModulePojo, pair.second);
            return;
        }
        this.f9203a.getClass();
        uh.a.b.c("unRegisterJSService failed, " + jSModulePojo.getKey(), new Throwable[0]);
        d(jSModulePojo, Boolean.FALSE);
    }
}
