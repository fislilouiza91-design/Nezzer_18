package com.aliexpress.android.aeflash.reach;

import androidx.annotation.WorkerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.aeflash.utils.h;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/aeflash/reach/TRRuleRemoteService;", "Lcom/taobao/orange/OConfigListener;", "<init>", "()V", "Lkotlin/l;", "fetchRulesFromOrange", InitSecurityBridge.BLANK_STRING, "namespace", InitSecurityBridge.BLANK_STRING, "cacheInfo", "onConfigUpdate", "(Ljava/lang/String;Ljava/util/Map;)V", "fetchRulesFromOrangeAsync", "Companion", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TRRuleRemoteService implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ORANGE_KEY_TRRULE = "trrule";

    @NotNull
    public static final String ORANGE_NAMESPACE = "techreach_rule_config";

    @WorkerThread
    public final void fetchRulesFromOrange() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195957147")) {
            iSurgeon.surgeon$dispatch("-1195957147", new Object[]{this});
        } else {
            OrangeConfig.getInstance().registerListener(new String[]{ORANGE_NAMESPACE}, this, true);
        }
    }

    public final void fetchRulesFromOrangeAsync() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-302470999")) {
            iSurgeon.surgeon$dispatch("-302470999", new Object[]{this});
        } else {
            h.a.e(new a<l>() { // from class: com.aliexpress.android.aeflash.reach.TRRuleRemoteService.fetchRulesFromOrangeAsync.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m196invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m196invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1851214702")) {
                        iSurgeon2.surgeon$dispatch("-1851214702", new Object[]{this});
                    } else {
                        TRRuleRemoteService.this.fetchRulesFromOrange();
                    }
                }
            }, new kv1.l<Throwable, l>() { // from class: com.aliexpress.android.aeflash.reach.TRRuleRemoteService.fetchRulesFromOrangeAsync.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return l.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-651957596")) {
                        iSurgeon2.surgeon$dispatch("-651957596", new Object[]{this, th});
                    } else {
                        i.f(th, "it");
                        e.a.a(TRRuleRepo.INSTANCE.getTAG(), "on fetch rules async: ", th);
                    }
                }
            });
        }
    }

    public void onConfigUpdate(@Nullable String namespace, @Nullable Map<String, String> cacheInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527187989")) {
            iSurgeon.surgeon$dispatch("-527187989", new Object[]{this, namespace, cacheInfo});
            return;
        }
        Map configs = OrangeConfig.getInstance().getConfigs(ORANGE_NAMESPACE);
        if (configs != null && configs.size() > 0) {
            e eVar = e.a;
            TRRuleRepo tRRuleRepo = TRRuleRepo.INSTANCE;
            eVar.a(tRRuleRepo.getTAG(), " on Orange Fetched " + ((Object) namespace) + ": " + configs);
            String str = (String) configs.get(ORANGE_KEY_TRRULE);
            if (str != null) {
                try {
                    List<TRRule> tRRules = new TRRuleParser().parseTRRules(str);
                    if (tRRules != null) {
                        tRRuleRepo.replaceAllRules(tRRules);
                        l lVar = l.a;
                    }
                } catch (Exception e) {
                    eVar.a(TRRuleRepo.INSTANCE.getTAG(), " on fetch rules: ", e);
                    l lVar2 = l.a;
                }
            }
        }
        OrangeConfig.getInstance().unregisterListener(new String[]{ORANGE_NAMESPACE}, this);
    }
}
