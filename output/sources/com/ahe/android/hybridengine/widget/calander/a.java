package com.ahe.android.hybridengine.widget.calander;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends p4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f7812d;

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654709788")) {
            iSurgeon.surgeon$dispatch("-654709788", new Object[]{this, "selectedDate", str});
        } else {
            if (TextUtils.isEmpty("selectedDate") || TextUtils.isEmpty(str)) {
                return;
            }
            if (this.f7812d == null) {
                this.f7812d = new HashMap();
            }
            this.f7812d.put("selectedDate", str);
        }
    }
}
