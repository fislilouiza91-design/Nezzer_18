package com.aliexpress.android.aeaicart.service;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.intf.ICartChoiceBar;
import com.aliexpress.module.shopcart.service.intf.ICartCombineOrder;
import com.aliexpress.module.shopcart.service.intf.IFloatingbar;
import com.aliexpress.module.shopcart.service.pojo.AddOnDataBean;
import com.aliexpress.module.shopcart.service.widget.ICollectBillView;
import com.aliexpress.service.task.task.async.a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 V2\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u001bH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010$\u001a\u0004\u0018\u00010\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H&¢\u0006\u0004\b'\u0010(J-\u0010*\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b*\u0010+J9\u0010,\u001a\u00020\u00122\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b,\u0010#J'\u0010-\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b-\u0010.J1\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b2\u00103J-\u00108\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0006H&¢\u0006\u0004\b8\u00109J-\u0010;\u001a\u0004\u0018\u00010:2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0006H&¢\u0006\u0004\b;\u0010<J1\u0010>\u001a\u0004\u0018\u00010=2\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H&¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/H&¢\u0006\u0004\bI\u0010JJ9\u0010M\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\b\u0010L\u001a\u0004\u0018\u00010KH&¢\u0006\u0004\bM\u0010NJ#\u0010O\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH&¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0012H&¢\u0006\u0004\bQ\u0010\u0003J\u0019\u0010S\u001a\u00020\u00122\b\u0010R\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0012H&¢\u0006\u0004\bU\u0010\u0003¨\u0006X"}, d2 = {"Lcom/aliexpress/android/aeaicart/service/IAiCartService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "methodName", InitSecurityBridge.BLANK_STRING, "shouldHandleMethod", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "args", "Lcom/aliexpress/framework/base/AEBasicFragment;", "getNewFragment", "(Landroid/os/Bundle;)Lcom/aliexpress/framework/base/AEBasicFragment;", InitSecurityBridge.BLANK_STRING, "params", "Lb61/b;", "callback", "Lkotlin/l;", "addToShopCart", "(Ljava/util/Map;Lb61/b;)V", "Landroid/app/Activity;", "activity", "Lcom/aliexpress/service/task/task/async/a;", "taskManager", "addToShopCartWithLogin", "(Ljava/util/Map;Landroid/app/Activity;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "Lcom/alibaba/fastjson/JSONObject;", "asyncCart", "(Lcom/alibaba/fastjson/JSONObject;Lb61/b;)V", "queryCart", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;", "getAddOnCartInfo", "()Lcom/alibaba/fastjson/JSONObject;", "calculateTotalAmount", "(Ljava/util/Map;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "uniqueId", InitSecurityBridge.BLANK_STRING, "cartIds", "getSelectedItemsData", "(Ljava/lang/String;Ljava/util/List;)Lcom/alibaba/fastjson/JSONObject;", "bizScene", "queryCombineOrderInfo", "(Ljava/lang/String;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "queryCombineOrderInfoWithParams", "getFloatingbarData", "(Ljava/util/Map;)Lcom/alibaba/fastjson/JSONObject;", "Landroid/content/Context;", "context", "Lcom/aliexpress/module/shopcart/service/intf/IFloatingbar;", "getFloatingbar", "(Landroid/content/Context;Ljava/util/Map;)Lcom/aliexpress/module/shopcart/service/intf/IFloatingbar;", "Landroid/view/ViewGroup;", "parent", "attach", "Lcom/aliexpress/module/shopcart/service/widget/ICollectBillView;", "getCollectBillView", "(Landroid/content/Context;Landroid/view/ViewGroup;Z)Lcom/aliexpress/module/shopcart/service/widget/ICollectBillView;", "Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "getCartCombineOrderImpl", "(Landroid/content/Context;Landroid/view/ViewGroup;Z)Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "Lcom/aliexpress/module/shopcart/service/intf/ICartChoiceBar;", "getCartChoiceBarImpl", "(Landroid/content/Context;Ljava/util/Map;)Lcom/aliexpress/module/shopcart/service/intf/ICartChoiceBar;", "Lcom/aliexpress/module/shopcart/service/pojo/AddOnDataBean;", "getAddOnData", "()Lcom/aliexpress/module/shopcart/service/pojo/AddOnDataBean;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "showChoice2ProgressDialog", "(Landroidx/fragment/app/FragmentManager;Lcom/alibaba/fastjson/JSONObject;)V", "showChoice3ProgressDialog", "(Landroid/app/Activity;)V", "showChoiceProgressDialog", "(Landroid/content/Context;)V", "Lcom/aliexpress/module/shopcart/service/IShopCartService$IAddonViewListener;", "listener", "setAddonProgress", "(Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/module/shopcart/service/IShopCartService$IAddonViewListener;)V", "setEsMartData", "(Ljava/util/Map;)V", "initialize", "fusionRes", "popAddOnLayer", "(Lcom/alibaba/fastjson/JSONObject;)V", "updateGoogleCube", "Companion", "a", "ae-ai-cart-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class IAiCartService extends c {

    @NotNull
    public static final String ADB_PROP_KEY = "debug.cart.new_repo";

    @NotNull
    public static final String EXPERIMENT_NAMESPACE = "ae_android_cart_config_2023";

    @NotNull
    public static final String KEY_USE_NEW_CART = "useNewCartRepo";

    public abstract void addToShopCart(@NotNull Map<String, String> params, @Nullable b callback);

    public abstract void addToShopCartWithLogin(@NotNull Map<String, String> params, @Nullable Activity activity, @Nullable a taskManager, @Nullable b callback);

    public abstract void asyncCart(@NotNull JSONObject params, @Nullable b callback);

    public abstract void calculateTotalAmount(@NotNull Map<String, String> params, @Nullable a taskManager, @Nullable b callback);

    @Nullable
    public abstract JSONObject getAddOnCartInfo();

    @Nullable
    public abstract AddOnDataBean getAddOnData();

    @Nullable
    public abstract ICartChoiceBar getCartChoiceBarImpl(@Nullable Context context, @Nullable Map<String, String> params);

    @Nullable
    public abstract ICartCombineOrder getCartCombineOrderImpl(@Nullable Context context, @Nullable ViewGroup parent, boolean attach);

    @Nullable
    public abstract ICollectBillView getCollectBillView(@Nullable Context context, @Nullable ViewGroup parent, boolean attach);

    @Nullable
    public abstract IFloatingbar getFloatingbar(@Nullable Context context, @Nullable Map<String, String> params);

    @Nullable
    public abstract JSONObject getFloatingbarData(@Nullable Map<String, String> params);

    @Nullable
    public abstract AEBasicFragment getNewFragment(@Nullable Bundle args);

    @Nullable
    public abstract JSONObject getSelectedItemsData(@Nullable String uniqueId, @NotNull List<String> cartIds);

    public abstract void initialize();

    public abstract void popAddOnLayer(@Nullable JSONObject fusionRes);

    @Nullable
    public abstract JSONObject queryCart(@NotNull JSONObject params);

    public abstract void queryCombineOrderInfo(@Nullable String bizScene, @Nullable a taskManager, @Nullable b callback);

    public abstract void queryCombineOrderInfoWithParams(@Nullable Map<String, String> params, @Nullable a taskManager, @Nullable b callback);

    public abstract void setAddonProgress(@Nullable Context context, @Nullable Map<String, String> params, @Nullable IShopCartService.IAddonViewListener listener);

    public abstract void setEsMartData(@NotNull Map<String, String> params);

    public abstract boolean shouldHandleMethod(@NotNull String methodName);

    public abstract void showChoice2ProgressDialog(@Nullable FragmentManager fragmentManager, @Nullable JSONObject params);

    public abstract void showChoice3ProgressDialog(@Nullable Activity activity);

    public abstract void showChoiceProgressDialog(@Nullable Context context);

    public abstract void updateGoogleCube();
}
