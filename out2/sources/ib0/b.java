package ib0;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public SharedPreferences a;
    public Context b;
    public String c;

    public b() {
        h();
    }

    public final boolean a(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1030155953") ? ((Boolean) iSurgeon.surgeon$dispatch("-1030155953", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue() : this.a.getBoolean(str, z);
    }

    public String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542207539") ? (String) iSurgeon.surgeon$dispatch("542207539", new Object[]{this}) : "com.alibaba.aliexpresshd";
    }

    public final float c(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611260123") ? ((Float) iSurgeon.surgeon$dispatch("1611260123", new Object[]{this, str, Float.valueOf(f)})).floatValue() : this.a.getFloat(str, f);
    }

    public final int d(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334412556") ? ((Integer) iSurgeon.surgeon$dispatch("-334412556", new Object[]{this, str, Integer.valueOf(i)})).intValue() : this.a.getInt(str, i);
    }

    public final long e(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2091178599") ? ((Long) iSurgeon.surgeon$dispatch("2091178599", new Object[]{this, str, Long.valueOf(j)})).longValue() : this.a.getLong(str, j);
    }

    public final ArrayList<Map<String, String>> f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408237137")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("408237137", new Object[]{this, str});
        }
        String strG = g(str, "[]");
        int i = ie.a.a;
        return (ArrayList) JSON.parseObject(strG, ArrayList.class);
    }

    public final String g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1155843558") ? (String) iSurgeon.surgeon$dispatch("-1155843558", new Object[]{this, str, str2}) : this.a.getString(str, str2);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382186134")) {
            iSurgeon.surgeon$dispatch("1382186134", new Object[]{this});
            return;
        }
        try {
            BaseInitApplication baseInitApplication = this.b;
            if (baseInitApplication == null) {
                baseInitApplication = com.aidc.immortal.a.a;
            }
            this.b = baseInitApplication;
            if (TextUtils.isEmpty(this.c)) {
                this.c = b();
            }
            this.a = this.b.getSharedPreferences(this.c, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258761109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-258761109", new Object[]{this})).booleanValue();
        }
        return this.a != null;
    }

    public final void j(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623389646")) {
            iSurgeon.surgeon$dispatch("-623389646", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            this.a.edit().putBoolean(str, z).apply();
        }
    }

    public final void k(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82169454")) {
            iSurgeon.surgeon$dispatch("-82169454", new Object[]{this, str, Float.valueOf(f)});
        } else {
            this.a.edit().putFloat(str, f).apply();
        }
    }

    public final void l(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126119064")) {
            iSurgeon.surgeon$dispatch("-126119064", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            this.a.edit().putInt(str, i).apply();
        }
    }

    public final void m(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41658132")) {
            iSurgeon.surgeon$dispatch("-41658132", new Object[]{this, str, Long.valueOf(j)});
        } else {
            this.a.edit().putLong(str, j).apply();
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
            int i = ie.a.a;
            o(str, JSON.toJSONString(arrayList));
            return;
        }
        int i2 = ie.a.a;
        ArrayList arrayList2 = (ArrayList) JSON.parseObject(strG, ArrayList.class);
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                Map map2 = (Map) arrayList2.get(i3);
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
            this.a.edit().putString(str, str2).apply();
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87448745")) {
            iSurgeon.surgeon$dispatch("-87448745", new Object[]{this, str});
        } else {
            this.a.edit().remove(str).apply();
        }
    }

    public final void q(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018895861")) {
            iSurgeon.surgeon$dispatch("2018895861", new Object[]{this, application});
        } else {
            if (application == null || application == this.b) {
                return;
            }
            synchronized (this) {
                this.b = application;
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
            BaseInitApplication baseInitApplication = this.b;
            if (baseInitApplication == null) {
                baseInitApplication = com.aidc.immortal.a.a;
            }
            this.b = baseInitApplication;
            this.a = baseInitApplication.getSharedPreferences(str, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
