package ab0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f485a;

    public c(Context context, String str) {
        this.f485a = context.getSharedPreferences(str, 0);
    }

    public final SharedPreferences.Editor a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2114870440") ? (SharedPreferences.Editor) iSurgeon.surgeon$dispatch("2114870440", new Object[]{this}) : this.f485a.edit();
    }

    @Override // ab0.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561541961")) {
            iSurgeon.surgeon$dispatch("-561541961", new Object[]{this});
        } else {
            this.f485a.edit().clear().apply();
        }
    }

    @Override // ab0.a
    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413729483") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1413729483", new Object[]{this}) : this.f485a;
    }

    @Override // ab0.a
    public final boolean contains(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1417861563") ? ((Boolean) iSurgeon.surgeon$dispatch("-1417861563", new Object[]{this, str})).booleanValue() : this.f485a.contains(str);
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100019908")) {
            iSurgeon.surgeon$dispatch("-100019908", new Object[]{this, str});
        } else {
            this.f485a.edit().remove(str).apply();
        }
    }

    @Override // ab0.a
    public final boolean getBoolean(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1674392950") ? ((Boolean) iSurgeon.surgeon$dispatch("-1674392950", new Object[]{this, str, Boolean.valueOf(z12)})).booleanValue() : this.f485a.getBoolean(str, z12);
    }

    @Override // ab0.a
    public final int getInt(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-724118609") ? ((Integer) iSurgeon.surgeon$dispatch("-724118609", new Object[]{this, str, Integer.valueOf(i12)})).intValue() : this.f485a.getInt(str, i12);
    }

    @Override // ab0.a
    public final long getLong(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399774452") ? ((Long) iSurgeon.surgeon$dispatch("-1399774452", new Object[]{this, str, Long.valueOf(j12)})).longValue() : this.f485a.getLong(str, j12);
    }

    @Override // ab0.a
    public final String getString(String str) {
        return getString(str, null);
    }

    @Override // ab0.a
    public final void putBoolean(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267626643")) {
            iSurgeon.surgeon$dispatch("-1267626643", new Object[]{this, str, Boolean.valueOf(z12)});
        } else {
            a().putBoolean(str, z12).apply();
        }
    }

    @Override // ab0.a
    public final void putInt(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515825117")) {
            iSurgeon.surgeon$dispatch("-515825117", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            a().putInt(str, i12).apply();
        }
    }

    @Override // ab0.a
    public final void putLong(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762356113")) {
            iSurgeon.surgeon$dispatch("762356113", new Object[]{this, str, Long.valueOf(j12)});
        } else {
            a().putLong(str, j12).apply();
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
        return InstrumentAPI.support(iSurgeon, "1135531071") ? (String) iSurgeon.surgeon$dispatch("1135531071", new Object[]{this, str, str2}) : this.f485a.getString(str, str2);
    }
}
