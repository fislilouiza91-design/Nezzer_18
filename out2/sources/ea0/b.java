package ea0;

import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.android.search.core.pop.feedback.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements SharedPreferences {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final SharedPreferences a;

    public static class a implements SharedPreferences.Editor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final ExecutorService b = Executors.newSingleThreadExecutor();
        public final SharedPreferences.Editor a;

        public a(SharedPreferences.Editor editor) {
            this.a = editor;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "440491255")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("440491255", new Object[]{this})).booleanValue();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zCommit = this.a.commit();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (com.aliexpress.module.launcher.monitor.util.a.a) {
                long j = jElapsedRealtime2 - jElapsedRealtime;
                if (Thread.currentThread().getName().startsWith("launcher-") && j >= 30) {
                    com.aliexpress.module.launcher.monitor.util.a.c("SharedPreferencesWrapper", "innerCommit, cost more than 30ms", new Object[0]);
                }
            }
            return zCommit;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-44456622")) {
                iSurgeon.surgeon$dispatch("-44456622", new Object[]{this});
            } else if (u.b()) {
                b.execute(new g(this, 5));
            } else {
                a();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1267119166") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("1267119166", new Object[]{this}) : this.a.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-792336329") ? ((Boolean) iSurgeon.surgeon$dispatch("-792336329", new Object[]{this})).booleanValue() : a();
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-951590920") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-951590920", new Object[]{this, str, Boolean.valueOf(z)}) : this.a.putBoolean(str, z);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-508856104") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-508856104", new Object[]{this, str, Float.valueOf(f)}) : this.a.putFloat(str, f);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2116065794") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("2116065794", new Object[]{this, str, Integer.valueOf(i)}) : this.a.putInt(str, i);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1046413012") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-1046413012", new Object[]{this, str, Long.valueOf(j)}) : this.a.putLong(str, j);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-635956131") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-635956131", new Object[]{this, str, str2}) : this.a.putString(str, str2);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, @Nullable Set<String> set) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-312007580") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-312007580", new Object[]{this, str, set}) : this.a.putStringSet(str, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "289466593") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("289466593", new Object[]{this, str}) : this.a.remove(str);
        }
    }

    public b(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final void a(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "681116337")) {
            iSurgeon.surgeon$dispatch("681116337", new Object[]{this, str, exc});
            return;
        }
        exc.printStackTrace();
        HashMap map = new HashMap();
        map.put("msg", exc.getMessage());
        map.put("key", str);
        i.u("SharedPreferencesException", map);
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "744765918") ? ((Boolean) iSurgeon.surgeon$dispatch("744765918", new Object[]{this, str})).booleanValue() : this.a.contains(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-445253300") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("-445253300", new Object[]{this}) : new a(this.a.edit());
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "265696761") ? (Map) iSurgeon.surgeon$dispatch("265696761", new Object[]{this}) : this.a.getAll();
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651453521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("651453521", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            return this.a.getBoolean(str, z);
        } catch (Exception e) {
            a(str, e);
            return z;
        }
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-912126883")) {
            return ((Float) iSurgeon.surgeon$dispatch("-912126883", new Object[]{this, str, Float.valueOf(f)})).floatValue();
        }
        try {
            return this.a.getFloat(str, f);
        } catch (Exception e) {
            a(str, e);
            return f;
        }
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700948214")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1700948214", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        try {
            return this.a.getInt(str, i);
        } catch (Exception e) {
            a(str, e);
            return i;
        }
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762853029")) {
            return ((Long) iSurgeon.surgeon$dispatch("762853029", new Object[]{this, str, Long.valueOf(j)})).longValue();
        }
        try {
            return this.a.getLong(str, j);
        } catch (Exception e) {
            a(str, e);
            return j;
        }
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public final String getString(String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787099816")) {
            return (String) iSurgeon.surgeon$dispatch("-787099816", new Object[]{this, str, str2});
        }
        try {
            return this.a.getString(str, str2);
        } catch (Exception e) {
            a(str, e);
            return str2;
        }
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public final Set<String> getStringSet(String str, @Nullable Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851407504")) {
            return (Set) iSurgeon.surgeon$dispatch("1851407504", new Object[]{this, str, set});
        }
        try {
            return this.a.getStringSet(str, set);
        } catch (Exception e) {
            a(str, e);
            return set;
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996653326")) {
            iSurgeon.surgeon$dispatch("1996653326", new Object[]{this, onSharedPreferenceChangeListener});
        } else {
            this.a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485726507")) {
            iSurgeon.surgeon$dispatch("-1485726507", new Object[]{this, onSharedPreferenceChangeListener});
        } else {
            this.a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
    }
}
