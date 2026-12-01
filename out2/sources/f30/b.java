package f30;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t30.f;
import t30.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements f30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final b a = new b();
    }

    public static f30.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861056256")) {
            return (f30.a) iSurgeon.surgeon$dispatch("-1861056256", new Object[0]);
        }
        return !PopLayer.m().x() ? c.c() : a.a;
    }

    @Override // f30.a
    public final Map<String, ?> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503235334")) {
            return (Map) iSurgeon.surgeon$dispatch("503235334", new Object[]{this});
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            return sharedPreferencesC == null ? new HashMap() : sharedPreferencesC.getAll();
        } catch (Throwable th) {
            f.h("PopCountManager getAllData error.", th);
            return new HashMap();
        }
    }

    @Override // f30.a
    public final int b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920540461")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1920540461", new Object[]{this, str})).intValue();
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return -1;
            }
            int i = sharedPreferencesC.getInt(str, 0);
            int i2 = 1 + i;
            SharedPreferences.Editor editorPutInt = sharedPreferencesC.edit().putInt(str, i2);
            h.h(i2, str);
            String strA = t30.a.a(PopLayer.m().f());
            h.i(str + "_lastShowDate", strA);
            editorPutInt.putString(str + "_lastShowDate", strA);
            editorPutInt.apply();
            HashMap map = new HashMap(8);
            map.put("uuid", str == null ? "none_value" : str);
            if (str == null) {
                str = "none_value";
            }
            map.put("sp_key", "sp_global_houyi_pop_count/".concat(str));
            map.put("old_value", String.valueOf(i));
            map.put("new_value", String.valueOf(i2));
            map.put("caller_tag", "PopCountManager#increasePopCountsFor");
            l30.b.a().c(map);
            return i2;
        } catch (Throwable th) {
            f.h("PopCountManager increasePopCountsFor error.", th);
            return -1;
        }
    }

    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228392707")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-1228392707", new Object[]{this});
        }
        if (PopLayer.m() == null || PopLayer.m().c() == null) {
            return null;
        }
        return PopLayer.m().c().getSharedPreferences("sp_global_houyi_pop_count", 0);
    }

    @Override // f30.a
    public final void clearPopCounts() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708553406")) {
            iSurgeon.surgeon$dispatch("708553406", new Object[]{this});
            return;
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return;
            }
            h.g();
            sharedPreferencesC.edit().clear().apply();
        } catch (Throwable th) {
            f.h("PopCountManager clearPopCounts error.", th);
        }
    }

    @Override // f30.a
    public final void finishPop(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541966800")) {
            iSurgeon.surgeon$dispatch("-1541966800", new Object[]{this, str});
            return;
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return;
            }
            int i = sharedPreferencesC.getInt(str, 0);
            h.h(-1, str);
            sharedPreferencesC.edit().putInt(str, -1).apply();
            HashMap map = new HashMap(8);
            map.put("uuid", str == null ? "none_value" : str);
            if (str == null) {
                str = "none_value";
            }
            map.put("sp_key", "sp_global_houyi_pop_count/".concat(str));
            map.put("old_value", String.valueOf(i));
            map.put("new_value", ImageSet.ID_ALL_MEDIA);
            map.put("caller_tag", "PopCountManager#finishPop");
            l30.b.a().c(map);
        } catch (Throwable th) {
            f.h("PopCountManager finishPop error.", th);
        }
    }

    @Override // f30.a
    public final int getPopCountsFor(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388679762")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1388679762", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return i;
            }
            String string = sharedPreferencesC.getString(str + "_lastShowDate", InitSecurityBridge.BLANK_STRING);
            String strA = t30.a.a(PopLayer.m().f());
            if (!TextUtils.isEmpty(string) && string.equals(strA)) {
                return sharedPreferencesC.getInt(str, i);
            }
            if (sharedPreferencesC.getInt(str, i) == -1) {
                return -1;
            }
            h.h(0, str);
            sharedPreferencesC.edit().putInt(str, 0).apply();
            return 0;
        } catch (Throwable th) {
            f.h("PopCountManager getPopCountsFor error.", th);
            return i;
        }
    }

    @Override // f30.a
    public final Map<String, Integer> getPopCountsInfo(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031273057")) {
            return (Map) iSurgeon.surgeon$dispatch("-1031273057", new Object[]{this, list});
        }
        if (list == null) {
            return new HashMap();
        }
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                return new HashMap();
            }
            HashMap map = new HashMap();
            for (BaseConfigItem baseConfigItem : list) {
                for (Map.Entry<String, ?> entry : sharedPreferencesC.getAll().entrySet()) {
                    if (baseConfigItem != null && baseConfigItem.uuid.equals(entry.getKey())) {
                        map.put(baseConfigItem.uuid, (Integer) entry.getValue());
                        break;
                    }
                }
            }
            return map;
        } catch (Throwable th) {
            f.h("PopCountManager getPopCountsInfo error.", th);
            return new HashMap();
        }
    }
}
