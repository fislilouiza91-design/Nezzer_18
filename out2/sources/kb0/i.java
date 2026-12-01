package kb0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;
    public final HashMap<String, a> b = new HashMap<>();
    public final HashMap<String, a> c = new HashMap<>();

    public static class a implements Cloneable {
        public String a;
        public long b;
        public int c = 0;
        public int d = 0;
        public List<Map<String, String>> e;
    }

    public final void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502967034")) {
            iSurgeon.surgeon$dispatch("-1502967034", new Object[]{this, aVar});
            return;
        }
        HashMap<String, a> map = this.b;
        if (map.containsKey(aVar.a)) {
            map.get(aVar.a).d++;
        } else {
            aVar.d = 1;
            map.put(aVar.a, aVar);
        }
    }

    public final void b(int i, @Nullable String str, @Nullable Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829671396")) {
            iSurgeon.surgeon$dispatch("-1829671396", new Object[]{this, str, Integer.valueOf(i), map, Boolean.valueOf(z)});
        } else {
            c(i, str, z, Collections.singletonList(map));
        }
    }

    public final void c(int i, @Nullable String str, boolean z, @Nullable List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314663798")) {
            iSurgeon.surgeon$dispatch("314663798", new Object[]{this, str, Integer.valueOf(i), list, Boolean.valueOf(z)});
            return;
        }
        a aVar = new a();
        if (!TextUtils.isEmpty(str)) {
            aVar.a = str;
        } else {
            if (list == null) {
                l.c("TrackExposureManager", "please give a uniqueId to identify the exposure item", new Object[0]);
                return;
            }
            aVar.a = Integer.toString(list.hashCode());
        }
        aVar.e = list;
        aVar.c = i;
        aVar.b = System.currentTimeMillis();
        HashMap<String, a> map = this.c;
        if (z) {
            if (TextUtils.isEmpty(aVar.a)) {
                return;
            }
            map.put(aVar.a, aVar);
            return;
        }
        a aVar2 = map.get(aVar.a);
        if (aVar2 != null) {
            map.remove(aVar.a);
            if (aVar.b - aVar2.b > 300) {
                a(aVar2);
            }
        }
    }

    public final void d(@Nullable String str, @Nullable ArrayList arrayList, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858971437")) {
            iSurgeon.surgeon$dispatch("858971437", new Object[]{this, str, arrayList, Boolean.valueOf(z)});
        } else {
            c(1, str, z, arrayList);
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
        HashMap<String, a> map2 = this.c;
        for (a aVar : map2.values()) {
            if (jCurrentTimeMillis - aVar.b > 300.0d) {
                a(aVar);
            }
        }
        map2.clear();
        String str5 = this.a;
        HashMap<String, a> map3 = this.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "261289549")) {
            if (map3 != null && map3.size() != 0) {
                HashMap map4 = new HashMap();
                StringBuilder sb = new StringBuilder();
                for (a aVar2 : map3.values()) {
                    List<Map<String, String>> list = aVar2.e;
                    int i = aVar2.c;
                    int i2 = aVar2.d;
                    String str6 = aVar2.a;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    HashMap<String, a> map5 = map3;
                    if (InstrumentAPI.support(iSurgeon3, "1176512035")) {
                        string = (String) iSurgeon3.surgeon$dispatch("1176512035", new Object[]{this, list, Integer.valueOf(i), Integer.valueOf(i2), str6});
                    } else if (list == null) {
                        string = null;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            for (Map<String, String> map6 : list) {
                                int i3 = i;
                                sb2.append("{");
                                int i4 = i2;
                                map6.put("listno", String.valueOf(i3));
                                map6.put("times", String.valueOf(i4));
                                if (!map6.containsKey("prod")) {
                                    map6.put("prod", str6);
                                }
                                for (Map.Entry<String, String> entry : map6.entrySet()) {
                                    if (entry.getKey() != null && entry.getValue() != null) {
                                        String strValueOf = String.valueOf(entry.getKey());
                                        String strValueOf2 = String.valueOf(entry.getValue());
                                        if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(strValueOf2)) {
                                            sb2.append(strValueOf);
                                            sb2.append("=");
                                            sb2.append(strValueOf2);
                                            sb2.append(",");
                                        }
                                    }
                                }
                                if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
                                    sb2.deleteCharAt(sb2.length() - 1);
                                }
                                sb2.append("}");
                                i = i3;
                                i2 = i4;
                            }
                            string = sb2.toString();
                        } catch (Exception e) {
                            l.d("TrackExposureManager", e, new Object[0]);
                            string = null;
                        }
                    }
                    if (string != null) {
                        sb.append(string);
                    }
                    map3 = map5;
                }
                map = map3;
                map4.put("exposure", sb.toString());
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
                    if (this.a == null) {
                        this.a = "Floor_Exposure_Event";
                        map4.put("exposureType", "floor");
                    }
                    if (str == null) {
                        ke.i.g(this.a, map4);
                    } else {
                        ke.i.f(str, this.a, map4);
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
        Iterator<a> it = this.c.values().iterator();
        while (it.hasNext()) {
            it.next().b = System.currentTimeMillis();
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444326743")) {
            iSurgeon.surgeon$dispatch("-444326743", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }
}
