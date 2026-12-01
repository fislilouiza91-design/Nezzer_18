package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void A(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457400354")) {
            iSurgeon.surgeon$dispatch("457400354", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void B(long j, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883016007")) {
            iSurgeon.surgeon$dispatch("1883016007", new Object[]{str, Boolean.valueOf(z), Long.valueOf(j)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void C(boolean z, int i, String str, long j, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153342871")) {
            iSurgeon.surgeon$dispatch("-1153342871", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i), Long.valueOf(j), str2, str3});
        } else if (b() && z) {
            V(str);
            a();
        }
    }

    public static void D(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1639436439")) {
            iSurgeon.surgeon$dispatch("1639436439", new Object[]{str});
        } else {
            b();
        }
    }

    public static void E(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089653809")) {
            iSurgeon.surgeon$dispatch("1089653809", new Object[]{str, Boolean.valueOf(z), str2});
        } else if (b() && z) {
            V(str);
        }
    }

    public static void F(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1840456552")) {
            iSurgeon.surgeon$dispatch("-1840456552", new Object[]{str, str2});
        } else if (b()) {
            V(str);
        }
    }

    public static void G(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726903365")) {
            iSurgeon.surgeon$dispatch("1726903365", new Object[]{str, str2});
        } else if (b()) {
            V(str);
        }
    }

    public static void H(int i, int i2, boolean z, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657973791")) {
            iSurgeon.surgeon$dispatch("-657973791", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (b()) {
            if (z) {
                V(str);
                a();
            } else {
                V(str);
                a();
            }
        }
    }

    public static void I(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1755127189")) {
            iSurgeon.surgeon$dispatch("-1755127189", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && z) {
            V(str);
        }
    }

    public static void J(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335935092")) {
            iSurgeon.surgeon$dispatch("-1335935092", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void K(String str, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485894659")) {
            iSurgeon.surgeon$dispatch("-1485894659", new Object[]{str, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (b()) {
            if (z) {
                V(str);
            } else if (z2) {
                V(str);
            } else {
                V(str);
            }
        }
    }

    public static void L(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606805426")) {
            iSurgeon.surgeon$dispatch("-1606805426", new Object[]{str, map});
            return;
        }
        if (b()) {
            try {
                U("uuid", map);
                U("pageName", map);
                "none_value".equals(U("cfg_interactionType", map));
                "none_value".equals(U("reason", map));
                "none_value".equals(U("caller_tag", map));
                map.get("old_value");
                map.get("new_value");
                map.get("actual_count");
                map.get("cfg_times");
            } catch (Throwable unused) {
            }
        }
    }

    public static void M(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143450789")) {
            iSurgeon.surgeon$dispatch("1143450789", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && z) {
            V(str);
        }
    }

    public static void N(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717251597")) {
            iSurgeon.surgeon$dispatch("-717251597", new Object[]{str, Integer.valueOf(i)});
        } else {
            b();
        }
    }

    public static void O(String str, Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589683317")) {
            iSurgeon.surgeon$dispatch("589683317", new Object[]{str, set});
            return;
        }
        if (b()) {
            if (set != null) {
                set.size();
            }
            if (set == null || set.isEmpty()) {
                return;
            }
            for (String str2 : set) {
            }
        }
    }

    public static void P(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494581099")) {
            iSurgeon.surgeon$dispatch("1494581099", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            b();
        }
    }

    public static void Q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347785539")) {
            iSurgeon.surgeon$dispatch("-347785539", new Object[]{str});
        } else {
            b();
        }
    }

    public static void R(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033903142")) {
            iSurgeon.surgeon$dispatch("-1033903142", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void S(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607386069")) {
            iSurgeon.surgeon$dispatch("-1607386069", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void T(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641957294")) {
            iSurgeon.surgeon$dispatch("641957294", new Object[]{str, Boolean.valueOf(z), str2});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static String U(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603774481")) {
            return (String) iSurgeon.surgeon$dispatch("1603774481", new Object[]{map, str});
        }
        String str2 = (String) map.get(str);
        return (str2 == null || str2.isEmpty()) ? "none_value" : str2;
    }

    public static String V(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647055316")) {
            return (String) iSurgeon.surgeon$dispatch("647055316", new Object[]{str});
        }
        return str == null ? "null" : str;
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021775864")) {
        } else {
            a.b();
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093779315") ? ((Boolean) iSurgeon.surgeon$dispatch("-1093779315", new Object[0])).booleanValue() : PopLayer.v();
    }

    public static void c(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971736179")) {
            iSurgeon.surgeon$dispatch("-1971736179", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void d(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298677807")) {
            iSurgeon.surgeon$dispatch("1298677807", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && z) {
            V(str);
        }
    }

    public static void e(ArrayList arrayList, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510377383")) {
            iSurgeon.surgeon$dispatch("1510377383", new Object[]{Boolean.valueOf(z), arrayList});
            return;
        }
        if (b() && z) {
            for (int i = 0; i < arrayList.size(); i++) {
                V(((BaseConfigItem) arrayList.get(i)).uuid);
            }
            arrayList.size();
        }
    }

    public static void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265244426")) {
            iSurgeon.surgeon$dispatch("265244426", new Object[]{str, "invokeCheckPassedConfigAdapter: config check passed"});
        } else if (b()) {
            V(str);
        }
    }

    public static void g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1446175043")) {
            iSurgeon.surgeon$dispatch("-1446175043", new Object[]{str, str2});
            return;
        }
        if (b()) {
            boolean zEquals = "VALIED".equals(str2);
            boolean z = str2 != null && str2.contains("UNSTARTED");
            if (zEquals || z) {
                V(str);
            } else {
                V(str);
            }
        }
    }

    public static void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592407082")) {
            iSurgeon.surgeon$dispatch("-592407082", new Object[]{str, str2});
        } else if (b()) {
            V(str);
        }
    }

    public static void i(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414026328")) {
            iSurgeon.surgeon$dispatch("1414026328", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void j(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19593204")) {
            iSurgeon.surgeon$dispatch("19593204", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void k(long j, long j2, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544631022")) {
            iSurgeon.surgeon$dispatch("1544631022", new Object[]{str, Boolean.valueOf(z), Long.valueOf(j), Long.valueOf(j2)});
        } else if (b() && z) {
            V(str);
        }
    }

    public static void l(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342876293")) {
            iSurgeon.surgeon$dispatch("-1342876293", new Object[]{str, str2});
        } else if (b()) {
            V(str);
        }
    }

    public static void m(BaseConfigItem baseConfigItem, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026465803")) {
            iSurgeon.surgeon$dispatch("-1026465803", new Object[]{baseConfigItem, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (b()) {
            V(baseConfigItem.uuid);
            V(baseConfigItem.activityUuid);
            BaseConfigItem.GlobalExtension globalExtension = baseConfigItem.globalExtension;
            BaseConfigItem.FrequencyConfigInfo frequencyConfigInfo = baseConfigItem.freq;
            if (frequencyConfigInfo != null) {
                long j = frequencyConfigInfo.freqSecs;
                int i3 = frequencyConfigInfo.freqMaxCount;
                long j2 = frequencyConfigInfo.freqIntervalSecs;
                long j3 = frequencyConfigInfo.freqFirstOffset;
                long j4 = frequencyConfigInfo.freqEnableSection;
            }
            if (i >= 0) {
                String.valueOf(i);
            }
            if (i2 >= 0) {
                String.valueOf(i2);
            }
            int i4 = baseConfigItem.times;
            if (i4 == 0) {
                return;
            }
            String.valueOf(i4);
        }
    }

    public static void n(int i, ArrayList arrayList, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656510520")) {
            iSurgeon.surgeon$dispatch("656510520", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), arrayList});
        } else {
            if (!b() || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            arrayList.toString();
        }
    }

    public static void o(String str, ArrayList<BaseConfigItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99621348")) {
            iSurgeon.surgeon$dispatch("-99621348", new Object[]{str, arrayList});
        } else if (b()) {
            arrayList.size();
            for (int i = 0; i < arrayList.size(); i++) {
                V(arrayList.get(i).uuid);
            }
        }
    }

    public static void p(int i, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971215919")) {
            iSurgeon.surgeon$dispatch("-971215919", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i)});
        } else if (b() && !z) {
            V(str);
            a();
        }
    }

    public static void q(int i, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "632802219")) {
            iSurgeon.surgeon$dispatch("632802219", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (b() && !z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1701348428")) {
            } else if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                StringBuilder sb = new StringBuilder("频率控制失败(code=");
                sb.append(i);
                sb.append(")");
            }
            V(str);
        }
    }

    public static void r(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454096935")) {
            iSurgeon.surgeon$dispatch("454096935", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && !z) {
            V(str);
        }
    }

    public static void s(String str, int i, long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306135685")) {
            iSurgeon.surgeon$dispatch("-306135685", new Object[]{str, Boolean.valueOf(z), Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z2)});
        } else if (b() && !z2 && z) {
            V(str);
        }
    }

    public static void t(String str, boolean z, int i, long j, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-308579317")) {
            iSurgeon.surgeon$dispatch("-308579317", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i), Long.valueOf(j), str2});
        } else if (b() && z) {
            V(str);
            a();
        }
    }

    public static void u(String str, boolean z, int i, long j, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993267016")) {
            iSurgeon.surgeon$dispatch("-1993267016", new Object[]{str, Boolean.valueOf(z), Integer.valueOf(i), Long.valueOf(j), str2});
        } else if (b() && z) {
            V(str);
            a();
        }
    }

    public static void v(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462634984")) {
            iSurgeon.surgeon$dispatch("1462634984", new Object[]{str});
        } else {
            b();
        }
    }

    public static void w(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48847683")) {
            iSurgeon.surgeon$dispatch("48847683", new Object[]{str});
        } else {
            b();
        }
    }

    public static void x(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869282494")) {
            iSurgeon.surgeon$dispatch("869282494", new Object[]{str, Boolean.valueOf(z)});
        } else if (b()) {
            if (z) {
                V(str);
            } else {
                V(str);
            }
        }
    }

    public static void y(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319950455")) {
            iSurgeon.surgeon$dispatch("-1319950455", new Object[]{str});
        } else if (b()) {
            V(str);
        }
    }

    public static void z(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962144708")) {
            iSurgeon.surgeon$dispatch("962144708", new Object[]{str, Boolean.valueOf(z)});
        } else if (b() && z) {
            V(str);
            a();
        }
    }
}
