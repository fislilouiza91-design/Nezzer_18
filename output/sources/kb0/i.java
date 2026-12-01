package kb0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f57654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, a> f57655b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, a> f57656c = new HashMap<>();

    public static class a implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f57658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57659c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57660d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<Map<String, String>> f57661e;
    }

    public final void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502967034")) {
            iSurgeon.surgeon$dispatch("-1502967034", new Object[]{this, aVar});
            return;
        }
        HashMap<String, a> map = this.f57655b;
        if (map.containsKey(aVar.f57657a)) {
            map.get(aVar.f57657a).f57660d++;
        } else {
            aVar.f57660d = 1;
            map.put(aVar.f57657a, aVar);
        }
    }

    public final void b(int i12, @Nullable String str, @Nullable Map map, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829671396")) {
            iSurgeon.surgeon$dispatch("-1829671396", new Object[]{this, str, Integer.valueOf(i12), map, Boolean.valueOf(z12)});
        } else {
            c(i12, str, z12, Collections.singletonList(map));
        }
    }

    public final void c(int i12, @Nullable String str, boolean z12, @Nullable List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314663798")) {
            iSurgeon.surgeon$dispatch("314663798", new Object[]{this, str, Integer.valueOf(i12), list, Boolean.valueOf(z12)});
            return;
        }
        a aVar = new a();
        if (!TextUtils.isEmpty(str)) {
            aVar.f57657a = str;
        } else {
            if (list == null) {
                l.c("TrackExposureManager", "please give a uniqueId to identify the exposure item", new Object[0]);
                return;
            }
            aVar.f57657a = Integer.toString(list.hashCode());
        }
        aVar.f57661e = list;
        aVar.f57659c = i12;
        aVar.f57658b = System.currentTimeMillis();
        HashMap<String, a> map = this.f57656c;
        if (z12) {
            if (TextUtils.isEmpty(aVar.f57657a)) {
                return;
            }
            map.put(aVar.f57657a, aVar);
            return;
        }
        a aVar2 = map.get(aVar.f57657a);
        if (aVar2 != null) {
            map.remove(aVar.f57657a);
            if (aVar.f57658b - aVar2.f57658b > 300) {
                a(aVar2);
            }
        }
    }

    public final void d(@Nullable String str, @Nullable ArrayList arrayList, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858971437")) {
            iSurgeon.surgeon$dispatch("858971437", new Object[]{this, str, arrayList, Boolean.valueOf(z12)});
        } else {
            c(1, str, z12, arrayList);
        }
    }

    public final void e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        HashMap<String, a> map;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464210343")) {
            iSurgeon.surgeon$dispatch("-464210343", new Object[]{this, str, str2, str3, str4});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, a> map2 = this.f57656c;
        for (a aVar : map2.values()) {
            if (jCurrentTimeMillis - aVar.f57658b > 300.0d) {
                a(aVar);
            }
        }
        map2.clear();
        String str5 = this.f57654a;
        HashMap<String, a> map3 = this.f57655b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "261289549")) {
            if (map3 != null && map3.size() != 0) {
                HashMap map4 = new HashMap();
                StringBuilder sb2 = new StringBuilder();
                for (a aVar2 : map3.values()) {
                    List<Map<String, String>> list = aVar2.f57661e;
                    int i12 = aVar2.f57659c;
                    int i13 = aVar2.f57660d;
                    String str6 = aVar2.f57657a;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    HashMap<String, a> map5 = map3;
                    if (InstrumentAPI.support(iSurgeon3, "1176512035")) {
                        string = (String) iSurgeon3.surgeon$dispatch("1176512035", new Object[]{this, list, Integer.valueOf(i12), Integer.valueOf(i13), str6});
                    } else if (list == null) {
                        string = null;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        try {
                            for (Map<String, String> map6 : list) {
                                int i14 = i12;
                                sb3.append("{");
                                int i15 = i13;
                                map6.put("listno", String.valueOf(i14));
                                map6.put(Constants.KEY_TIMES, String.valueOf(i15));
                                if (!map6.containsKey("prod")) {
                                    map6.put("prod", str6);
                                }
                                for (Map.Entry<String, String> entry : map6.entrySet()) {
                                    if (entry.getKey() != null && entry.getValue() != null) {
                                        String strValueOf = String.valueOf(entry.getKey());
                                        String strValueOf2 = String.valueOf(entry.getValue());
                                        if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(strValueOf2)) {
                                            sb3.append(strValueOf);
                                            sb3.append("=");
                                            sb3.append(strValueOf2);
                                            sb3.append(",");
                                        }
                                    }
                                }
                                if (sb3.length() > 0 && sb3.charAt(sb3.length() - 1) == ',') {
                                    sb3.deleteCharAt(sb3.length() - 1);
                                }
                                sb3.append("}");
                                i12 = i14;
                                i13 = i15;
                            }
                            string = sb3.toString();
                        } catch (Exception e12) {
                            l.d("TrackExposureManager", e12, new Object[0]);
                            string = null;
                        }
                    }
                    if (string != null) {
                        sb2.append(string);
                    }
                    map3 = map5;
                }
                map = map3;
                map4.put("exposure", sb2.toString());
                if (str2 != null) {
                    map4.put("pageId", str2);
                }
                if (str3 != null) {
                    map4.put("scene", str3);
                }
                if (str4 != null) {
                    map4.put("streamId", str4);
                }
                if (str5 != null) {
                    if ("Floor_Exposure_Event".equals(str5) && !map4.containsKey("exposureType")) {
                        map4.put("exposureType", "floor");
                    }
                    if (str == null) {
                        ke.i.g(str5, map4);
                    } else {
                        ke.i.f(str, str5, map4);
                    }
                } else {
                    if (this.f57654a == null) {
                        this.f57654a = "Floor_Exposure_Event";
                        map4.put("exposureType", "floor");
                    }
                    if (str == null) {
                        ke.i.g(this.f57654a, map4);
                    } else {
                        ke.i.f(str, this.f57654a, map4);
                    }
                }
            }
            map.clear();
        }
        iSurgeon2.surgeon$dispatch("261289549", new Object[]{this, str, str5, str2, str3, str4, map3});
        map = map3;
        map.clear();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863198516")) {
            iSurgeon.surgeon$dispatch("863198516", new Object[]{this});
            return;
        }
        Iterator<a> it = this.f57656c.values().iterator();
        while (it.hasNext()) {
            it.next().f57658b = System.currentTimeMillis();
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444326743")) {
            iSurgeon.surgeon$dispatch("-444326743", new Object[]{this, str});
        } else {
            this.f57654a = str;
        }
    }
}
