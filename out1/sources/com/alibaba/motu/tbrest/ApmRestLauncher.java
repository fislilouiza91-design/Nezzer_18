package com.alibaba.motu.tbrest;

import android.app.Application;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import fl.e;
import fl.g;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ApmRestLauncher implements Serializable {
    private static volatile boolean init = false;

    public static class a implements IApmEventListener {
        public final void onEvent(int i10) {
            if (i10 == 1) {
                fl.a aVar = g.f13409a;
                aVar.getClass();
                fl.a.f13388g.execute(new e(aVar));
            }
        }
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        ApmManager.addApmEventListener(new a());
    }
}
