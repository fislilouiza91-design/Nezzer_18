package ab0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final SharedPreferences a;

    public c(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public final SharedPreferences.Editor a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2114870440") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("2114870440", new Object[]{this}) : this.a.edit();
    }

    @Override // ab0.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561541961")) {
            iSurgeon.surgeon$dispatch("-561541961", new Object[]{this});
        } else {
            this.a.edit().clear().apply();
        }
    }

    @Override // ab0.a
    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413729483") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1413729483", new Object[]{this}) : this.a;
    }

    @Override // ab0.a
    public final boolean contains(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1417861563") ? ((Boolean) iSurgeon.surgeon$dispatch("-1417861563", new Object[]{this, str})).booleanValue() : this.a.contains(str);
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100019908")) {
            iSurgeon.surgeon$dispatch("-100019908", new Object[]{this, str});
        } else {
            this.a.edit().remove(str).apply();
        }
    }

    @Override // ab0.a
    public final boolean getBoolean(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1674392950") ? ((Boolean) iSurgeon.surgeon$dispatch("-1674392950", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue() : this.a.getBoolean(str, z);
    }

    @Override // ab0.a
    public final int getInt(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-724118609") ? ((Integer) iSurgeon.surgeon$dispatch("-724118609", new Object[]{this, str, Integer.valueOf(i)})).intValue() : this.a.getInt(str, i);
    }

    @Override // ab0.a
    public final long getLong(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399774452") ? ((Long) iSurgeon.surgeon$dispatch("-1399774452", new Object[]{this, str, Long.valueOf(j)})).longValue() : this.a.getLong(str, j);
    }

    @Override // ab0.a
    public final String getString(String str) {
        return getString(str, null);
    }

    @Override // ab0.a
    public final void putBoolean(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267626643")) {
            iSurgeon.surgeon$dispatch("-1267626643", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            a().putBoolean(str, z).apply();
        }
    }

    @Override // ab0.a
    public final void putInt(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515825117")) {
            iSurgeon.surgeon$dispatch("-515825117", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            a().putInt(str, i).apply();
        }
    }

    @Override // ab0.a
    public final void putLong(String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762356113")) {
            iSurgeon.surgeon$dispatch("762356113", new Object[]{this, str, Long.valueOf(j)});
        } else {
            a().putLong(str, j).apply();
        }
    }

    @Override // ab0.a
    public final void putString(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153329000")) {
            iSurgeon.surgeon$dispatch("1153329000", new Object[]{this, str, str2});
        } else {
            a().putString(str, str2).apply();
        }
    }

    @Override // ab0.a
    public final String getString(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1135531071") ? (String) iSurgeon.surgeon$dispatch("1135531071", new Object[]{this, str, str2}) : this.a.getString(str, str2);
    }
}
