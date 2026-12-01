package lv;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f61404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f61405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f61406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f61407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f61408e;

    public f(@NotNull Application ctx) {
        kotlin.jvm.internal.i.f(ctx, "ctx");
        this.f61404a = ctx.getSharedPreferences("safemode_native", 0);
        this.f61405b = "startup_kill_count";
        this.f61406c = "startup_realmode_kill_count";
        this.f61407d = "startup_tmmode_kill_count";
        this.f61408e = "nativeCrashKillDate";
    }

    @NotNull
    public final String a() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077407776")) {
            return (String) iSurgeon.surgeon$dispatch("-2077407776", new Object[]{this});
        }
        SharedPreferences sharedPreferences = this.f61404a;
        return (sharedPreferences == null || (string = sharedPreferences.getString("crash_time", null)) == null) ? "" : string;
    }

    @NotNull
    public final String b() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879053195")) {
            return (String) iSurgeon.surgeon$dispatch("-879053195", new Object[]{this});
        }
        SharedPreferences sharedPreferences = this.f61404a;
        return (sharedPreferences == null || (string = sharedPreferences.getString(this.f61408e, null)) == null) ? "" : string;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496888745")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-496888745", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(this.f61406c, 0);
        }
        return -1;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027315454")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1027315454", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("startup_crash_count", 0);
        }
        return -1;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238186251")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-238186251", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(this.f61405b, 0);
        }
        return -1;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100085220")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1100085220", new Object[]{this})).intValue();
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(this.f61407d, 0);
        }
        return -1;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343127060")) {
            iSurgeon.surgeon$dispatch("1343127060", new Object[]{this});
            return;
        }
        int iC = c();
        SharedPreferences.Editor editorEdit = this.f61404a.edit();
        editorEdit.putInt(this.f61406c, iC + 1);
        editorEdit.commit();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123350957")) {
            iSurgeon.surgeon$dispatch("-123350957", new Object[]{this});
            return;
        }
        int iE = e();
        SharedPreferences sharedPreferences = this.f61404a;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt(this.f61405b, iE + 1);
        editorEdit.apply();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1408418946")) {
            return;
        }
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(this.f61408e, date);
        editorEdit2.commit();
        kotlin.jvm.internal.i.e(date, "date");
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806056146")) {
            iSurgeon.surgeon$dispatch("806056146", new Object[]{this});
            return;
        }
        int iD = d();
        SharedPreferences sharedPreferences = this.f61404a;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("startup_crash_count", iD + 1);
        editorEdit.apply();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1830109751")) {
            iSurgeon2.surgeon$dispatch("-1830109751", new Object[]{this});
            return;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString("crash_time", str);
        editorEdit2.apply();
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388986907")) {
            iSurgeon.surgeon$dispatch("-388986907", new Object[]{this});
            return;
        }
        int iF = f();
        SharedPreferences.Editor editorEdit = this.f61404a.edit();
        editorEdit.putInt(this.f61407d, iF + 1);
        editorEdit.commit();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659703346")) {
            iSurgeon.surgeon$dispatch("1659703346", new Object[]{this});
            return;
        }
        SharedPreferences.Editor editorEdit = this.f61404a.edit();
        if (editorEdit != null) {
            editorEdit.putString(this.f61408e, "");
        }
        if (editorEdit == null) {
            return;
        }
        editorEdit.commit();
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346942365")) {
            iSurgeon.surgeon$dispatch("1346942365", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(this.f61406c, 0);
            editorEdit.commit();
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375481513")) {
            iSurgeon.surgeon$dispatch("375481513", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(this.f61405b, 0);
            editorEdit.apply();
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660817907")) {
            iSurgeon.surgeon$dispatch("660817907", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("startup_crash_count", 0);
            editorEdit.apply();
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135376976")) {
            iSurgeon.surgeon$dispatch("135376976", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = this.f61404a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(this.f61407d, 0);
            editorEdit.commit();
        }
    }
}
