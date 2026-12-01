package com.alibaba.android.prefetchx;

import android.app.Application;
import java.io.Serializable;
import java.util.HashMap;
import uh.a;
import uh.e;
import uh.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PrefetchXLauncher implements Serializable {
    private static final long serialVersionUID = -8810965795436093671L;

    public void init(Application application, HashMap<String, Object> map) throws Throwable {
        try {
            f.a().b(application);
            f fVarA = f.a();
            fVarA.f16525d.a(new e(fVarA));
        } catch (Throwable th2) {
            a.c(th2);
        }
    }
}
