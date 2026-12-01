package com.aliexpress.android.moduleaisku.usecase.p001bottombar;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0005\b\u0087\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/moduleaisku/usecase/bottombar/AISkuBuyNowScene;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.FIELD})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface AISkuBuyNowScene {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @NotNull
    public static final String SCENE_PDP_BUY_NOW_CLICK = "pdp_buy_now_click";

    @NotNull
    public static final String SCENE_PDP_PRELOAD = "pdp_preload";

    @NotNull
    public static final String SCENE_SEMI_PRELOAD = "semi_preload";

    @NotNull
    public static final String SCENE_SKU_BUY_NOW_CLICK = "sku_buy_now_click";

    @NotNull
    public static final String SCENE_SKU_PRELOAD = "sku_preload";

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaisku.usecase.bottombar.AISkuBuyNowScene$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
    }
}
