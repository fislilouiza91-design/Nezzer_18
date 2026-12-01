package com.aliexpress.framework.antiseptic.utabtest;

import android.content.SharedPreferences;
import com.aidc.immortal.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CountryABTestWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final CountryABTestWrapper f27404b = new CountryABTestWrapper();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f27403a = f.b(new kv1.a<SharedPreferences>() { // from class: com.aliexpress.framework.antiseptic.utabtest.CountryABTestWrapper$sharedPreferences$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        public final SharedPreferences invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-40224486") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-40224486", new Object[]{this}) : a.f8351a.getSharedPreferences("ae_country_ab_exps", 0);
        }
    });

    public static final class a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27405a = new a();

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1785627770")) {
                iSurgeon.surgeon$dispatch("1785627770", new Object[]{this, str, map});
                return;
            }
            CountryABTestWrapper countryABTestWrapper = CountryABTestWrapper.f27404b;
            CountryABTestWrapper.a();
            try {
                countryABTestWrapper.c();
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    public static final void a() {
        CountryABTestWrapper countryABTestWrapper = f27404b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653103499")) {
            iSurgeon.surgeon$dispatch("653103499", new Object[]{countryABTestWrapper});
            return;
        }
        String customConfig = OrangeConfig.getInstance().getCustomConfig("ae_country_ab_exps", null);
        if (customConfig != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            SharedPreferences sharedPreferences = (SharedPreferences) (InstrumentAPI.support(iSurgeon2, "-68900238") ? iSurgeon2.surgeon$dispatch("-68900238", new Object[]{countryABTestWrapper}) : f27403a.getValue());
            i.e(sharedPreferences, "sharedPreferences");
            SharedPreferences.Editor editor = sharedPreferences.edit();
            i.e(editor, "editor");
            editor.putString("ae_country_ab_exps", customConfig);
            editor.apply();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330838069")) {
            iSurgeon.surgeon$dispatch("-330838069", new Object[]{this});
            return;
        }
        try {
            f27404b.c();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
        OrangeConfig.getInstance().registerListener(new String[]{"ae_country_ab_exps"}, a.f27405a, true);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763068000")) {
            iSurgeon.surgeon$dispatch("-1763068000", new Object[]{this});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            JSON.parseObject(((SharedPreferences) (InstrumentAPI.support(iSurgeon2, "-68900238") ? iSurgeon2.surgeon$dispatch("-68900238", new Object[]{f27404b}) : f27403a.getValue())).getString("ae_country_ab_exps", null));
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
