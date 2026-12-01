package com.aliexpress.android.aeaicart.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.k;
import androidx.fragment.app.FragmentManager;
import b61.b;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aeaicart.config.CartDiversionSwitch;
import com.aliexpress.android.aeaicart.types.combineorder.CombineOrderInfo;
import com.aliexpress.android.aeaicart.types.manage.CapacityLimitDialogData;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeaicart.ui.boost.CartTemplatePreHot;
import com.aliexpress.android.aeaicart.ui.collectbill.CollectBillView;
import com.aliexpress.android.aeaicart.ui.island.AddonProgressManager;
import com.aliexpress.android.aeaicart.usecase.CapacityLimitDialogUseCase;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager;
import com.aliexpress.android.aeaicart.usecase.CartCoreService;
import com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.intf.ICartChoiceBar;
import com.aliexpress.module.shopcart.service.intf.ICartCombineOrder;
import com.aliexpress.module.shopcart.service.intf.IFloatingbar;
import com.aliexpress.module.shopcart.service.pojo.AddOnDataBean;
import com.aliexpress.module.shopcart.service.widget.ICollectBillView;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wu.a;
import wu.c;
import wu.d;
import wu.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u008d\u00012\u00020\u0001:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010$\u001a\u0004\u0018\u00010\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010*\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b*\u0010+J9\u0010,\u001a\u00020\u00122\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b,\u0010#J'\u0010-\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b-\u0010.J1\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b2\u00103J-\u00108\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00109J-\u0010;\u001a\u0004\u0018\u00010:2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010<J1\u0010>\u001a\u0004\u0018\u00010=2\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00122\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\bI\u0010JJ9\u0010M\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010/2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ#\u0010O\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bQ\u0010\u0003J\u0019\u0010S\u001a\u00020\u00122\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0012H\u0016¢\u0006\u0004\bU\u0010\u0003J\u0019\u0010X\u001a\u00020\u00122\b\u0010W\u001a\u0004\u0018\u00010VH\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010[J-\u0010\\\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\\\u0010\u0014J-\u0010]\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b]\u0010\u0014J\u0019\u0010_\u001a\u00020\u00042\b\u0010^\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b_\u0010`J/\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0012H\u0002¢\u0006\u0004\bc\u0010\u0003J+\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eH\u0002¢\u0006\u0004\be\u0010fJ?\u0010k\u001a\u00020\u00122\b\u0010g\u001a\u0004\u0018\u00010\u00042\b\u0010h\u001a\u0004\u0018\u00010\u00042\b\u0010i\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bk\u0010lJ3\u0010m\u001a\u00020\u00122\b\u0010g\u001a\u0004\u0018\u00010\u00042\b\u0010h\u001a\u0004\u0018\u00010\u00042\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0002¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u00020\u00122\b\u0010o\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0012H\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\u0012H\u0002¢\u0006\u0004\bs\u0010\u0003J\u0019\u0010w\u001a\u00020v2\b\u0010u\u001a\u0004\u0018\u00010tH\u0002¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\by\u0010TJ-\u0010z\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\b\u0010^\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\bz\u0010{J$\u0010\u007f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010}\u001a\u00020|2\b\u0010~\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J3\u0010\u0082\u0001\u001a\u00020\u00122\b\u0010}\u001a\u0004\u0018\u00010|2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0007\u0010\u0081\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001d\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u0084\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\u008c\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/aliexpress/android/aeaicart/service/AiCartServiceImpl;", "Lcom/aliexpress/android/aeaicart/service/IAiCartService;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "methodName", InitSecurityBridge.BLANK_STRING, "shouldHandleMethod", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "args", "Lcom/aliexpress/framework/base/AEBasicFragment;", "getNewFragment", "(Landroid/os/Bundle;)Lcom/aliexpress/framework/base/AEBasicFragment;", InitSecurityBridge.BLANK_STRING, "params", "Lb61/b;", "callback", "Lkotlin/l;", "addToShopCart", "(Ljava/util/Map;Lb61/b;)V", "Landroid/app/Activity;", "activity", "Lcom/aliexpress/service/task/task/async/a;", "taskManager", "addToShopCartWithLogin", "(Ljava/util/Map;Landroid/app/Activity;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "Lcom/alibaba/fastjson/JSONObject;", "asyncCart", "(Lcom/alibaba/fastjson/JSONObject;Lb61/b;)V", "queryCart", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;", "getAddOnCartInfo", "()Lcom/alibaba/fastjson/JSONObject;", "calculateTotalAmount", "(Ljava/util/Map;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "uniqueId", InitSecurityBridge.BLANK_STRING, "cartIds", "getSelectedItemsData", "(Ljava/lang/String;Ljava/util/List;)Lcom/alibaba/fastjson/JSONObject;", "bizScene", "queryCombineOrderInfo", "(Ljava/lang/String;Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "queryCombineOrderInfoWithParams", "getFloatingbarData", "(Ljava/util/Map;)Lcom/alibaba/fastjson/JSONObject;", "Landroid/content/Context;", "context", "Lcom/aliexpress/module/shopcart/service/intf/IFloatingbar;", "getFloatingbar", "(Landroid/content/Context;Ljava/util/Map;)Lcom/aliexpress/module/shopcart/service/intf/IFloatingbar;", "Landroid/view/ViewGroup;", "parent", "attach", "Lcom/aliexpress/module/shopcart/service/widget/ICollectBillView;", "getCollectBillView", "(Landroid/content/Context;Landroid/view/ViewGroup;Z)Lcom/aliexpress/module/shopcart/service/widget/ICollectBillView;", "Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "getCartCombineOrderImpl", "(Landroid/content/Context;Landroid/view/ViewGroup;Z)Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "Lcom/aliexpress/module/shopcart/service/intf/ICartChoiceBar;", "getCartChoiceBarImpl", "(Landroid/content/Context;Ljava/util/Map;)Lcom/aliexpress/module/shopcart/service/intf/ICartChoiceBar;", "Lcom/aliexpress/module/shopcart/service/pojo/AddOnDataBean;", "getAddOnData", "()Lcom/aliexpress/module/shopcart/service/pojo/AddOnDataBean;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "showChoice2ProgressDialog", "(Landroidx/fragment/app/FragmentManager;Lcom/alibaba/fastjson/JSONObject;)V", "showChoice3ProgressDialog", "(Landroid/app/Activity;)V", "showChoiceProgressDialog", "(Landroid/content/Context;)V", "Lcom/aliexpress/module/shopcart/service/IShopCartService$IAddonViewListener;", "listener", "setAddonProgress", "(Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/module/shopcart/service/IShopCartService$IAddonViewListener;)V", "setEsMartData", "(Ljava/util/Map;)V", "initialize", "fusionRes", "popAddOnLayer", "(Lcom/alibaba/fastjson/JSONObject;)V", "updateGoogleCube", "Landroid/app/Application;", "application", "init", "(Landroid/app/Application;)V", "isNewCartEnabled", "()Z", "addToCartForIsland", "addToCartNormal", "result", "resolveFailErrorCode", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/lang/String;", "assembleAddCartParams", "(Ljava/util/Map;)Ljava/util/Map;", "broadSyncFilterEvent", "requestParams", "extractItemIdsFromRequestParams", "(Ljava/util/Map;)Ljava/util/List;", AiCartServiceImpl.KEY_SITE_TYPE, AiCartServiceImpl.KEY_BUSINESS, "dataString", "itemIds", "broadcastAddCartSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "broadcastAllAddCartSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "businessType", "showAddCartSuccessToast", "(Ljava/lang/String;)V", "showAddCartFailToast", "showAsyncCartErrorToast", InitSecurityBridge.BLANK_STRING, "error", "Lcom/aliexpress/common/apibase/exception/AeResultException;", "convertToPDPException", "(Ljava/lang/Throwable;)Lcom/aliexpress/common/apibase/exception/AeResultException;", "syncCartBadgeCount", "trackAddCartPrice", "(Ljava/util/Map;Lcom/alibaba/fastjson/JSONObject;)V", "Lt20/a;", "ctx", "itemInfo", "buildItemResult", "(Lt20/a;Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;", "itemInfos", "collectItemsByCartIds", "(Lt20/a;Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;)V", "hostPage", "getNewAddonProgress", "(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "Lcom/aliexpress/android/aeaicart/usecase/CapacityLimitDialogUseCase;", "capacityLimitDialogUseCase$delegate", "Lkotlin/e;", "getCapacityLimitDialogUseCase", "()Lcom/aliexpress/android/aeaicart/usecase/CapacityLimitDialogUseCase;", "capacityLimitDialogUseCase", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AiCartServiceImpl extends IAiCartService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String CART_EVENT = "CartEvent";
    private static final int CART_FILTER_REFRESH_EVENT_ID = 3004;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String ERROR_CODE_BUSINESS_ERROR = "ADD-CART-ERROR-BUSINESS-ERROR";

    @NotNull
    private static final String ERROR_CODE_NETWORK = "NETWORK-ERROR";

    @NotNull
    private static final String ERROR_CODE_OVER_LIMIT = "ADD-CART-ERROR-OVER-LIMIT";
    private static final int ES_MART_H5_NOTIFY_NATIVE_REFRESH = 22201;

    @NotNull
    private static final String KEY_ADD_SOURCE_CHANNEL = "addSourceChannel";

    @NotNull
    private static final String KEY_BUSINESS = "business";

    @NotNull
    private static final String KEY_SITE_TYPE = "siteType";
    private static final int NEED_ROLLBACK_EVENT_ID = 2001;

    @NotNull
    private static final String SITE_TYPE_CART_ADD_ON = "cartAddOnItem";

    @NotNull
    private static final String SITE_TYPE_ISLAND = "island";

    @NotNull
    private static final String SITE_TYPE_ISLAND_PDP = "islandPdp";

    @Nullable
    private static volatile AiCartServiceImpl instance;

    /* JADX INFO: renamed from: capacityLimitDialogUseCase$delegate, reason: from kotlin metadata */
    @NotNull
    private final e capacityLimitDialogUseCase;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final AiCartServiceImpl a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2071238050") ? (AiCartServiceImpl) iSurgeon.surgeon$dispatch("2071238050", new Object[]{this}) : AiCartServiceImpl.instance;
        }

        @JvmStatic
        public final boolean b(@Nullable JSONObject jSONObject) {
            Long lI;
            Integer numH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "791608170")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("791608170", new Object[]{this, jSONObject})).booleanValue();
            }
            if (jSONObject != null) {
                String string = jSONObject.getString("openMaxTimes");
                int iIntValue = (string == null || (numH = s.h(string)) == null) ? 0 : numH.intValue();
                String string2 = jSONObject.getString("xminsOpen");
                long jLongValue = (string2 == null || (lI = s.i(string2)) == null) ? 0L : lI.longValue();
                boolean zA = i.a(jSONObject.getString("canAddOn"), "true");
                String string3 = jSONObject.getString("itemCallUrl");
                if (string3 != null) {
                    String string4 = jSONObject.getString("fusionShowId");
                    if (string4 == null) {
                        string4 = InitSecurityBridge.BLANK_STRING;
                    }
                    if (!zA) {
                        l.e("AddOnNjLog", "realPopAddOnLayer: canAddOn=false", new Object[0]);
                        return false;
                    }
                    a aVar = a.a;
                    if (aVar.a(string4) < iIntValue && System.currentTimeMillis() - aVar.b(string4) >= jLongValue * ((long) 60) * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC)) {
                        String string5 = jSONObject.getString("pageFrom");
                        if (string5 != null && string5.length() != 0) {
                            string3 = Uri.parse(string3).buildUpon().appendQueryParameter("pageFrom", string5).toString();
                        }
                        i.e(string3, "if (!pageFrom.isNullOrEm…        url\n            }");
                        Nav.d(com.aidc.immortal.a.a).z(string3);
                        aVar.c(string4);
                        aVar.d(string4);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static final class b implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Map<String, String> b;
        public final /* synthetic */ b61.b c;

        public b(Map<String, String> map, b61.b bVar) {
            this.b = map;
            this.c = bVar;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1952047716")) {
                iSurgeon.surgeon$dispatch("1952047716", new Object[]{this});
                return;
            }
            BusinessResult businessResult = new BusinessResult(1);
            businessResult.mResultCode = 1;
            businessResult.setData(new AeResultException("ADD-CART-ERROR-NOT-LOGIN", null, null));
            b61.b bVar = this.c;
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2057956873")) {
                iSurgeon.surgeon$dispatch("2057956873", new Object[]{this});
            } else {
                AiCartServiceImpl.this.addToShopCart(this.b, this.c);
            }
        }
    }

    public static final class c implements IFloatingbar {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.android.aeaicart.ui.island.c a;

        public c(com.aliexpress.android.aeaicart.ui.island.c cVar) {
            this.a = cVar;
        }

        @NotNull
        public final View getView() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "458891234") ? (View) iSurgeon.surgeon$dispatch("458891234", new Object[]{this}) : this.a.f();
        }
    }

    public AiCartServiceImpl() {
        instance = this;
        this.capacityLimitDialogUseCase = f.b(new kv1.a<CapacityLimitDialogUseCase>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$capacityLimitDialogUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CapacityLimitDialogUseCase m102invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1576780287") ? (CapacityLimitDialogUseCase) iSurgeon.surgeon$dispatch("1576780287", new Object[]{this}) : new CapacityLimitDialogUseCase();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$2] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$4] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void addToCartForIsland(final Map<String, String> params, b61.b callback) {
        final b61.b bVar;
        Object obj;
        BusinessResult businessResult;
        IGalaxyComponent iGalaxyComponent;
        Object obj2;
        Object obj3;
        Object obj4;
        List<IGalaxyComponent> listC;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935610160")) {
            iSurgeon.surgeon$dispatch("-935610160", new Object[]{this, params, callback});
            return;
        }
        try {
            Map<String, Object> mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.Island.INSTANCE);
            if (mapA == null) {
                addToCartNormal(params, callback);
                return;
            }
            Object obj5 = mapA.get("ultronContext");
            Object obj6 = null;
            t20.a aVar = obj5 instanceof t20.a ? (t20.a) obj5 : null;
            if (aVar == null || (listC = aVar.c()) == null) {
                iGalaxyComponent = null;
            } else {
                Iterator<T> it = listC.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(((IGalaxyComponent) next).getType(), "cart_island"));
                iGalaxyComponent = (IGalaxyComponent) next;
            }
            if (iGalaxyComponent == null) {
                addToCartNormal(params, callback);
                return;
            }
            String str = params.get("operationType");
            String str2 = "ISLAND_ASYNC_ADD";
            if (str != null) {
                if (str.length() == 0) {
                    str = "ISLAND_ASYNC_ADD";
                }
                str2 = str;
            }
            Pair pair = new Pair("operationType", str2);
            try {
                obj2 = Result.constructor-impl(JSON.parseArray(params.get("addItems")));
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Pair pair2 = new Pair("addItemVOS", obj2);
            try {
                obj3 = Result.constructor-impl(JSON.parseArray(params.get("deleteItemVOS")));
            } catch (Throwable th2) {
                obj3 = Result.constructor-impl(g.a(th2));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, pair2, new Pair("deleteItemVOS", obj3)});
            String str3 = params.get(KEY_SITE_TYPE);
            if (str3 == null) {
                str3 = SITE_TYPE_ISLAND;
            }
            LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{new Pair(KEY_SITE_TYPE, str3), new Pair("asyncParam", linkedHashMapK)});
            String str4 = params.get("bizParams");
            if (str4 != null) {
                linkedHashMapK2.put("bizParams", str4);
            }
            try {
                String str5 = params.get("detailDealToast");
                obj4 = Result.constructor-impl(str5 != null ? Boolean.valueOf(Boolean.parseBoolean(str5)) : null);
            } catch (Throwable th3) {
                obj4 = Result.constructor-impl(g.a(th3));
            }
            if (!Result.isFailure-impl(obj4)) {
                obj6 = obj4;
            }
            Boolean bool = (Boolean) obj6;
            final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            d.a.k(new LinkedHashMap(), "addCartAsync");
            bVar = callback;
            try {
                com.aliexpress.android.aeaicart.repo.repository.a.a.g(CartScene.Island.INSTANCE, iGalaxyComponent, linkedHashMapK2, new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                        invoke((Map<String, ? extends Object>) obj7);
                        return kotlin.l.a;
                    }

                    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
                    public final void invoke(@NotNull Map<String, ? extends Object> map) {
                        JSONObject jSONObject;
                        Object obj7;
                        JSONObject fields;
                        Object obj8;
                        List<IGalaxyComponent> listC2;
                        Object next2;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "921773146")) {
                            iSurgeon2.surgeon$dispatch("921773146", new Object[]{this, map});
                            return;
                        }
                        i.f(map, "receivedData");
                        if (booleanRef.element) {
                            return;
                        }
                        if (map.containsKey("ultronContext")) {
                            Object obj9 = map.get("ultronContext");
                            t20.a aVar2 = obj9 instanceof t20.a ? (t20.a) obj9 : null;
                            if (aVar2 == null || (listC2 = aVar2.c()) == null) {
                                fields = null;
                            } else {
                                Iterator<T> it2 = listC2.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                } while (!i.a(((IGalaxyComponent) next2).getType(), "cart_island"));
                                IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) next2;
                                if (iGalaxyComponent2 != null) {
                                    fields = iGalaxyComponent2.getFields();
                                } else {
                                    fields = null;
                                }
                            }
                            Object obj10 = fields != null ? fields.get("addItemNotice") : null;
                            Map map2 = obj10 instanceof Map ? (Map) obj10 : null;
                            jSONObject = (map2 == null || (obj8 = map2.get("addItemResult")) == null) ? null : new JSONObject((Map) obj8);
                        } else {
                            jSONObject = new JSONObject(map);
                        }
                        if (jSONObject != null) {
                            jSONObject.put("asyncAddStreamMode", Boolean.TRUE);
                        }
                        String string = jSONObject != null ? jSONObject.getString("cartId") : null;
                        if (string == null || string.length() == 0) {
                            d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, this.resolveFailErrorCode(jSONObject))}), "addCartAsyncFail");
                            CapacityLimitDialogData capacityLimitDialogDataC = this.getCapacityLimitDialogUseCase().c(jSONObject);
                            if (capacityLimitDialogDataC != null) {
                                JSONObject jSONObject2 = new JSONObject(params.size());
                                for (Map.Entry<String, String> entry : params.entrySet()) {
                                    jSONObject2.put(entry.getKey(), entry.getValue());
                                }
                                this.getCapacityLimitDialogUseCase().d(jSONObject2, jSONObject, capacityLimitDialogDataC, bVar);
                            } else {
                                BusinessResult businessResult2 = new BusinessResult(1);
                                businessResult2.setData(jSONObject);
                                businessResult2.mResultCode = 1;
                                b bVar2 = bVar;
                                if (bVar2 != null) {
                                    bVar2.onBusinessResult(businessResult2);
                                }
                            }
                            booleanRef.element = true;
                            return;
                        }
                        BusinessResult businessResult3 = new BusinessResult(0);
                        businessResult3.setData(jSONObject);
                        businessResult3.mResultCode = 0;
                        b bVar3 = bVar;
                        if (bVar3 != null) {
                            bVar3.onBusinessResult(businessResult3);
                        }
                        booleanRef.element = true;
                        this.broadSyncFilterEvent();
                        AiCartServiceImpl.broadcastAddCartSuccess$default(this, params.get("siteType"), params.get("business"), jSONObject != null ? jSONObject.toJSONString() : null, null, 8, null);
                        this.broadcastAllAddCartSuccess(params.get("siteType"), params.get("business"), this.extractItemIdsFromRequestParams(params));
                        if (!zBooleanValue) {
                            this.showAddCartSuccessToast(params.get("business"));
                        }
                        try {
                            try {
                                obj7 = Result.constructor-impl(JSON.parseArray(params.get("addItems")));
                            } catch (Throwable th4) {
                                obj7 = Result.constructor-impl(g.a(th4));
                            }
                            if (Result.isFailure-impl(obj7)) {
                                obj7 = null;
                            }
                            c.b(null, jSONObject, (JSONArray) obj7, 1);
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th5) {
                            Result.constructor-impl(g.a(th5));
                        }
                        d.a.k(new LinkedHashMap(), "addCartAsyncSuccess");
                    }
                }, AiCartServiceImpl$addToCartForIsland$1$3.INSTANCE, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartForIsland$1$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                        invoke((Throwable) obj7);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Throwable th4) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "532676876")) {
                            iSurgeon2.surgeon$dispatch("532676876", new Object[]{this, th4});
                            return;
                        }
                        i.f(th4, "error");
                        if (!booleanRef.element) {
                            BusinessResult businessResult2 = new BusinessResult(1);
                            businessResult2.mResultCode = 1;
                            b bVar2 = bVar;
                            if (bVar2 != null) {
                                bVar2.onBusinessResult(businessResult2);
                            }
                            booleanRef.element = true;
                            d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, "NETWORK-ERROR")}), "addCartAsyncFail");
                        }
                        try {
                            String message = th4.getMessage();
                            if (message == null) {
                                message = "unknown";
                            }
                            ke.i.H("Cart", "asyncCartFailure", (String) null, i0.k(new Pair[]{new Pair("errorMsg", message)}));
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th5) {
                            Result.constructor-impl(g.a(th5));
                        }
                    }
                });
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th4) {
                th = th4;
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                businessResult = new BusinessResult(1);
                businessResult.mResultCode = 1;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
                d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, ERROR_CODE_NETWORK)}), "addCartAsyncFail");
            }
        } catch (Throwable th5) {
            th = th5;
            bVar = callback;
        }
        obj = Result.constructor-impl(g.a(th));
        if (Result.exceptionOrNull-impl(obj) != null) {
            businessResult = new BusinessResult(1);
            businessResult.mResultCode = 1;
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
            d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, ERROR_CODE_NETWORK)}), "addCartAsyncFail");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartNormal$2] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.aliexpress.android.aeaicart.service.AiCartServiceImpl$addToCartNormal$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void addToCartNormal(final Map<String, String> params, final b61.b callback) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864703825")) {
            iSurgeon.surgeon$dispatch("864703825", new Object[]{this, params, callback});
            return;
        }
        Map<String, String> mapAssembleAddCartParams = assembleAddCartParams(params);
        try {
            String str = params.get("detailDealToast");
            obj = Result.constructor-impl(str != null ? Boolean.valueOf(Boolean.parseBoolean(str)) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        final boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        final boolean zEquals = "true".equals(params.get("addCartMutely"));
        final List<String> listExtractItemIdsFromRequestParams = extractItemIdsFromRequestParams(mapAssembleAddCartParams);
        d.a.k(new LinkedHashMap(), "addCart");
        iu.c.a.c(mapAssembleAddCartParams, new p<JSONObject, Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.addToCartNormal.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((JSONObject) obj2, (Map<String, ? extends Object>) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "179961269")) {
                    iSurgeon2.surgeon$dispatch("179961269", new Object[]{this, jSONObject, map});
                    return;
                }
                i.f(jSONObject, "result");
                i.f(map, "<anonymous parameter 1>");
                String string = jSONObject.getString("cartId");
                boolean booleanValue = jSONObject.getBooleanValue("isSuccess");
                BusinessResult businessResult = new BusinessResult(0);
                businessResult.setData(jSONObject);
                if (!booleanValue && (string == null || string.length() == 0)) {
                    d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, this.resolveFailErrorCode(jSONObject))}), "addCartFail");
                    CapacityLimitDialogData capacityLimitDialogDataC = this.getCapacityLimitDialogUseCase().c(jSONObject);
                    if (capacityLimitDialogDataC == null) {
                        businessResult.mResultCode = 1;
                        b61.b bVar = callback;
                        if (bVar != null) {
                            bVar.onBusinessResult(businessResult);
                        }
                        this.showAddCartFailToast();
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(params.size());
                    for (Map.Entry<String, String> entry : params.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                    this.getCapacityLimitDialogUseCase().d(jSONObject2, jSONObject, capacityLimitDialogDataC, callback);
                    return;
                }
                businessResult.mResultCode = 0;
                b61.b bVar2 = callback;
                if (bVar2 != null) {
                    bVar2.onBusinessResult(businessResult);
                }
                this.broadSyncFilterEvent();
                if (!zEquals) {
                    this.broadcastAddCartSuccess(params.get(AiCartServiceImpl.KEY_SITE_TYPE), params.get(AiCartServiceImpl.KEY_BUSINESS), jSONObject.toJSONString(), listExtractItemIdsFromRequestParams);
                }
                if (!zEquals) {
                    this.broadcastAllAddCartSuccess(params.get(AiCartServiceImpl.KEY_SITE_TYPE), params.get(AiCartServiceImpl.KEY_BUSINESS), listExtractItemIdsFromRequestParams);
                }
                if (!zBooleanValue) {
                    this.showAddCartSuccessToast(params.get(AiCartServiceImpl.KEY_BUSINESS));
                }
                this.syncCartBadgeCount(jSONObject);
                this.trackAddCartPrice(params, jSONObject);
                try {
                    wu.c.b(params, null, null, 6);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
                d.a.k(new LinkedHashMap(), "addCartSuccess");
            }
        }, new kv1.l<Exception, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.addToCartNormal.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Exception) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Exception exc) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1198818151")) {
                    iSurgeon2.surgeon$dispatch("1198818151", new Object[]{this, exc});
                    return;
                }
                i.f(exc, "<anonymous parameter 0>");
                BusinessResult businessResult = new BusinessResult(1);
                businessResult.mResultCode = 1;
                b61.b bVar = callback;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
                this.showAddCartFailToast();
                d.a.k(i0.k(new Pair[]{new Pair(INoCaptchaComponent.errorCode, AiCartServiceImpl.ERROR_CODE_NETWORK)}), "addCartFail");
            }
        });
    }

    private final Map<String, String> assembleAddCartParams(Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262649399")) {
            return (Map) iSurgeon.surgeon$dispatch("-262649399", new Object[]{this, params});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (params.get("addItems") != null) {
            String str = params.get("addItems");
            if (str != null) {
                linkedHashMap.put("addItems", str);
            }
            String str2 = params.get(KEY_SITE_TYPE);
            if (str2 != null) {
                linkedHashMap.put(KEY_SITE_TYPE, str2);
            }
            String str3 = params.get(KEY_BUSINESS);
            if (str3 != null) {
                linkedHashMap.put(KEY_BUSINESS, str3);
            }
            String strG = params.get("shipToCountry");
            if (strG == null) {
                strG = tg0.e.q().g();
            }
            i.e(strG, "params[\"shipToCountry\"]\n…getInstance().countryCode");
            linkedHashMap.put("shipToCountry", strG);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_ADD_SOURCE_CHANNEL, params.get(KEY_ADD_SOURCE_CHANNEL));
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "bizParams.toJSONString()");
            linkedHashMap.put("bizParams", jSONString);
            return linkedHashMap;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("itemId", params.get("productId"));
        jSONObject2.put("skuId", params.get("skuId"));
        jSONObject2.put("quantity", params.get("productCount"));
        jSONObject2.put("skuAttr", params.get("skuAttr"));
        jSONObject2.put("fulfillmentservice", params.get("logisticsCompany"));
        jSONObject2.put("carAdditionalInfo", params.get("carAdditionalInfo"));
        JSONArray jSONArray = new JSONArray();
        jSONArray.add(jSONObject2);
        String jSONString2 = jSONArray.toJSONString();
        i.e(jSONString2, "JSONArray().apply { add(item) }.toJSONString()");
        linkedHashMap.put("addItems", jSONString2);
        String strG2 = tg0.e.q().g();
        i.e(strG2, "getInstance().countryCode");
        linkedHashMap.put("shipToCountry", strG2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(KEY_ADD_SOURCE_CHANNEL, params.get(KEY_ADD_SOURCE_CHANNEL));
        String jSONString3 = jSONObject3.toJSONString();
        i.e(jSONString3, "bizParams.toJSONString()");
        linkedHashMap.put("bizParams", jSONString3);
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void broadSyncFilterEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904779935")) {
            iSurgeon.surgeon$dispatch("904779935", new Object[]{this});
            return;
        }
        EventCenter eventCenterB = EventCenter.b();
        EventType eventTypeBuild = EventType.build(CART_EVENT, CART_FILTER_REFRESH_EVENT_ID);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageId", (Object) null);
        jSONObject.put("fromRepoType", "none");
        kotlin.l lVar = kotlin.l.a;
        eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void broadcastAddCartSuccess(String siteType, String business, String dataString, List<String> itemIds) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075949198")) {
            iSurgeon.surgeon$dispatch("-1075949198", new Object[]{this, siteType, business, dataString, itemIds});
            return;
        }
        EventCenter eventCenterB = EventCenter.b();
        EventBean eventBeanBuild = EventBean.build(EventType.build("ShopCartEvent", 101));
        JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b(KEY_SITE_TYPE, siteType, KEY_BUSINESS, business);
        List<String> list = itemIds;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = itemIds.iterator();
            while (it.hasNext()) {
                jSONArray.add((String) it.next());
            }
            kotlin.l lVar = kotlin.l.a;
            jSONObjectB.put("itemIds", jSONArray);
        }
        eventBeanBuild.object = jSONObjectB;
        eventCenterB.d(eventBeanBuild);
        ju.a.a.a(i0.k(new Pair[]{new Pair(KEY_SITE_TYPE, siteType), new Pair(KEY_BUSINESS, business), new Pair(AHEWrapperView.DATA, dataString)}), "AELegoCartDidRefresh");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void broadcastAddCartSuccess$default(AiCartServiceImpl aiCartServiceImpl, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = null;
        }
        aiCartServiceImpl.broadcastAddCartSuccess(str, str2, str3, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void broadcastAllAddCartSuccess(String siteType, String business, List<String> itemIds) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009827879")) {
            iSurgeon.surgeon$dispatch("1009827879", new Object[]{this, siteType, business, itemIds});
            return;
        }
        EventCenter eventCenterB = EventCenter.b();
        EventBean eventBeanBuild = EventBean.build(EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_DECODESO_FAIL));
        JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b(KEY_SITE_TYPE, siteType, KEY_BUSINESS, business);
        List<String> list = itemIds;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = itemIds.iterator();
            while (it.hasNext()) {
                jSONArray.add((String) it.next());
            }
            kotlin.l lVar = kotlin.l.a;
            jSONObjectB.put("itemIds", jSONArray);
        }
        eventBeanBuild.object = jSONObjectB;
        eventCenterB.d(eventBeanBuild);
    }

    private final JSONObject buildItemResult(t20.a ctx, JSONObject itemInfo) {
        String string;
        String string2;
        List<IGalaxyComponent> listC;
        Object next;
        JSONObject fields;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415777199")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1415777199", new Object[]{this, ctx, itemInfo});
        }
        if (itemInfo != null && (string = itemInfo.getString("skuId")) != null && (string2 = itemInfo.getString("itemId")) != null && (listC = ctx.c()) != null) {
            Iterator<T> it = listC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) next;
                JSONObject fields2 = iGalaxyComponent.getFields();
                Object obj2 = fields2 != null ? fields2.get("itemView") : null;
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                if (i.a(iGalaxyComponent.getType(), "app_cart_product_component_group_ahe") || i.a(iGalaxyComponent.getType(), "app_cart_product_component_group")) {
                    if (!i.a(map != null ? map.get("skuId") : null, string)) {
                        continue;
                    } else if (i.a(map != null ? map.get("itemId") : null, string2)) {
                        if (!"nn".equalsIgnoreCase((map == null || (obj = map.get("productType")) == null) ? null : obj.toString())) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) next;
            if (iGalaxyComponent2 == null || (fields = iGalaxyComponent2.getFields()) == null) {
                return null;
            }
            Object obj3 = fields.get("itemView");
            Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
            Object obj4 = fields.get("checkbox");
            Map map3 = obj4 instanceof Map ? (Map) obj4 : null;
            Object obj5 = fields.get("quantityView");
            Map map4 = obj5 instanceof Map ? (Map) obj5 : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("itemId", map2 != null ? map2.get("itemId") : null);
            jSONObject.put("skuId", map2 != null ? map2.get("skuId") : null);
            Object obj6 = map2 != null ? map2.get("sku") : null;
            Map map5 = obj6 instanceof Map ? (Map) obj6 : null;
            jSONObject.put("skuInfo", map5 != null ? map5.get("skuInfo") : null);
            jSONObject.put(INoCaptchaComponent.status, map2 != null ? map2.get(INoCaptchaComponent.status) : null);
            jSONObject.put("img", map2 != null ? map2.get("img") : null);
            jSONObject.put("selected", map3 != null ? map3.get("selected") : null);
            jSONObject.put("quantity", map4 != null ? map4.get("current") : null);
            jSONObject.put("cart2PdpParams", fields.get("cart2PdpParams"));
            Object obj7 = fields.get("priceViews");
            List list = obj7 instanceof List ? (List) obj7 : null;
            if (list != null) {
                for (Object obj8 : list) {
                    Map map6 = obj8 instanceof Map ? (Map) obj8 : null;
                    if (i.a(map6 != null ? map6.get("priceType") : null, "retailPrice")) {
                        jSONObject.put("retailPrice", obj8);
                    }
                }
            }
            return jSONObject;
        }
        return null;
    }

    private final void collectItemsByCartIds(t20.a ctx, List<String> cartIds, JSONObject itemInfos) {
        List<IGalaxyComponent> listC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39036395")) {
            iSurgeon.surgeon$dispatch("39036395", new Object[]{this, ctx, cartIds, itemInfos});
            return;
        }
        if (ctx == null || (listC = ctx.c()) == null) {
            return;
        }
        for (IGalaxyComponent iGalaxyComponent : listC) {
            if (i.a(iGalaxyComponent.getType(), "app_cart_product_component_group_ahe") || i.a(iGalaxyComponent.getType(), "app_cart_product_component_group")) {
                JSONObject fields = iGalaxyComponent.getFields();
                Object obj = fields != null ? fields.get("itemView") : null;
                Map map = obj instanceof Map ? (Map) obj : null;
                Object obj2 = map != null ? map.get("cartId") : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str != null && cartIds.contains(str)) {
                    itemInfos.put(str, iGalaxyComponent.getFields());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AeResultException convertToPDPException(Throwable error) {
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271587060")) {
            return (AeResultException) iSurgeon.surgeon$dispatch("-271587060", new Object[]{this, error});
        }
        if (error == null || (message = error.getMessage()) == null) {
            message = "async cart failed";
        }
        String simpleName = error != null ? error.getClass().getSimpleName() : null;
        if (simpleName == null) {
            simpleName = "Unknown";
        }
        return new AeResultException("ASYNC-CART-ERROR", message, simpleName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> extractItemIdsFromRequestParams(Map<String, String> requestParams) {
        Object obj;
        ArrayList arrayList;
        JSONArray array;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650107617")) {
            return (List) iSurgeon.surgeon$dispatch("650107617", new Object[]{this, requestParams});
        }
        try {
            String str = requestParams.get("addItems");
            if (str == null || (array = JSON.parseArray(str)) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : array) {
                    JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    String string = jSONObject != null ? jSONObject.getString("itemId") : null;
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
            }
            obj = Result.constructor-impl(arrayList);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (List) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CapacityLimitDialogUseCase getCapacityLimitDialogUseCase() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1693109705") ? (CapacityLimitDialogUseCase) iSurgeon.surgeon$dispatch("1693109705", new Object[]{this}) : (CapacityLimitDialogUseCase) this.capacityLimitDialogUseCase.getValue();
    }

    private final JSONObject getNewAddonProgress(String hostPage) {
        IGalaxyComponent iGalaxyComponent;
        JSONObject fields;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309220403")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1309220403", new Object[]{this, hostPage});
        }
        Map<String, Object> mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.Default.INSTANCE);
        if (mapA == null) {
            return null;
        }
        Object obj = mapA.get("ultronContext");
        t20.a aVar = obj instanceof t20.a ? (t20.a) obj : null;
        if (aVar == null) {
            return null;
        }
        List<IGalaxyComponent> listC = aVar.c();
        if (listC != null) {
            Iterator<T> it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!i.a(((IGalaxyComponent) next).getType(), "cart_island"));
            iGalaxyComponent = (IGalaxyComponent) next;
        } else {
            iGalaxyComponent = null;
        }
        Object obj2 = (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.get("fusionGuideAtmos");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map == null) {
            return null;
        }
        Object obj3 = map.get("actionEnrich");
        Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
        Object obj4 = map2 != null ? map2.get("showScene") : null;
        List list = obj4 instanceof List ? (List) obj4 : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty() || !list.contains(hostPage)) {
            return null;
        }
        return new JSONObject(map);
    }

    private final boolean isNewCartEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1112019421") ? ((Boolean) iSurgeon.surgeon$dispatch("1112019421", new Object[]{this})).booleanValue() : CartDiversionSwitch.a.a();
    }

    @JvmStatic
    public static final boolean realPopAddOnLayer(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497792590") ? ((Boolean) iSurgeon.surgeon$dispatch("-1497792590", new Object[]{jSONObject})).booleanValue() : INSTANCE.b(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolveFailErrorCode(JSONObject result) {
        JSONObject jSONObject;
        Object obj;
        String string;
        Object obj2;
        String string2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420986935")) {
            return (String) iSurgeon.surgeon$dispatch("-420986935", new Object[]{this, result});
        }
        if (result != null) {
            try {
                jSONObject = result.getJSONObject("cartAddFailedOperationResp");
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            jSONObject = null;
        }
        obj = Result.constructor-impl(jSONObject);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 != null) {
            try {
                string = jSONObject2.getString("reasonType");
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
        } else {
            string = null;
        }
        obj2 = Result.constructor-impl(string);
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (i.a(str, "CAPACITY_LIMIT") || i.a(str, "CAPACITY_LIMIT_V2")) {
            return ERROR_CODE_OVER_LIMIT;
        }
        if (jSONObject2 != null) {
            try {
                string2 = jSONObject2.getString(INoCaptchaComponent.errorCode);
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(g.a(th3));
            }
        } else {
            string2 = null;
        }
        obj3 = Result.constructor-impl(string2);
        String str2 = (String) (Result.isFailure-impl(obj3) ? null : obj3);
        return (str2 == null || str2.length() == 0) ? ERROR_CODE_BUSINESS_ERROR : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAddCartFailToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500700095")) {
            iSurgeon.surgeon$dispatch("1500700095", new Object[]{this});
            return;
        }
        try {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication == null) {
                return;
            }
            ToastUtil.b(baseInitApplication, 0, baseInitApplication.getString(2131890823));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void showAddCartSuccessToast(String businessType) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846796776")) {
            iSurgeon.surgeon$dispatch("1846796776", new Object[]{this, businessType});
            return;
        }
        try {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication == null) {
                return;
            }
            Map<String, String> esMartData = com.aliexpress.android.aeaicart.repo.repository.a.a.k().getEsMartData();
            if (businessType != null && businessType.length() != 0 && esMartData != null && !esMartData.isEmpty() && (str = esMartData.get("addCartSuccessToast")) != null && str.length() != 0) {
                ToastUtil.b(baseInitApplication, 1, str);
                return;
            }
            String string = baseInitApplication.getString(baseInitApplication.getResources().getIdentifier("shopcart_add_succ", "string", baseInitApplication.getPackageName()));
            if (string.length() == 0) {
                string = "Added to cart";
            }
            ToastUtil.b(baseInitApplication, 0, string);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAsyncCartErrorToast() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878651880")) {
            iSurgeon.surgeon$dispatch("1878651880", new Object[]{this});
            return;
        }
        try {
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            if (baseInitApplication == null) {
                return;
            }
            ToastUtil.b(baseInitApplication, 0, baseInitApplication.getString(2131890823));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncCartBadgeCount(JSONObject result) {
        int intValue;
        IShoppingCartDIService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380386861")) {
            iSurgeon.surgeon$dispatch("-380386861", new Object[]{this, result});
            return;
        }
        if (result != null) {
            try {
                intValue = result.getIntValue("count");
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        } else {
            intValue = 0;
        }
        int intValue2 = result != null ? result.getIntValue("cartNum") : 0;
        if (intValue <= 0) {
            intValue = intValue2;
        }
        if (intValue > 0 && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class)) != null) {
            serviceInstance.setShopCartCache(intValue);
        }
        Result.constructor-impl(kotlin.l.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAddCartPrice(Map<String, String> params, JSONObject result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319273182")) {
            iSurgeon.surgeon$dispatch("1319273182", new Object[]{this, params, result});
            return;
        }
        try {
            String str = params.get("productId");
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            String str3 = params.get("productCount");
            if (str3 == null) {
                str3 = "1";
            }
            String string = result != null ? result.getString("price") : null;
            if (string == null) {
                string = "0";
            }
            String string2 = result != null ? result.getString("cartId") : null;
            if (string2 != null) {
                str2 = string2;
            }
            ke.i.H("Page_Cart", "addToCartSuccess", (String) null, i0.k(new Pair[]{new Pair("productId", str), new Pair("quantity", str3), new Pair("price", string), new Pair("cartId", str2)}));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void addToShopCart(@NotNull Map<String, String> params, @Nullable b61.b callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259980062")) {
            iSurgeon.surgeon$dispatch("-259980062", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        String str = params.get(KEY_SITE_TYPE);
        if (i.a(str, SITE_TYPE_ISLAND) || i.a(str, SITE_TYPE_ISLAND_PDP)) {
            addToCartForIsland(params, callback);
        } else {
            addToCartNormal(params, callback);
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void addToShopCartWithLogin(@NotNull Map<String, String> params, @Nullable Activity activity, @Nullable com.aliexpress.service.task.task.async.a taskManager, @Nullable b61.b callback) {
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097422110")) {
            iSurgeon.surgeon$dispatch("2097422110", new Object[]{this, params, activity, taskManager, callback});
            return;
        }
        i.f(params, "params");
        String str = params.get(KEY_BUSINESS);
        if (str != null && str.length() != 0) {
            z = false;
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(j61.a.b().k()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (((Boolean) obj).booleanValue() || z) {
            addToShopCart(params, callback);
        } else {
            if (activity == null || activity.isDestroyed()) {
                return;
            }
            bg0.a.c(activity, k.b("scene", "cart_buy_now"), new b(params, callback));
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void asyncCart(@NotNull JSONObject params, @Nullable final b61.b callback) {
        JSONObject jSONObject;
        String string;
        String string2;
        List<IGalaxyComponent> listC;
        char c2;
        char c3;
        Object next;
        Object obj;
        String string3;
        Integer numH;
        Object obj2;
        String string4;
        Integer numH2;
        Object obj3;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374432659")) {
            iSurgeon.surgeon$dispatch("-1374432659", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        try {
            String string5 = params.getString(KEY_SITE_TYPE);
            final CartScene cartSceneA = CartScene.INSTANCE.a(string5);
            Map<String, Object> mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(cartSceneA);
            if (mapA == null) {
                return;
            }
            Object obj5 = mapA.get("ultronContext");
            t20.a aVar = obj5 instanceof t20.a ? (t20.a) obj5 : null;
            if (aVar == null || (jSONObject = params.getJSONObject("itemInfo")) == null || (string = jSONObject.getString("skuId")) == null || (string2 = jSONObject.getString("itemId")) == null || (listC = aVar.c()) == null) {
                return;
            }
            Iterator<T> it = listC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c2 = 0;
                    c3 = 1;
                    next = null;
                    break;
                }
                next = it.next();
                IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) next;
                c2 = 0;
                JSONObject fields = iGalaxyComponent.getFields();
                if (fields != null) {
                    c3 = 1;
                    obj3 = fields.get("itemView");
                } else {
                    c3 = 1;
                    obj3 = null;
                }
                Map map = obj3 instanceof Map ? (Map) obj3 : null;
                if (i.a(iGalaxyComponent.getType(), "app_cart_product_component_group_ahe") || i.a(iGalaxyComponent.getType(), "app_cart_product_component_group")) {
                    if (i.a(map != null ? map.get("skuId") : null, string)) {
                        if (i.a(map != null ? map.get("itemId") : null, string2)) {
                            if (!"nn".equalsIgnoreCase((map == null || (obj4 = map.get("productType")) == null) ? null : obj4.toString())) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) next;
            if (iGalaxyComponent2 == null) {
                return;
            }
            int intValue = jSONObject.getIntValue("quantity");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (intValue == 0) {
                linkedHashMap.put("operationType", "DELETE");
            } else {
                JSONObject fields2 = iGalaxyComponent2.getFields();
                Object obj6 = fields2 != null ? fields2.get("quantityView") : null;
                Map map2 = obj6 instanceof Map ? (Map) obj6 : null;
                int iIntValue = (map2 == null || (obj2 = map2.get("max")) == null || (string4 = obj2.toString()) == null || (numH2 = s.h(string4)) == null) ? 1 : numH2.intValue();
                int iIntValue2 = (map2 == null || (obj = map2.get("min")) == null || (string3 = obj.toString()) == null || (numH = s.h(string3)) == null) ? 1 : numH.intValue();
                linkedHashMap.put("operationType", "UPDATE_QUANTITY_CHOSEN");
                linkedHashMap.put("quantityView", h0.b(new Pair("current", Integer.valueOf(Math.min(Math.max(intValue, iIntValue2), iIntValue)))));
            }
            com.aliexpress.android.aeaicart.repo.repository.a aVar2 = com.aliexpress.android.aeaicart.repo.repository.a.a;
            if (string5 == null) {
                string5 = InitSecurityBridge.BLANK_STRING;
            }
            Pair pair = new Pair(KEY_SITE_TYPE, string5);
            Pair pair2 = new Pair("asyncParam", linkedHashMap);
            Pair[] pairArr = new Pair[2];
            pairArr[c2] = pair;
            pairArr[c3] = pair2;
            aVar2.f(cartSceneA, iGalaxyComponent2, i0.k(pairArr), null, new kv1.l<Map<String, ? extends Object>, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$asyncCart$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                    invoke((Map<String, ? extends Object>) obj7);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Map<String, ? extends Object> map3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-297086357")) {
                        iSurgeon2.surgeon$dispatch("-297086357", new Object[]{this, map3});
                        return;
                    }
                    i.f(map3, "<anonymous parameter 0>");
                    BusinessResult businessResult = new BusinessResult(0);
                    businessResult.mResultCode = 0;
                    b bVar = callback;
                    if (bVar != null) {
                        bVar.onBusinessResult(businessResult);
                    }
                }
            }, new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl$asyncCart$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                    invoke((Throwable) obj7);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1307483556")) {
                        iSurgeon2.surgeon$dispatch("-1307483556", new Object[]{this, th});
                        return;
                    }
                    i.f(th, "error");
                    CartScene cartScene = cartSceneA;
                    try {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("scene", cartScene.getRawValue());
                        EventCenter.b().d(EventBean.build(EventType.build("CartEvent", 2001), linkedHashMap2));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                    }
                    this.$this_runCatching.showAsyncCartErrorToast();
                    BusinessResult businessResult = new BusinessResult(1);
                    businessResult.mResultCode = 1;
                    businessResult.setData(this.$this_runCatching.convertToPDPException(th));
                    b bVar = callback;
                    if (bVar != null) {
                        bVar.onBusinessResult(businessResult);
                    }
                }
            });
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void calculateTotalAmount(@NotNull Map<String, String> params, @Nullable com.aliexpress.service.task.task.async.a taskManager, @Nullable b61.b callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835700943")) {
            iSurgeon.surgeon$dispatch("-835700943", new Object[]{this, params, taskManager, callback});
            return;
        }
        i.f(params, "params");
        BusinessResult businessResult = new BusinessResult(1);
        businessResult.mResultCode = 1;
        if (callback != null) {
            callback.onBusinessResult(businessResult);
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public JSONObject getAddOnCartInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972846380") ? (JSONObject) iSurgeon.surgeon$dispatch("972846380", new Object[]{this}) : com.aliexpress.android.aeaicart.repo.repository.a.a.k().getAddOnInfo();
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public AddOnDataBean getAddOnData() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999369709")) {
            return (AddOnDataBean) iSurgeon.surgeon$dispatch("-1999369709", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(com.aliexpress.android.aeaicart.usecase.a.a.a());
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (AddOnDataBean) obj;
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public ICartChoiceBar getCartChoiceBarImpl(@Nullable Context context, @Nullable Map<String, String> params) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070846466")) {
            return (ICartChoiceBar) iSurgeon.surgeon$dispatch("-2070846466", new Object[]{this, context, params});
        }
        if (context == null) {
            return null;
        }
        try {
            if (params == null) {
                params = i0.e();
            }
            obj = Result.constructor-impl(new CartChoiceBarManager(context, params));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (ICartChoiceBar) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public ICartCombineOrder getCartCombineOrderImpl(@Nullable Context context, @Nullable ViewGroup parent, boolean attach) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453156096")) {
            return (ICartCombineOrder) iSurgeon.surgeon$dispatch("453156096", new Object[]{this, context, parent, Boolean.valueOf(attach)});
        }
        if (context == null) {
            return null;
        }
        try {
            return new com.aliexpress.android.aeaicart.ui.widget.combineorder.c(context, parent, attach);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public ICollectBillView getCollectBillView(@Nullable Context context, @Nullable ViewGroup parent, boolean attach) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080910469")) {
            return (ICollectBillView) iSurgeon.surgeon$dispatch("-2080910469", new Object[]{this, context, parent, Boolean.valueOf(attach)});
        }
        if (context == null) {
            return null;
        }
        return new CollectBillView(context, parent, attach);
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public IFloatingbar getFloatingbar(@Nullable Context context, @Nullable Map<String, String> params) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953709538")) {
            return (IFloatingbar) iSurgeon.surgeon$dispatch("-1953709538", new Object[]{this, context, params});
        }
        if (context == null) {
            return null;
        }
        try {
            if (params == null) {
                params = i0.e();
            }
            obj = Result.constructor-impl(new c(new com.aliexpress.android.aeaicart.ui.island.c(context, params)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (IFloatingbar) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public JSONObject getFloatingbarData(@Nullable Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657869634")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1657869634", new Object[]{this, params});
        }
        if (params == null) {
            return null;
        }
        if (i.a(params.get("scene"), "fusionBar")) {
            String str = params.get("hostPage");
            if (str == null) {
                str = "guide";
            }
            return getNewAddonProgress(str);
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return queryCart(jSONObject);
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public AEBasicFragment getNewFragment(@Nullable Bundle args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784710081")) {
            return (AEBasicFragment) iSurgeon.surgeon$dispatch("-1784710081", new Object[]{this, args});
        }
        CartPageFragment cartPageFragment = new CartPageFragment();
        cartPageFragment.setArguments(args);
        return cartPageFragment;
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public JSONObject getSelectedItemsData(@Nullable String uniqueId, @NotNull List<String> cartIds) {
        JSONObject fields;
        List<IGalaxyComponent> listC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936161210")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1936161210", new Object[]{this, uniqueId, cartIds});
        }
        i.f(cartIds, "cartIds");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        com.aliexpress.android.aeaicart.repo.repository.a aVar = com.aliexpress.android.aeaicart.repo.repository.a.a;
        Map<String, Object> mapA = aVar.a(CartScene.Default.INSTANCE);
        IGalaxyComponent iGalaxyComponent = null;
        Object obj = null;
        iGalaxyComponent = null;
        Object obj2 = mapA != null ? mapA.get("ultronContext") : null;
        collectItemsByCartIds(obj2 instanceof t20.a ? (t20.a) obj2 : null, cartIds, jSONObject2);
        List<CartScene> listE = aVar.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listE) {
            if (i.a(eu.b.a.a((CartScene) obj3), CartScene.FilterItem.INSTANCE)) {
                arrayList.add(obj3);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapA2 = com.aliexpress.android.aeaicart.repo.repository.a.a.a((CartScene) it.next());
            Object obj4 = mapA2 != null ? mapA2.get("ultronContext") : null;
            collectItemsByCartIds(obj4 instanceof t20.a ? (t20.a) obj4 : null, cartIds, jSONObject2);
        }
        jSONObject.put("itemInfos", jSONObject2);
        Map<String, Object> mapA3 = com.aliexpress.android.aeaicart.repo.repository.a.a.a((uniqueId == null || w.E(uniqueId)) ? CartScene.Default.INSTANCE : CartScene.INSTANCE.a(uniqueId));
        Object obj5 = mapA3 != null ? mapA3.get("ultronContext") : null;
        t20.a aVar2 = obj5 instanceof t20.a ? (t20.a) obj5 : null;
        if (aVar2 != null && (listC = aVar2.c()) != null) {
            for (Object obj6 : listC) {
                if (i.a(((IGalaxyComponent) obj6).getType(), "app_cart_summary_component")) {
                    obj = obj6;
                    break;
                }
            }
            iGalaxyComponent = (IGalaxyComponent) obj;
        }
        if (iGalaxyComponent != null && (fields = iGalaxyComponent.getFields()) != null) {
            jSONObject.put("summary", new JSONObject(fields));
        }
        return jSONObject;
    }

    public void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988616747")) {
            iSurgeon.surgeon$dispatch("1988616747", new Object[]{this, application});
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void initialize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056708236")) {
            iSurgeon.surgeon$dispatch("-1056708236", new Object[]{this});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp == null) {
            return;
        }
        try {
            boolean zEqualsIgnoreCase = "true".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "ahePreHot", "true"));
            if (BaseApplication.hasOpenActivity() && zEqualsIgnoreCase) {
                ub0.a.b().d("carts", new CartTemplatePreHot());
                AHEngine.e("carts", (j4.a) null);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        CartCoreService.a.i(aEApp);
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void popAddOnLayer(@Nullable JSONObject fusionRes) {
        Long lB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720563924")) {
            iSurgeon.surgeon$dispatch("-720563924", new Object[]{this, fusionRes});
            return;
        }
        if (fusionRes == null) {
            return;
        }
        String string = fusionRes.getString("openMaxTimes");
        int iA = string != null ? j.a(string) : 0;
        String string2 = fusionRes.getString("xminsOpen");
        long jLongValue = (string2 == null || (lB = j.b(string2)) == null) ? 0L : lB.longValue();
        boolean zA = i.a(fusionRes.getString("canAddOn"), "true");
        String string3 = fusionRes.getString("itemCallUrl");
        if (string3 == null) {
            return;
        }
        String string4 = fusionRes.getString("fusionShowId");
        if (string4 == null) {
            string4 = InitSecurityBridge.BLANK_STRING;
        }
        if (!zA) {
            l.e("AddOnNjLog", "canAddOn control", new Object[0]);
            return;
        }
        a aVar = a.a;
        if (aVar.a(string4) >= iA) {
            try {
                ke.i.t("Page_AddOnPopup", "AddOnPopupHitFatigueControl", i0.k(new Pair[]{new Pair("reason", "openMaxTimes")}));
                Result.constructor-impl(kotlin.l.a);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        if (System.currentTimeMillis() - aVar.b(string4) >= jLongValue * ((long) 60) * ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC)) {
            Nav.d(com.aidc.immortal.a.a).z(string3);
            aVar.c(string4);
            aVar.d(string4);
        } else {
            try {
                ke.i.t("Page_AddOnPopup", "AddOnPopupHitFatigueControl", i0.k(new Pair[]{new Pair("reason", "xminsOpen")}));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x0021, B:10:0x0037, B:12:0x0042, B:18:0x004c, B:21:0x0060, B:22:0x0066, B:24:0x006c, B:28:0x0082, B:30:0x0086, B:32:0x008c, B:34:0x0092, B:36:0x0096, B:38:0x009a, B:40:0x00aa, B:47:0x00be, B:55:0x00db, B:58:0x00e4, B:60:0x00ea, B:63:0x00f6, B:65:0x00fc, B:50:0x00c8, B:53:0x00d2, B:66:0x00ff), top: B:75:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x0021, B:10:0x0037, B:12:0x0042, B:18:0x004c, B:21:0x0060, B:22:0x0066, B:24:0x006c, B:28:0x0082, B:30:0x0086, B:32:0x008c, B:34:0x0092, B:36:0x0096, B:38:0x009a, B:40:0x00aa, B:47:0x00be, B:55:0x00db, B:58:0x00e4, B:60:0x00ea, B:63:0x00f6, B:65:0x00fc, B:50:0x00c8, B:53:0x00d2, B:66:0x00ff), top: B:75:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x0021, B:10:0x0037, B:12:0x0042, B:18:0x004c, B:21:0x0060, B:22:0x0066, B:24:0x006c, B:28:0x0082, B:30:0x0086, B:32:0x008c, B:34:0x0092, B:36:0x0096, B:38:0x009a, B:40:0x00aa, B:47:0x00be, B:55:0x00db, B:58:0x00e4, B:60:0x00ea, B:63:0x00f6, B:65:0x00fc, B:50:0x00c8, B:53:0x00d2, B:66:0x00ff), top: B:75:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    @Nullable
    public JSONObject queryCart(@NotNull JSONObject params) {
        Object obj;
        Object obj2;
        JSONObject global;
        JSONObject jSONObject;
        JSONObject global2;
        String string;
        Object next;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709870290")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1709870290", new Object[]{this, params});
        }
        i.f(params, "params");
        try {
            String string2 = params.getString(KEY_SITE_TYPE);
            Map<String, Object> mapA = com.aliexpress.android.aeaicart.repo.repository.a.a.a(CartScene.INSTANCE.a(string2));
            if (mapA != null) {
                Object obj3 = mapA.get("ultronContext");
                t20.a aVar = obj3 instanceof t20.a ? (t20.a) obj3 : null;
                if (aVar != null) {
                    JSONObject jSONObjectBuildItemResult = buildItemResult(aVar, params.getJSONObject("itemInfo"));
                    List<IGalaxyComponent> listC = aVar.c();
                    if (listC != null) {
                        Iterator<T> it = listC.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!i.a(((IGalaxyComponent) next).getType(), "app_cart_promotion_component"));
                        IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) next;
                        if (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) {
                            obj2 = null;
                        } else {
                            obj2 = fields.get("choicePdpPromotionViews");
                        }
                    } else {
                        obj2 = null;
                    }
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("item", jSONObjectBuildItemResult);
                    jSONObject2.put("choicePdpPromotionViews", str);
                    if (string2 != null) {
                        int iHashCode = string2.hashCode();
                        if (iHashCode != -1772173741) {
                            if (iHashCode != -1179387371) {
                                if (iHashCode == 1998359207 && string2.equals(SITE_TYPE_ISLAND_PDP)) {
                                    global = aVar.getGlobal();
                                    if (global != null) {
                                        jSONObject = global.getJSONObject("selectedItem");
                                    } else {
                                        jSONObject = null;
                                    }
                                    jSONObject2.put("selectedItem", jSONObject);
                                    global2 = aVar.getGlobal();
                                    if (global2 != null) {
                                        string = global2.getString("cartLinesInfo");
                                    } else {
                                        string = null;
                                    }
                                    jSONObject2.put("cartLinesInfo", string);
                                }
                            } else if (string2.equals(SITE_TYPE_ISLAND)) {
                                global = aVar.getGlobal();
                                if (global != null) {
                                    jSONObject = global.getJSONObject("selectedItem");
                                } else {
                                    jSONObject = null;
                                }
                                jSONObject2.put("selectedItem", jSONObject);
                                global2 = aVar.getGlobal();
                                if (global2 != null) {
                                    string = global2.getString("cartLinesInfo");
                                } else {
                                    string = null;
                                }
                                jSONObject2.put("cartLinesInfo", string);
                            }
                        } else if (string2.equals(SITE_TYPE_CART_ADD_ON)) {
                            global = aVar.getGlobal();
                            if (global != null) {
                                jSONObject = global.getJSONObject("selectedItem");
                            } else {
                                jSONObject = null;
                            }
                            jSONObject2.put("selectedItem", jSONObject);
                            global2 = aVar.getGlobal();
                            if (global2 != null) {
                                string = global2.getString("cartLinesInfo");
                            } else {
                                string = null;
                            }
                            jSONObject2.put("cartLinesInfo", string);
                        }
                    }
                    obj = Result.constructor-impl(jSONObject2);
                    return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
                }
            }
            return null;
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void queryCombineOrderInfo(@Nullable String bizScene, @Nullable com.aliexpress.service.task.task.async.a taskManager, @Nullable final b61.b callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2082730779")) {
            iSurgeon.surgeon$dispatch("-2082730779", new Object[]{this, bizScene, taskManager, callback});
            return;
        }
        if (bizScene == null) {
            bizScene = InitSecurityBridge.BLANK_STRING;
        }
        CombineOrderUseCase.c(bizScene, null, new p<CombineOrderInfo, String, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.queryCombineOrderInfo.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((CombineOrderInfo) obj, (String) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable CombineOrderInfo combineOrderInfo, @Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1001045574")) {
                    iSurgeon2.surgeon$dispatch("-1001045574", new Object[]{this, combineOrderInfo, str});
                    return;
                }
                BusinessResult businessResult = new BusinessResult(0);
                businessResult.mResultCode = 0;
                if (combineOrderInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("activityId", combineOrderInfo.activityId);
                    jSONObject.put("toolCode", combineOrderInfo.toolCode);
                    jSONObject.put(AEDetailRichTextBannerItem.TYPE_TEXT, combineOrderInfo.text);
                    jSONObject.put("actionText", combineOrderInfo.actionText);
                    jSONObject.put("actionUrl", combineOrderInfo.actionUrl);
                    jSONObject.put("reqTrigger", str);
                    CombineOrderInfo.CountDown countDown = combineOrderInfo.countDown;
                    if (countDown != null) {
                        jSONObject.put("countDown", JSON.toJSON(countDown));
                    }
                    CombineOrderInfo.ProgressInfo progressInfo = combineOrderInfo.progressInfo;
                    if (progressInfo != null) {
                        jSONObject.put("progressInfo", JSON.toJSON(progressInfo));
                    }
                    Object obj = combineOrderInfo.progressRing;
                    if (obj != null) {
                        jSONObject.put("progressRing", obj);
                    }
                    businessResult.setData(jSONObject);
                }
                b61.b bVar = callback;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.queryCombineOrderInfo.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m103invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m103invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1765145219")) {
                    iSurgeon2.surgeon$dispatch("-1765145219", new Object[]{this});
                    return;
                }
                BusinessResult businessResult = new BusinessResult(1);
                businessResult.mResultCode = 1;
                b61.b bVar = callback;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
            }
        });
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void queryCombineOrderInfoWithParams(@Nullable Map<String, String> params, @Nullable com.aliexpress.service.task.task.async.a taskManager, @Nullable final b61.b callback) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44113802")) {
            iSurgeon.surgeon$dispatch("44113802", new Object[]{this, params, taskManager, callback});
            return;
        }
        if (params == null || (str = params.get("bizScene")) == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        CombineOrderUseCase.c(str, params != null ? params.get("promotionIds") : null, new p<CombineOrderInfo, String, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.queryCombineOrderInfoWithParams.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((CombineOrderInfo) obj, (String) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable CombineOrderInfo combineOrderInfo, @Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-738454394")) {
                    iSurgeon2.surgeon$dispatch("-738454394", new Object[]{this, combineOrderInfo, str2});
                    return;
                }
                BusinessResult businessResult = new BusinessResult(0);
                businessResult.mResultCode = 0;
                if (combineOrderInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("activityId", combineOrderInfo.activityId);
                    jSONObject.put("toolCode", combineOrderInfo.toolCode);
                    jSONObject.put(AEDetailRichTextBannerItem.TYPE_TEXT, combineOrderInfo.text);
                    jSONObject.put("actionText", combineOrderInfo.actionText);
                    jSONObject.put("actionUrl", combineOrderInfo.actionUrl);
                    jSONObject.put("reqTrigger", str2);
                    CombineOrderInfo.CountDown countDown = combineOrderInfo.countDown;
                    if (countDown != null) {
                        jSONObject.put("countDown", JSON.toJSON(countDown));
                    }
                    CombineOrderInfo.ProgressInfo progressInfo = combineOrderInfo.progressInfo;
                    if (progressInfo != null) {
                        jSONObject.put("progressInfo", JSON.toJSON(progressInfo));
                    }
                    Object obj = combineOrderInfo.progressRing;
                    if (obj != null) {
                        jSONObject.put("progressRing", obj);
                    }
                    businessResult.setData(jSONObject);
                }
                b61.b bVar = callback;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.service.AiCartServiceImpl.queryCombineOrderInfoWithParams.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m104invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m104invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1409091633")) {
                    iSurgeon2.surgeon$dispatch("1409091633", new Object[]{this});
                    return;
                }
                BusinessResult businessResult = new BusinessResult(1);
                businessResult.mResultCode = 1;
                b61.b bVar = callback;
                if (bVar != null) {
                    bVar.onBusinessResult(businessResult);
                }
            }
        });
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void setAddonProgress(@Nullable Context context, @Nullable Map<String, String> params, @Nullable IShopCartService.IAddonViewListener listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160608378")) {
            iSurgeon.surgeon$dispatch("-1160608378", new Object[]{this, context, params, listener});
        } else {
            if (context == null) {
                return;
            }
            AddonProgressManager.a aVar = AddonProgressManager.h;
            if (params == null) {
                params = i0.e();
            }
            aVar.a(context, params, listener);
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void setEsMartData(@NotNull Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721409105")) {
            iSurgeon.surgeon$dispatch("-1721409105", new Object[]{this, params});
            return;
        }
        i.f(params, "params");
        com.aliexpress.android.aeaicart.repo.repository.a.a.k().setEsMartData(params);
        b.b.b("ShopCartEvent", ES_MART_H5_NOTIFY_NATIVE_REFRESH, EventCenter.b());
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public boolean shouldHandleMethod(@NotNull String methodName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221389354")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1221389354", new Object[]{this, methodName})).booleanValue();
        }
        i.f(methodName, "methodName");
        return isNewCartEnabled();
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void showChoice2ProgressDialog(@Nullable FragmentManager fragmentManager, @Nullable JSONObject params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027717918")) {
            iSurgeon.surgeon$dispatch("-2027717918", new Object[]{this, fragmentManager, params});
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void showChoice3ProgressDialog(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311090158")) {
            iSurgeon.surgeon$dispatch("311090158", new Object[]{this, activity});
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void showChoiceProgressDialog(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468852087")) {
            iSurgeon.surgeon$dispatch("468852087", new Object[]{this, context});
        }
    }

    @Override // com.aliexpress.android.aeaicart.service.IAiCartService
    public void updateGoogleCube() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240828077")) {
            iSurgeon.surgeon$dispatch("1240828077", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().d(EventBean.build(EventType.build(CART_EVENT, 3001), (Object) null));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
