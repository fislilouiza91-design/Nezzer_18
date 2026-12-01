package com.alibaba.aliexpress.android.newsearch.search.collectbill;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.alibaba.aliexpress.android.search.ProductListActivity;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.dispute.api.pojo.AppealResult;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.intf.ICartCombineOrder;
import com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener;
import gd0.a;
import gd0.e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJM\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/alibaba/aliexpress/android/newsearch/search/collectbill/CollectViewCreator;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "argument", "shopCart", "sceneId", "", "needWait", "Lkotlin/l;", "createBillView", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/alibaba/aliexpress/android/newsearch/search/collectbill/CollectViewCreator$ProgressFinishCallback;", "callBack", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ZLcom/alibaba/aliexpress/android/newsearch/search/collectbill/CollectViewCreator$ProgressFinishCallback;)V", "Landroid/view/View;", "getCollectBillView", "()Landroid/view/View;", "destroy", "exposureView", "Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "combine", "Lcom/aliexpress/module/shopcart/service/intf/ICartCombineOrder;", "exposureMap", "Ljava/util/Map;", "ProgressFinishCallback", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CollectViewCreator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private ICartCombineOrder combine;

    @Nullable
    private Map<String, String> exposureMap;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/newsearch/search/collectbill/CollectViewCreator$ProgressFinishCallback;", "", "Lkotlin/l;", AppealResult.STATUS_END, "()V", "module-search-recommend_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ProgressFinishCallback {
        void finish();
    }

    public final void createBillView(@NotNull Context context, @NotNull Map<String, ? extends Object> argument, @Nullable String shopCart, @NotNull String sceneId, final boolean needWait) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689488955")) {
            iSurgeon.surgeon$dispatch("-1689488955", new Object[]{this, context, argument, shopCart, sceneId, Boolean.valueOf(needWait)});
            return;
        }
        i.f(context, "context");
        i.f(argument, "argument");
        i.f(sceneId, "sceneId");
        IShopCartService iShopCartService = (IShopCartService) c.getServiceInstance(IShopCartService.class);
        if (iShopCartService != null) {
            ICartCombineOrder cartCombineOrderImpl = iShopCartService.getCartCombineOrderImpl(context, null, false);
            this.combine = cartCombineOrderImpl;
            if (cartCombineOrderImpl != null) {
                cartCombineOrderImpl.init(sceneId, shopCart, argument);
            }
            ICartCombineOrder iCartCombineOrder = this.combine;
            if (iCartCombineOrder != null) {
                iCartCombineOrder.setMiniViewUTListener(new IMiniViewUTListener() { // from class: com.alibaba.aliexpress.android.newsearch.search.collectbill.CollectViewCreator.createBillView.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener
                    public void backCartClickCallback(@Nullable Map<String, String> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1092150198")) {
                            iSurgeon2.surgeon$dispatch("-1092150198", new Object[]{this, map});
                        } else {
                            ke.i.F("", "Combine_Order_Progress_Bar_Action_Click", map);
                        }
                    }

                    @Override // com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener
                    public void exposureCallback(@Nullable Map<String, String> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1023500424")) {
                            iSurgeon2.surgeon$dispatch("1023500424", new Object[]{this, map});
                            return;
                        }
                        CollectViewCreator.this.exposureMap = map;
                        if (needWait) {
                            ke.i.g("Combine_Order_Progress_Bar_Exposure", CollectViewCreator.this.exposureMap);
                        }
                    }
                });
            }
        }
    }

    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050755018")) {
            iSurgeon.surgeon$dispatch("2050755018", new Object[]{this});
            return;
        }
        ICartCombineOrder iCartCombineOrder = this.combine;
        if (iCartCombineOrder != null) {
            iCartCombineOrder.finish();
        }
    }

    public final void exposureView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554364806")) {
            iSurgeon.surgeon$dispatch("-554364806", new Object[]{this});
        } else {
            ke.i.g("Combine_Order_Progress_Bar_Exposure", this.exposureMap);
        }
    }

    @Nullable
    public final View getCollectBillView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2112590360")) {
            return (View) iSurgeon.surgeon$dispatch("-2112590360", new Object[]{this});
        }
        ICartCombineOrder iCartCombineOrder = this.combine;
        ViewGroup view = iCartCombineOrder != null ? iCartCombineOrder.getView() : null;
        ViewParent parent = view != null ? view.getParent() : null;
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        a.C0557a.a(e.f53606a.a(), ProductListActivity.PRICE_BREAK_QUERY, null, 6);
        return view;
    }

    public final void createBillView(@NotNull Context context, @NotNull Map<String, ? extends Object> argument, @Nullable String shopCart, @NotNull String sceneId, final boolean needWait, @Nullable final ProgressFinishCallback callBack) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566500238")) {
            iSurgeon.surgeon$dispatch("-1566500238", new Object[]{this, context, argument, shopCart, sceneId, Boolean.valueOf(needWait), callBack});
            return;
        }
        i.f(context, "context");
        i.f(argument, "argument");
        i.f(sceneId, "sceneId");
        IShopCartService iShopCartService = (IShopCartService) c.getServiceInstance(IShopCartService.class);
        if (iShopCartService != null) {
            ICartCombineOrder cartCombineOrderImpl = iShopCartService.getCartCombineOrderImpl(context, null, false);
            this.combine = cartCombineOrderImpl;
            if (cartCombineOrderImpl != null) {
                cartCombineOrderImpl.init(sceneId, shopCart, argument);
            }
            ICartCombineOrder iCartCombineOrder = this.combine;
            if (iCartCombineOrder != null) {
                iCartCombineOrder.setMiniViewUTListener(new IMiniViewUTListener() { // from class: com.alibaba.aliexpress.android.newsearch.search.collectbill.CollectViewCreator.createBillView.2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener
                    public void backCartClickCallback(@Nullable Map<String, String> map) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-968076951")) {
                            iSurgeon2.surgeon$dispatch("-968076951", new Object[]{this, map});
                        } else {
                            ke.i.F("", "Combine_Order_Progress_Bar_Action_Click", map);
                        }
                    }

                    @Override // com.aliexpress.module.shopcart.service.intf.IMiniViewUTListener
                    public void exposureCallback(@Nullable Map<String, String> map) {
                        ProgressFinishCallback progressFinishCallback;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1353266185")) {
                            iSurgeon2.surgeon$dispatch("1353266185", new Object[]{this, map});
                            return;
                        }
                        CollectViewCreator.this.exposureMap = map;
                        if (needWait) {
                            ke.i.g("Combine_Order_Progress_Bar_Exposure", CollectViewCreator.this.exposureMap);
                        }
                        String str = map != null ? map.get("progress") : null;
                        if (str != null) {
                            try {
                                float f12 = Float.parseFloat(str);
                                if (f12 > 100.0f) {
                                    f12 = 100.0f;
                                } else if (f12 < 0.0f) {
                                    f12 = 0.0f;
                                }
                                if (f12 != 100.0f || (progressFinishCallback = callBack) == null) {
                                    return;
                                }
                                progressFinishCallback.finish();
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }
}
