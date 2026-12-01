package y2;

import android.text.TextUtils;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17061a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f17062b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f17063c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f17064d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Random f17065e = new Random();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f17066f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f17067g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CopyOnWriteArrayList f17068h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CopyOnWriteArrayList f17069i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CopyOnWriteArrayList f17070j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Set<Class<?>> f17071k = Collections.newSetFromMap(new ConcurrentHashMap());

    public c() {
        try {
            f17061a = true;
        } catch (Exception unused) {
            f17061a = false;
        }
    }

    public static boolean a() {
        if (f17066f) {
            return true;
        }
        try {
            f17066f = AnalyticsMgr.b();
            ALog.e("awcn.DefaultAppMonitor", "[checkAppMonitorInit]", null, AHEScrollableLayout.MSG_PROPERTY_status, Boolean.valueOf(f17066f));
        } catch (Throwable unused) {
            f17066f = true;
        }
        return f17066f;
    }

    public final void b(p3.a aVar) {
        if (!f17061a || aVar == null || TextUtils.isEmpty(aVar.f15236e) || TextUtils.isEmpty(aVar.f15237f)) {
            return;
        }
        if (!a()) {
            f17069i.add(aVar);
            return;
        }
        if (!f17067g) {
            t3.b.f16078j.submit(new b(this));
        }
        ALog.c("awcn.DefaultAppMonitor", "commit alarm: " + aVar, null, new Object[0]);
        boolean z10 = aVar.f15232a;
        String str = CodeInputView.EMPTY_TEXT;
        if (z10) {
            String str2 = aVar.f15236e;
            String str3 = aVar.f15237f;
            String str4 = aVar.f15233b;
            if (str4 != null) {
                str = str4;
            }
            AppMonitor.Alarm.commitSuccess(str2, str3, str);
            return;
        }
        String str5 = aVar.f15236e;
        String str6 = aVar.f15237f;
        String str7 = aVar.f15233b;
        if (str7 == null) {
            str7 = CodeInputView.EMPTY_TEXT;
        }
        String str8 = aVar.f15234c;
        if (str8 == null) {
            str8 = CodeInputView.EMPTY_TEXT;
        }
        String str9 = aVar.f15235d;
        if (str9 != null) {
            str = str9;
        }
        AppMonitor.Alarm.commitFail(str5, str6, str7, str8, str);
    }

    public final void c(p3.b bVar) {
        if (!f17061a || bVar == null || TextUtils.isEmpty(bVar.f15240c) || TextUtils.isEmpty(bVar.f15241d)) {
            return;
        }
        if (!a()) {
            f17070j.add(bVar);
            return;
        }
        if (!f17067g) {
            t3.b.f16078j.submit(new b(this));
        }
        ALog.f("awcn.DefaultAppMonitor", "commit count: " + bVar, null, new Object[0]);
        String str = bVar.f15240c;
        String str2 = bVar.f15241d;
        String str3 = bVar.f15238a;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        AppMonitor.Counter.commit(str, str2, str3, bVar.f15239b);
    }

    @Override // y2.d
    public final void commitStat(StatObject statObject) {
        char c10;
        Monitor monitor;
        boolean z10 = true;
        if (!f17061a || statObject == null) {
            return;
        }
        if (!a()) {
            f17068h.add(statObject);
            return;
        }
        if (!f17067g) {
            t3.b.f16078j.submit(new b(this));
        }
        Class<?> cls = statObject.getClass();
        Monitor monitor2 = (Monitor) cls.getAnnotation(Monitor.class);
        if (monitor2 == null) {
            return;
        }
        Set<Class<?>> set = f17071k;
        if (set.contains(cls)) {
            c10 = 1;
        } else {
            synchronized (this) {
                try {
                    if (f17061a) {
                        try {
                            if (!set.contains(cls) && (monitor = (Monitor) cls.getAnnotation(Monitor.class)) != null) {
                                Field[] fields = cls.getFields();
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                DimensionSet dimensionSetCreate = DimensionSet.create();
                                MeasureSet measureSetCreate = MeasureSet.create();
                                int i10 = 0;
                                while (i10 < fields.length) {
                                    Field field = fields[i10];
                                    Dimension dimension = (Dimension) field.getAnnotation(Dimension.class);
                                    try {
                                        if (dimension != null) {
                                            field.setAccessible(z10);
                                            arrayList.add(field);
                                            String name = dimension.name().equals(CodeInputView.EMPTY_TEXT) ? field.getName() : dimension.name();
                                            f17064d.put(field, name);
                                            dimensionSetCreate.addDimension(name);
                                        } else {
                                            Measure measure = (Measure) field.getAnnotation(Measure.class);
                                            if (measure != null) {
                                                field.setAccessible(z10);
                                                arrayList2.add(field);
                                                String name2 = measure.name().equals(CodeInputView.EMPTY_TEXT) ? field.getName() : measure.name();
                                                f17064d.put(field, name2);
                                                if (measure.max() != Double.MAX_VALUE) {
                                                    c10 = 1;
                                                    measureSetCreate.addMeasure(new com.alibaba.mtl.appmonitor.model.Measure(name2, Double.valueOf(measure.constantValue()), Double.valueOf(measure.min()), Double.valueOf(measure.max())));
                                                } else {
                                                    c10 = 1;
                                                    measureSetCreate.addMeasure(name2);
                                                }
                                            }
                                            i10++;
                                            z10 = true;
                                        }
                                        i10++;
                                        z10 = true;
                                    } catch (Exception e10) {
                                        e = e10;
                                    }
                                    c10 = 1;
                                }
                                c10 = 1;
                                f17062b.put(cls, arrayList);
                                f17063c.put(cls, arrayList2);
                                AppMonitor.register(monitor.module(), monitor.monitorPoint(), measureSetCreate, dimensionSetCreate);
                                f17071k.add(cls);
                            }
                        } catch (Exception e11) {
                            e = e11;
                            c10 = 1;
                        }
                        ALog.d("awcn.DefaultAppMonitor", "register fail", null, e, new Object[0]);
                    }
                    c10 = 1;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (statObject.beforeCommit()) {
            if (monitor2.monitorPoint().equals("network")) {
                int i11 = w3.b.f16716j;
                if (i11 > 10000 || i11 < 0) {
                    i11 = 10000;
                }
                if (i11 != 10000 && f17065e.nextInt(10000) >= i11) {
                    return;
                }
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                List<Field> list = (List) f17062b.get(cls);
                HashMap map = new HashMap();
                if (list != null) {
                    for (Field field2 : list) {
                        Object obj = field2.get(statObject);
                        dimensionValueSetCreate.setValue((String) f17064d.get(field2), obj == null ? CodeInputView.EMPTY_TEXT : obj.toString());
                    }
                    for (Field field3 : (List) f17063c.get(cls)) {
                        double d10 = field3.getDouble(statObject);
                        Double dValueOf = Double.valueOf(d10);
                        ConcurrentHashMap concurrentHashMap = f17064d;
                        measureValueSetCreate.setValue((String) concurrentHashMap.get(field3), d10);
                        map.put(concurrentHashMap.get(field3), dValueOf);
                    }
                }
                AppMonitor.Stat.commit(monitor2.module(), monitor2.monitorPoint(), dimensionValueSetCreate, measureValueSetCreate);
                String str = "commit stat: " + monitor2.monitorPoint();
                String string = dimensionValueSetCreate.getMap().toString();
                String string2 = map.toString();
                Object[] objArr = new Object[4];
                objArr[0] = "\nDimensions";
                objArr[c10] = string;
                objArr[2] = "\nMeasures";
                objArr[3] = string2;
                ALog.c("awcn.DefaultAppMonitor", str, null, objArr);
            } catch (Throwable th3) {
                ALog.d("awcn.DefaultAppMonitor", "commit monitor point failed", null, th3, new Object[0]);
            }
        }
    }
}
