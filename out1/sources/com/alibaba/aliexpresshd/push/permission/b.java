package com.alibaba.aliexpresshd.push.permission;

import aj1.j;
import android.app.Activity;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh.p;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8795b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f8794a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, String> f8796c = new HashMap<>();

    public final void a(int i10) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759225120")) {
            iSurgeon.surgeon$dispatch("-1759225120", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        HashMap<String, String> map = f8796c;
        if (i10 == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-111895016")) {
                iSurgeon2.surgeon$dispatch("-111895016", new Object[]{this});
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("isNewDevice", String.valueOf(f8795b));
            map2.putAll(map);
            j.e("Record_Grant_Push_Permission_Devices", map2);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1219707296")) {
            iSurgeon3.surgeon$dispatch("1219707296", new Object[]{this});
        } else {
            HashMap map3 = new HashMap();
            map3.put("isNewDevice", String.valueOf(f8795b));
            map3.putAll(map);
            p.a("Record_Deny_Push_Permission_Devices", map3);
            j.e("Record_Deny_Push_Permission_Devices", map3);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1630744945")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1630744945", new Object[]{this})).booleanValue();
        } else if (!ib0.a.c().a("IS_ALREADY_DENY_POST_PERMISSION", false) && androidx.core.app.b.f(kb0.a.c().f(), "android.permission.POST_NOTIFICATIONS")) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            ib0.a.c().u("IS_ALREADY_DENY_POST_PERMISSION", true);
        }
    }

    public final boolean b(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135728267")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-135728267", new Object[]{this, activity})).booleanValue();
        }
        if (activity == null || Build.VERSION.SDK_INT < 33 || ContextCompat.a(activity, "android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        if (!ib0.a.c().a("IS_ALREADY_DENY_POST_PERMISSION", false)) {
            return true;
        }
        androidx.core.app.b.f(activity, "android.permission.POST_NOTIFICATIONS");
        return false;
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263744344")) {
            iSurgeon.surgeon$dispatch("263744344", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            f8795b = z10;
        }
    }

    public final void d(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575217996")) {
            iSurgeon.surgeon$dispatch("-575217996", new Object[]{this, activity, null});
            return;
        }
        if (activity == null) {
            return;
        }
        HashMap<String, String> map = f8796c;
        if (b(activity)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1624514531")) {
                iSurgeon2.surgeon$dispatch("1624514531", new Object[]{this});
            } else {
                HashMap map2 = new HashMap();
                map2.put("isNewDevice", String.valueOf(f8795b));
                map2.putAll(map);
                p.a("EVENT_PUSH_DISABLED_TO_ENABLED", map2);
                j.e("Record_Show_Push_Permission_Dialog_Devices", map2);
            }
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    androidx.core.app.b.e(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 20);
                } catch (Throwable th2) {
                    HashMap map3 = new HashMap();
                    String message = th2.getMessage();
                    if (message == null) {
                        message = CodeInputView.EMPTY_TEXT;
                    }
                    map3.put(AHESnapshotModel.KEY_ERROR_MSG, message);
                    j.f("Page_Push", "Request_Push_Permission_Error", map3);
                }
            }
        }
    }

    public final boolean e(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854529391")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1854529391", new Object[]{this, activity})).booleanValue();
        }
        if (activity == null || Build.VERSION.SDK_INT < 33 || ContextCompat.a(activity, "android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        return androidx.core.app.b.f(activity, "android.permission.POST_NOTIFICATIONS");
    }
}
