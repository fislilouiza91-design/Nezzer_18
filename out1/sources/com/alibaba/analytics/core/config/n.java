package com.alibaba.analytics.core.config;

import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f8924e = {"ut_sample", "ut_stream", "ut_bussiness", "utap_system", "ap_alarm", "ap_counter", "ap_stat", "ut_realtime"};

    public class a implements OrangeConfigListenerV1 {
        public a() {
        }

        public final void onConfigUpdate(String str, boolean z10) {
            ph.e.f(null, "aGroupname", str, "aIsCached", Boolean.valueOf(z10));
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
            if (configs != null) {
                n.this.i(str, configs);
            }
        }
    }

    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f8926a = {1, 1, 2, 2, 4, 4, 8, 8};

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<UTDBConfigEntity> list;
            int[] iArr = this.f8926a;
            String[] strArr = n.f8924e;
            n nVar = n.this;
            nVar.f();
            synchronized (nVar) {
                list = nVar.f8905c;
            }
            nVar.a(list);
            int i10 = 0;
            int i11 = 0;
            do {
                for (int i12 = 0; i12 < 8; i12++) {
                    if (strArr[i12] != null && OrangeConfig.getInstance().getConfigs(strArr[i12]) != null) {
                        strArr[i12] = null;
                        i10++;
                    }
                }
                if (i10 == 8) {
                    break;
                }
                try {
                    Thread.sleep(iArr[i11] * 1000);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                i11++;
            } while (i11 <= iArr.length);
            for (int i13 = 0; i13 < 8; i13++) {
                String str = strArr[i13];
                if (str != null) {
                    nVar.e(str);
                }
            }
        }
    }

    @Override // com.alibaba.analytics.core.config.g
    public final void g() {
        try {
            OrangeConfig.getInstance().init(fh.c.E.f13359b);
            ph.o oVarB = ph.o.b();
            b bVar = new b();
            oVarB.getClass();
            ph.o.d(bVar);
            OrangeConfig.getInstance().registerListener(f8924e, new a());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
