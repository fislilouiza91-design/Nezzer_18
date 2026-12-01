package cj0;

import android.app.Application;
import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Application application, boolean z12) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732185718")) {
            iSurgeon.surgeon$dispatch("1732185718", new Object[]{application, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1822810244")) {
                iSurgeon2.surgeon$dispatch("1822810244", new Object[]{application});
                return;
            }
            try {
                string = application.getResources().getString(R.string.screenType);
            } catch (Resources.NotFoundException unused) {
                string = "phone";
            }
            c.n(string);
        }
    }
}
