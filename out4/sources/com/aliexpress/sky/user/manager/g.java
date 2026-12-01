package com.aliexpress.sky.user.manager;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.SettingsFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static g a;

    public static g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1831622989")) {
            return (g) iSurgeon.surgeon$dispatch("1831622989", new Object[0]);
        }
        aj1.j.d("UselessCodeDelete", "SkyAccountManager1", null);
        if (a == null) {
            synchronized (g.class) {
                try {
                    if (a == null) {
                        a = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void b(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, SettingsFragment.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588453591")) {
            iSurgeon.surgeon$dispatch("-1588453591", new Object[]{this, fragmentActivity, str, str2, str3, str4, null, null, aVar});
        } else {
            p61.b.a().b(fragmentActivity, str, str2, str3, str4, aVar);
        }
    }
}
