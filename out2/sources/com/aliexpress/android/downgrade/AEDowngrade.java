package com.aliexpress.android.downgrade;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.bridge.AEDowngradeSDKBridge;
import com.aliexpress.android.downgrade.rule.AvailableBizRule;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import com.aliexpress.android.downgrade.strategy.DowngradeStrategy;
import com.aliexpress.android.downgrade.util.AppStatesUtils;
import com.aliexpress.android.downgrade.util.JsonParser;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.t;
import com.facebook.m;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import j20.a;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import m20.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010#\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0018\u0010!\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/aliexpress/android/downgrade/AEDowngrade;", "Landroid/os/Handler$Callback;", "<init>", "()V", "Lkotlin/l;", "initWorkHandlerThread", InitSecurityBridge.BLANK_STRING, "jsString", "saveBizConfig", "(Ljava/lang/String;)V", "saveGlobalConfig", "jsonString", "Lcom/aliexpress/android/downgrade/rule/AvailableBizRule;", "saveAndCleanAvailableConfig", "(Ljava/lang/String;)Lcom/aliexpress/android/downgrade/rule/AvailableBizRule;", "registerGlobalListener", "availableBizRule", "registerBizListener", "(Lcom/aliexpress/android/downgrade/rule/AvailableBizRule;)V", "startPerformanceMonitor", "Landroid/os/Message;", "msg", InitSecurityBridge.BLANK_STRING, "handleMessage", "(Landroid/os/Message;)Z", "bizName", "Lcom/aliexpress/android/downgrade/strategy/DowngradeStrategy;", "getDowngradeStrategy", "(Ljava/lang/String;)Lcom/aliexpress/android/downgrade/strategy/DowngradeStrategy;", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "debug", "init", "(Landroid/content/Context;Ljava/util/Map;Z)V", "Lk20/b;", "mStorage", "Lk20/b;", "Landroid/os/HandlerThread;", "mWorkHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "mWorkHandler", "Landroid/os/Handler;", "Lj20/a;", "mPerformanceMonitor", "Lj20/a;", "Companion", "a", "ae-android-downgrade_release"}, k = 1, mv = {1, 4, 0})
public final class AEDowngrade implements Handler.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MSG_AVAILABLE = 3;
    private static final int MSG_BIZ = 1;
    private static final int MSG_GLOBAL = 2;
    private static final String NULL_BIZ = "nullBiz";

    @NotNull
    public static final String TAG = "AEDowngrade";
    private static boolean isTest;
    private a mPerformanceMonitor;
    private k20.b mStorage;
    private Handler mWorkHandler;
    private HandlerThread mWorkHandlerThread;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final AtomicBoolean hasInit = new AtomicBoolean(false);

    @NotNull
    private static final e instance$delegate = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<AEDowngrade>() { // from class: com.aliexpress.android.downgrade.AEDowngrade$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AEDowngrade m602invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-224572506") ? (AEDowngrade) iSurgeon.surgeon$dispatch("-224572506", new Object[]{this}) : new AEDowngrade(null);
        }
    });

    /* JADX INFO: renamed from: com.aliexpress.android.downgrade.AEDowngrade$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AEDowngrade a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return (AEDowngrade) (InstrumentAPI.support(iSurgeon, "-1476829072") ? iSurgeon.surgeon$dispatch("-1476829072", new Object[]{this}) : AEDowngrade.instance$delegate.getValue());
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-912213734") ? ((Boolean) iSurgeon.surgeon$dispatch("-912213734", new Object[]{this})).booleanValue() : AEDowngrade.isTest;
        }

        public final void c(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "431882448")) {
                iSurgeon.surgeon$dispatch("431882448", new Object[]{this, Boolean.valueOf(z)});
            } else {
                AEDowngrade.isTest = z;
            }
        }
    }

    public static final class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1512031833")) {
                iSurgeon.surgeon$dispatch("1512031833", new Object[]{this, str, map});
                return;
            }
            String customConfig = OrangeConfig.getInstance().getCustomConfig(str, (String) null);
            d.b.a("AEDowngrade", m.c("get ", str, " biz config json: ", customConfig));
            if (customConfig != null) {
                Message.obtain(AEDowngrade.this.mWorkHandler, 1, customConfig).sendToTarget();
            }
        }
    }

    public static final class c implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "462739138")) {
                iSurgeon.surgeon$dispatch("462739138", new Object[]{this, str, map});
                return;
            }
            String customConfig = OrangeConfig.getInstance().getCustomConfig(str, (String) null);
            boolean zEquals = "ae_android_downgrade_global_config".equals(str);
            AEDowngrade aEDowngrade = AEDowngrade.this;
            d dVar = d.b;
            if (zEquals) {
                dVar.a("AEDowngrade", android.taobao.windvane.embed.a.c("get global json: ", customConfig));
                if (customConfig != null) {
                    Message.obtain(aEDowngrade.mWorkHandler, 2, customConfig).sendToTarget();
                    return;
                }
                return;
            }
            if (!"ae_android_downgrade_effective_biz".equals(str)) {
                dVar.a("AEDowngrade", "get json failed");
                return;
            }
            dVar.a("AEDowngrade", android.taobao.windvane.embed.a.c("get available json: ", customConfig));
            if (customConfig != null) {
                Message.obtain(aEDowngrade.mWorkHandler, 3, customConfig).sendToTarget();
            }
        }
    }

    private AEDowngrade() {
    }

    private final void initWorkHandlerThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048382205")) {
            iSurgeon.surgeon$dispatch("2048382205", new Object[]{this});
            return;
        }
        HandlerThread handlerThread = t.a ? new HandlerThread("downgradeThread", 19) : new HandlerThread("downgradeThread");
        this.mWorkHandlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.mWorkHandlerThread;
        if (handlerThread2 != null) {
            this.mWorkHandler = new Handler(handlerThread2.getLooper(), this);
        } else {
            i.m();
            throw null;
        }
    }

    private final void registerBizListener(AvailableBizRule availableBizRule) {
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714541653")) {
            iSurgeon.surgeon$dispatch("-714541653", new Object[]{this, availableBizRule});
            return;
        }
        d dVar = d.b;
        dVar.a("AEDowngrade", "into initBizListener");
        if ((availableBizRule != null ? availableBizRule.getBizMap() : null) == null) {
            dVar.a("AEDowngrade", "availableBizRule biz is null");
            return;
        }
        Map<String, String> bizMap = availableBizRule.getBizMap();
        if (bizMap == null || (setKeySet = bizMap.keySet()) == null) {
            return;
        }
        if (setKeySet.isEmpty()) {
            dVar.a("AEDowngrade", "availableBizRule keyset is null");
            return;
        }
        dVar.a("AEDowngrade", "keySet is " + setKeySet);
        Object[] array = setKeySet.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        for (String str : strArr) {
            OrangeConfig.getInstance().getCustomConfig(str, (String) null);
        }
        OrangeConfig.getInstance().registerListener(strArr, new b(), false);
    }

    private final void registerGlobalListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767153152")) {
            iSurgeon.surgeon$dispatch("767153152", new Object[]{this});
            return;
        }
        d.b.a("AEDowngrade", "register initGlobalListener, effective config. ");
        OrangeConfig.getInstance().getCustomConfig("ae_android_downgrade_effective_biz", (String) null);
        OrangeConfig.getInstance().getCustomConfig("ae_android_downgrade_global_config", (String) null);
        OrangeConfig.getInstance().registerListener(new String[]{"ae_android_downgrade_effective_biz", "ae_android_downgrade_global_config"}, new c(), false);
    }

    private final AvailableBizRule saveAndCleanAvailableConfig(String jsonString) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373517495")) {
            return (AvailableBizRule) iSurgeon.surgeon$dispatch("373517495", new Object[]{this, jsonString});
        }
        AvailableBizRule availableBizRuleA = JsonParser.a.a(jsonString);
        d.b.a("AEDowngrade", "Ava策略存储");
        k20.b bVar = this.mStorage;
        if (bVar != null) {
            bVar.b(availableBizRuleA);
        }
        k20.b bVar2 = this.mStorage;
        if (bVar2 != null) {
            bVar2.e(jsonString);
        }
        return availableBizRuleA;
    }

    private final void saveBizConfig(String jsString) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068775330")) {
            iSurgeon.surgeon$dispatch("1068775330", new Object[]{this, jsString});
            return;
        }
        k20.b bVar = this.mStorage;
        boolean zD = bVar != null ? bVar.d(jsString) : false;
        d dVar = d.b;
        if (zD) {
            dVar.a("AEDowngrade", "业务策略存储成功");
        } else {
            dVar.a("AEDowngrade", "业务策略存储失败");
        }
    }

    private final void saveGlobalConfig(String jsString) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005151070")) {
            iSurgeon.surgeon$dispatch("-2005151070", new Object[]{this, jsString});
            return;
        }
        k20.b bVar = this.mStorage;
        boolean zF = bVar != null ? bVar.f(jsString) : false;
        d dVar = d.b;
        if (zF) {
            dVar.a("AEDowngrade", "全局策略存储成功");
        } else {
            dVar.a("AEDowngrade", "全局策略存储失败");
        }
    }

    private final void startPerformanceMonitor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908492860")) {
            iSurgeon.surgeon$dispatch("-908492860", new Object[]{this});
            return;
        }
        if (this.mPerformanceMonitor == null) {
            Handler handler = this.mWorkHandler;
            if (handler == null) {
                i.m();
                throw null;
            }
            k20.b bVar = this.mStorage;
            if (bVar == null) {
                i.m();
                throw null;
            }
            a aVar = new a(handler, bVar);
            this.mPerformanceMonitor = aVar;
            aVar.a();
        }
    }

    @Keep
    @Nullable
    public final DowngradeStrategy getDowngradeStrategy(@Nullable String bizName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971456110")) {
            return (DowngradeStrategy) iSurgeon.surgeon$dispatch("1971456110", new Object[]{this, bizName});
        }
        k20.b bVar = this.mStorage;
        DefaultRule defaultRuleA = bVar != null ? bVar.a() : null;
        l20.a aVar = l20.a.a;
        d dVar = d.b;
        if (defaultRuleA == null || !defaultRuleA.getPower()) {
            dVar.a("AEDowngrade", "downgrade is not effective，get normal strategy");
            return aVar.c();
        }
        if (defaultRuleA.getDegrade()) {
            dVar.a("AEDowngrade", "biz downgrade is not effective，get device strategy");
            return aVar.a();
        }
        if (TextUtils.isEmpty(bizName)) {
            dVar.a("AEDowngrade", "bizName is empty，get global strategy");
            return aVar.b(defaultRuleA, NULL_BIZ);
        }
        k20.b bVar2 = this.mStorage;
        BusinessRule businessRuleC = bVar2 != null ? bVar2.c(bizName) : null;
        if (businessRuleC == null) {
            dVar.a("AEDowngrade", android.taobao.windvane.extra.uc.i.b("biName is ", bizName, "，but businessRule is null， get global strategy"));
            return aVar.b(defaultRuleA, bizName);
        }
        dVar.a("AEDowngrade", android.taobao.windvane.extra.uc.i.b("biName is ", bizName, "， get biz strategy"));
        DowngradeStrategy downgradeStrategyD = aVar.d(businessRuleC, defaultRuleA);
        return downgradeStrategyD != null ? downgradeStrategyD : aVar.b(defaultRuleA, bizName);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072823864")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1072823864", new Object[]{this, msg})).booleanValue();
        }
        i.g(msg, "msg");
        d.b.a("AEDowngrade", "obtain message " + msg.what);
        int i = msg.what;
        if (i == 1) {
            Object obj = msg.obj;
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            saveBizConfig((String) obj);
        } else if (i == 2) {
            Object obj2 = msg.obj;
            if (obj2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            saveGlobalConfig((String) obj2);
        } else if (i == 3) {
            Object obj3 = msg.obj;
            if (obj3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            AvailableBizRule availableBizRuleSaveAndCleanAvailableConfig = saveAndCleanAvailableConfig((String) obj3);
            if (availableBizRuleSaveAndCleanAvailableConfig != null) {
                registerBizListener(availableBizRuleSaveAndCleanAvailableConfig);
            }
        }
        return false;
    }

    public final void init(@Nullable Context context, @Nullable Map<String, ? extends Object> params, boolean debug) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550968947")) {
            iSurgeon.surgeon$dispatch("-550968947", new Object[]{this, context, params, Boolean.valueOf(debug)});
            return;
        }
        d dVar = d.b;
        dVar.b(debug);
        if (context == null) {
            dVar.a("AEDowngrade", "downgrade context is null, init failed");
            return;
        }
        AppStatesUtils.a aVar = AppStatesUtils.f;
        aVar.a().u(context);
        aVar.a().v(debug);
        if (hasInit.compareAndSet(false, true)) {
            dVar.a("AEDowngrade", "downgrade into init");
            this.mStorage = k20.d.a.a();
            initWorkHandlerThread();
            registerGlobalListener();
            WVPluginManager.registerPlugin(AEDowngradeSDKBridge.JS_BRIDGE_SDK_NAME, AEDowngradeSDKBridge.class, false);
            if (params == null) {
                dVar.a("AEDowngrade", "downgrade init params is null");
                return;
            }
            dVar.a("AEDowngrade", "downgrade get params: " + params);
            AppStatesUtils appStatesUtilsA = aVar.a();
            m20.e eVar = m20.e.a;
            appStatesUtilsA.t(eVar.a("appVersion", InitSecurityBridge.BLANK_STRING, params));
            aVar.a().y(eVar.a(InitSecurityBridge.ARGS_USER_ID, "0", params));
            aVar.a().z(eVar.a("deviceId", InitSecurityBridge.BLANK_STRING, params));
            aVar.a().x(eVar.a("process", InitSecurityBridge.BLANK_STRING, params));
            aVar.a().w(eVar.a("packageName", InitSecurityBridge.BLANK_STRING, params));
        }
    }

    public /* synthetic */ AEDowngrade(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
