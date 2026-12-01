package com.aliexpress.android.aeaicart.service;

import android.app.Application;
import b61.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.config.CartDiversionSwitch;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.ShopcartCountResult;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zg0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/aliexpress/android/aeaicart/service/AiCartDIServiceImpl;", "Lcom/aliexpress/android/aeaicart/service/IAiCartDIService;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "configMap", "Lkotlin/l;", "processShopCartConfigChanged", "(Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, "shouldHandle", "()Z", InitSecurityBridge.BLANK_STRING, "getShopCartCache", "()I", "count", "setShopCartCache", "(I)V", "Lcom/aliexpress/service/task/task/async/a;", "taskManager", "Lb61/b;", "callback", "getShopcartCount", "(Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "addToCartNeedLogin", "Landroid/app/Application;", "application", "init", "(Landroid/app/Application;)V", "Z", "shopCartCountCache", "I", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AiCartDIServiceImpl extends IAiCartDIService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String CONFIG_KEY_CHECK_LOGIN = "add_cart_check_login";

    @NotNull
    private static final String CONFIG_NAMESPACE_SHOP_CART = "shop_cart_config";

    @NotNull
    private static final String TAG = "AiCartDIServiceImpl";
    private volatile boolean addToCartNeedLogin;
    private volatile int shopCartCountCache;

    public AiCartDIServiceImpl() {
        processShopCartConfigChanged(a.c(CONFIG_NAMESPACE_SHOP_CART, new androidx.credentials.playservices.a(this, 2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m101_init_$lambda0(AiCartDIServiceImpl aiCartDIServiceImpl, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009809367")) {
            iSurgeon.surgeon$dispatch("1009809367", new Object[]{aiCartDIServiceImpl, str, map});
        } else {
            i.f(aiCartDIServiceImpl, "this$0");
            aiCartDIServiceImpl.processShopCartConfigChanged(map);
        }
    }

    private final void processShopCartConfigChanged(Map<String, String> configMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285352041")) {
            iSurgeon.surgeon$dispatch("285352041", new Object[]{this, configMap});
            return;
        }
        if (configMap == null || !configMap.containsKey(CONFIG_KEY_CHECK_LOGIN)) {
            return;
        }
        try {
            this.addToCartNeedLogin = Boolean.parseBoolean(configMap.get(CONFIG_KEY_CHECK_LOGIN));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartDIService
    public boolean addToCartNeedLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1398971626") ? ((Boolean) iSurgeon.surgeon$dispatch("-1398971626", new Object[]{this})).booleanValue() : this.addToCartNeedLogin;
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartDIService
    public int getShopCartCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612945146") ? ((Integer) iSurgeon.surgeon$dispatch("-1612945146", new Object[]{this})).intValue() : this.shopCartCountCache;
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartDIService
    public void getShopcartCount(@Nullable com.aliexpress.service.task.task.async.a taskManager, @Nullable b callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525775424")) {
            iSurgeon.surgeon$dispatch("525775424", new Object[]{this, taskManager, callback});
            return;
        }
        if (callback != null) {
            ShopcartCountResult shopcartCountResult = new ShopcartCountResult();
            shopcartCountResult.isSuccess = true;
            shopcartCountResult.count = this.shopCartCountCache;
            BusinessResult businessResult = new BusinessResult(0);
            businessResult.setData(shopcartCountResult);
            callback.onBusinessResult(businessResult);
        }
    }

    public void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144211206")) {
            iSurgeon.surgeon$dispatch("1144211206", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartDIService
    public void setShopCartCache(int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927414468")) {
            iSurgeon.surgeon$dispatch("927414468", new Object[]{this, Integer.valueOf(count)});
        } else if (count != this.shopCartCountCache) {
            this.shopCartCountCache = count;
            b.b.b("ChangeShoppingCartCount", 100, EventCenter.b());
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartDIService
    public boolean shouldHandle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1901692558") ? ((Boolean) iSurgeon.surgeon$dispatch("-1901692558", new Object[]{this})).booleanValue() : CartDiversionSwitch.a.a();
    }
}
