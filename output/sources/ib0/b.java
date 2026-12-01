package ib0;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f55903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f55904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f55905c;

    public b() {
        h();
    }

    public final boolean a(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030155953") ? ((Boolean) iSurgeon.surgeon$dispatch("-1030155953", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue() : this.f55903a.getBoolean(str, z12);
    }

    public String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542207539") ? (String) iSurgeon.surgeon$dispatch("542207539", new Object[]{this}) : "com.alibaba.aliexpresshd";
    }

    public final float c(String str, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611260123") ? ((Float) iSurgeon.surgeon$dispatch("1611260123", new Object[]{this, str, Float.valueOf(f12)})).floatValue() : this.f55903a.getFloat(str, f12);
    }

    public final int d(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334412556") ? ((Integer) iSurgeon.surgeon$dispatch("-334412556", new Object[]{this, str, Integer.valueOf(i12)})).intValue() : this.f55903a.getInt(str, i12);
    }

    public final long e(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2091178599") ? ((Long) iSurgeon.surgeon$dispatch("2091178599", new Object[]{this, str, Long.valueOf(j12)})).longValue() : this.f55903a.getLong(str, j12);
    }

    public final ArrayList<Map<String, String>> f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408237137")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("408237137", new Object[]{this, str});
        }
        String strG = g(str, "[]");
        int i12 = ie.a.f55925a;
        return (ArrayList) JSON.parseObject(strG, ArrayList.class);
    }

    public final String g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1155843558") ? (String) iSurgeon.surgeon$dispatch("-1155843558", new Object[]{this, str, str2}) : this.f55903a.getString(str, str2);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382186134")) {
            iSurgeon.surgeon$dispatch("1382186134", new Object[]{this});
            return;
        }
        try {
            Context context = this.f55904b;
            if (context == null) {
                context = com.aidc.immortal.a.f8351a;
            }
            this.f55904b = context;
            if (TextUtils.isEmpty(this.f55905c)) {
                this.f55905c = b();
            }
            this.f55903a = this.f55904b.getSharedPreferences(this.f55905c, 0);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258761109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-258761109", new Object[]{this})).booleanValue();
        }
        return this.f55903a != null;
    }

    public final void j(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623389646")) {
            iSurgeon.surgeon$dispatch("-623389646", new Object[]{this, str, Boolean.valueOf(z12)});
        } else {
            this.f55903a.edit().putBoolean(str, z12).apply();
        }
    }

    public final void k(String str, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82169454")) {
            iSurgeon.surgeon$dispatch("-82169454", new Object[]{this, str, Float.valueOf(f12)});
        } else {
            this.f55903a.edit().putFloat(str, f12).apply();
        }
    }

    public final void l(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126119064")) {
            iSurgeon.surgeon$dispatch("-126119064", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            this.f55903a.edit().putInt(str, i12).apply();
        }
    }

    public final void m(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41658132")) {
            iSurgeon.surgeon$dispatch("-41658132", new Object[]{this, str, Long.valueOf(j12)});
        } else {
            this.f55903a.edit().putLong(str, j12).apply();
        }
    }

    public final void n(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735538339")) {
            iSurgeon.surgeon$dispatch("-1735538339", new Object[]{this, str, map, 50, str2});
            return;
        }
        String strG = g(str, "[]");
        if (strG.equals("[]")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(map);
            int i12 = ie.a.f55925a;
            o(str, JSON.toJSONString(arrayList));
            return;
        }
        int i13 = ie.a.f55925a;
        ArrayList arrayList2 = (ArrayList) JSON.parseObject(strG, ArrayList.class);
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                Map map2 = (Map) arrayList2.get(i14);
                if (!map2.keySet().contains(str2)) {
                    arrayList3.add(map2);
                }
            }
            arrayList3.add(0, map);
            if (arrayList3.size() > 50) {
                arrayList3.remove(arrayList3.size() - 1);
            }
            o(str, JSON.toJSONString(arrayList3));
        }
    }

    public final void o(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687192621")) {
            iSurgeon.surgeon$dispatch("1687192621", new Object[]{this, str, str2});
        } else {
            this.f55903a.edit().putString(str, str2).apply();
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87448745")) {
            iSurgeon.surgeon$dispatch("-87448745", new Object[]{this, str});
        } else {
            this.f55903a.edit().remove(str).apply();
        }
    }

    public final void q(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018895861")) {
            iSurgeon.surgeon$dispatch("2018895861", new Object[]{this, application});
        } else {
            if (application == null || application == this.f55904b) {
                return;
            }
            synchronized (this) {
                this.f55904b = application;
                h();
            }
        }
    }

    public b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908727072")) {
            iSurgeon.surgeon$dispatch("-908727072", new Object[]{this, str});
            return;
        }
        try {
            Context context = this.f55904b;
            if (context == null) {
                context = com.aidc.immortal.a.f8351a;
            }
            this.f55904b = context;
            this.f55903a = context.getSharedPreferences(str, 0);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
