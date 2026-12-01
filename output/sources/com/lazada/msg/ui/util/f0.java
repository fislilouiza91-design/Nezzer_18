package com.lazada.msg.ui.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f48200a = new ConcurrentHashMap(4);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f48201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f48202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f48203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f48204d;
    }

    public static class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final a f48205a;

        public b(a aVar) {
            this.f48205a = aVar;
        }

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs;
            String str2;
            a aVar = this.f48205a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1376113888")) {
                iSurgeon.surgeon$dispatch("-1376113888", new Object[]{this, str, map});
                return;
            }
            try {
                if (TextUtils.equals(str, aVar.f48203c) && (configs = OrangeConfig.getInstance().getConfigs(aVar.f48203c)) != null && (str2 = configs.get(aVar.f48204d)) != null) {
                    SharedPreferencesUtil.addStringSharedPreference(aVar.f48202b, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f0 f48206a = new f0();
    }

    public static f0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2066230773") ? (f0) iSurgeon.surgeon$dispatch("2066230773", new Object[0]) : c.f48206a;
    }

    @NonNull
    public final String b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        String str5;
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750887786")) {
            return (String) iSurgeon.surgeon$dispatch("750887786", new Object[]{this, str, str2, str3, str4});
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "662852692")) {
                str5 = (String) iSurgeon2.surgeon$dispatch("662852692", new Object[]{this, str3, str4});
            } else {
                str5 = str3 + "#" + str4;
            }
            a aVar2 = (a) this.f48200a.get(str5);
            if (aVar2 == null) {
                synchronized (f0.class) {
                    try {
                        aVar = (a) this.f48200a.get(str5);
                        if (aVar == null) {
                            aVar = new a();
                            aVar.f48202b = str;
                            aVar.f48203c = str3;
                            aVar.f48204d = str4;
                            String stringSharedPreference = SharedPreferencesUtil.getStringSharedPreference(str);
                            if (TextUtils.isEmpty(stringSharedPreference)) {
                                String config = OrangeConfig.getInstance().getConfig(str3, str4, "");
                                if (TextUtils.isEmpty(config)) {
                                    aVar.f48201a = str2;
                                } else {
                                    SharedPreferencesUtil.addStringSharedPreference(str, config);
                                    aVar.f48201a = config;
                                }
                            } else {
                                aVar.f48201a = stringSharedPreference;
                            }
                            this.f48200a.put(str5, aVar);
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "431113945")) {
                                iSurgeon3.surgeon$dispatch("431113945", new Object[]{this, str3, aVar});
                            } else {
                                OrangeConfig.getInstance().registerListener(new String[]{str3}, new b(aVar), true);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                aVar2 = aVar;
            }
            return aVar2.f48201a;
        } catch (Exception unused) {
            return str2;
        }
    }
}
