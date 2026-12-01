package com.aliexpress.framework.antiseptic.aeabtest;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class RollbackManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f27399c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final RollbackManager f27401e = new RollbackManager();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f27397a = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.framework.antiseptic.aeabtest.RollbackManager$sharedPreferences$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        public final SharedPreferences invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1434288180") ? (SharedPreferences) iSurgeon.surgeon$dispatch("1434288180", new Object[]{this}) : a.f8351a.getSharedPreferences("ae-abtest", 0);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f27398b = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f27400d = f.b(new kv1.a<Integer>() { // from class: com.aliexpress.framework.antiseptic.aeabtest.RollbackManager$deviceHashCode$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final int invoke2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-4508277") ? ((Integer) iSurgeon.surgeon$dispatch("-4508277", new Object[]{this})).intValue() : Math.abs(ne.a.c(a.f8351a).hashCode());
        }
    });

    public static final class a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27402a = new a();

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "598976276")) {
                iSurgeon.surgeon$dispatch("598976276", new Object[]{this, str, map});
            } else {
                RollbackManager.a();
            }
        }
    }

    public static final void a() {
        RollbackManager rollbackManager = f27401e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801715365")) {
            iSurgeon.surgeon$dispatch("801715365", new Object[]{rollbackManager});
            return;
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("ae_android_abtest_config");
        if (configs != null) {
            try {
                SharedPreferences sharedPreferences = rollbackManager.b();
                i.e(sharedPreferences, "sharedPreferences");
                SharedPreferences.Editor editor = sharedPreferences.edit();
                i.e(editor, "editor");
                String str = configs.get("activateServerSampling");
                editor.putInt("activateServerSampling", str != null ? Integer.parseInt(str) : 0);
                String str2 = configs.get("ae_abtest_v2");
                if (str2 != null) {
                    editor.putBoolean("ae_abtest_v2", TextUtils.equals(str2, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
                }
                editor.apply();
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    public final SharedPreferences b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return (SharedPreferences) (InstrumentAPI.support(iSurgeon, "-1255551732") ? iSurgeon.surgeon$dispatch("-1255551732", new Object[]{this}) : f27397a.getValue());
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859988709")) {
            iSurgeon.surgeon$dispatch("1859988709", new Object[]{this});
            return;
        }
        try {
            RollbackManager rollbackManager = f27401e;
            rollbackManager.b().getBoolean("ae_abtest_v2", f27398b);
            f27399c = rollbackManager.b().getInt("activateServerSampling", 0);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
        OrangeConfig.getInstance().registerListener(new String[]{"ae_android_abtest_config"}, a.f27402a, true);
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885627286")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("885627286", new Object[]{this})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return (InstrumentAPI.support(iSurgeon2, "2083230721") ? ((Integer) iSurgeon2.surgeon$dispatch("2083230721", new Object[]{this})).intValue() : ((Number) f27400d.getValue()).intValue()) % 10000 <= f27399c;
    }

    @Deprecated(message = "老开关已经全量", replaceWith = @ReplaceWith(expression = "false", imports = {}))
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807633160")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("807633160", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
