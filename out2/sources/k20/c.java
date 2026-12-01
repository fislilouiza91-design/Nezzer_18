package k20;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final c a = new c();

    public final void a(@NotNull SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorClear;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380423667")) {
            iSurgeon.surgeon$dispatch("-1380423667", new Object[]{this, sharedPreferences});
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    @Nullable
    public final SharedPreferences b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355292607")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("1355292607", new Object[]{this});
        }
        Context contextD = AppStatesUtils.f.a().d();
        if (contextD != null) {
            return contextD.getSharedPreferences("DegradeActive", 0);
        }
        return null;
    }

    @Nullable
    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023448000")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-2023448000", new Object[]{this});
        }
        Context contextD = AppStatesUtils.f.a().d();
        if (contextD != null) {
            return contextD.getSharedPreferences("DegradeBiz", 0);
        }
        return null;
    }

    @Nullable
    public final SharedPreferences d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176237438")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-176237438", new Object[]{this});
        }
        Context contextD = AppStatesUtils.f.a().d();
        if (contextD != null) {
            return contextD.getSharedPreferences("DegradeGlobal", 0);
        }
        return null;
    }

    public final void e(@NotNull SharedPreferences sharedPreferences, @Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518794019")) {
            iSurgeon.surgeon$dispatch("1518794019", new Object[]{this, sharedPreferences, str, str2});
            return;
        }
        SharedPreferences.Editor editorPutString = sharedPreferences.edit().putString(str, str2);
        if (editorPutString != null) {
            editorPutString.apply();
        }
    }

    public final void f(@NotNull SharedPreferences sharedPreferences, @Nullable String str) {
        SharedPreferences.Editor editorRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002621452")) {
            iSurgeon.surgeon$dispatch("2002621452", new Object[]{this, sharedPreferences, str});
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (editorEdit == null || (editorRemove = editorEdit.remove(str)) == null) {
            return;
        }
        editorRemove.apply();
    }

    @Nullable
    public final String g(@NotNull SharedPreferences sharedPreferences, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2015920517") ? (String) iSurgeon.surgeon$dispatch("-2015920517", new Object[]{this, sharedPreferences, str, InitSecurityBridge.BLANK_STRING}) : sharedPreferences.getString(str, InitSecurityBridge.BLANK_STRING);
    }
}
