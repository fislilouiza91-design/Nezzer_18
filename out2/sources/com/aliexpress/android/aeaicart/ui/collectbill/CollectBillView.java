package com.aliexpress.android.aeaicart.ui.collectbill;

import a9.f;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillEntryType;
import com.aliexpress.android.aeaicart.types.collectbill.CollectBillState;
import com.aliexpress.android.aeaicart.viewmodel.collectbill.CollectBillViewModel;
import com.aliexpress.module.shopcart.service.widget.ICollectBillView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CollectBillView implements ICollectBillView, View.OnClickListener, com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final View b;

    @NotNull
    public final CollectBillViewModel c;
    public final ViewGroup d;
    public final FrameLayout e;
    public final AppCompatButton f;
    public final AppCompatButton g;
    public final TextView h;
    public final TextView i;
    public final ViewGroup j;

    @NotNull
    public CollectBillEntryType k;
    public boolean l;
    public boolean m;
    public boolean n;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CollectBillEntryType.values().length];
            iArr[CollectBillEntryType.DETAIL_PAGE.ordinal()] = 1;
            iArr[CollectBillEntryType.HOME_PAGE.ordinal()] = 2;
            iArr[CollectBillEntryType.ACTIVITY.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.aeaicart.ui.collectbill.CollectBillView$1] */
    public CollectBillView(@NotNull Context context, @Nullable ViewGroup viewGroup, boolean z) {
        this.a = context;
        View viewInflate = LayoutInflater.from(context).inflate(2131559535, viewGroup, z);
        i.e(viewInflate, "from(context).inflate(R.…ect_bill, parent, attach)");
        this.b = viewInflate;
        this.k = CollectBillEntryType.ACTIVITY;
        this.c = new CollectBillViewModel(new l<CollectBillState, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.collectbill.CollectBillView.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CollectBillState) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull CollectBillState collectBillState) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1420036851")) {
                    iSurgeon.surgeon$dispatch("1420036851", new Object[]{this, collectBillState});
                } else {
                    i.f(collectBillState, "state");
                    CollectBillView.a(CollectBillView.this, collectBillState);
                }
            }
        });
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223527492")) {
            iSurgeon.surgeon$dispatch("-223527492", new Object[]{this});
        } else {
            View viewFindViewById = viewInflate.findViewById(2131368466);
            i.e(viewFindViewById, "rootView.findViewById(R.…_shopcart_list_container)");
            this.d = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(2131366409);
            i.e(viewFindViewById2, "rootView.findViewById(R.…art_collect_bill_loading)");
            this.e = (FrameLayout) viewFindViewById2;
            AppCompatButton appCompatButtonFindViewById = viewInflate.findViewById(2131362506);
            i.e(appCompatButtonFindViewById, "rootView.findViewById(R.id.btn_error_retry)");
            this.f = appCompatButtonFindViewById;
            AppCompatButton appCompatButtonFindViewById2 = viewInflate.findViewById(2131362511);
            i.e(appCompatButtonFindViewById2, "rootView.findViewById(R.id.btn_go_to_cart)");
            this.g = appCompatButtonFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(2131368084);
            i.e(viewFindViewById3, "rootView.findViewById(R.id.tv_total_price)");
            this.h = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(2131367296);
            i.e(viewFindViewById4, "rootView.findViewById(R.….tv_discount_discription)");
            this.i = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(2131368392);
            i.e(viewFindViewById5, "rootView.findViewById(R.…promotion_info_container)");
            this.j = (ViewGroup) viewFindViewById5;
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 == null) {
                i.o("listContainer");
                throw null;
            }
            viewGroup2.setVisibility(8);
            AppCompatButton appCompatButton = this.f;
            if (appCompatButton == null) {
                i.o("btnRetry");
                throw null;
            }
            appCompatButton.setOnClickListener(this);
            AppCompatButton appCompatButton2 = this.g;
            if (appCompatButton2 == null) {
                i.o("btnGoToCart");
                throw null;
            }
            appCompatButton2.setOnClickListener(this);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1742325735")) {
            iSurgeon2.surgeon$dispatch("-1742325735", new Object[]{this});
        } else {
            EventCenter.b().e(this, new EventType[]{EventType.build("ShopCartEvent", 102)});
        }
    }

    public static final void a(CollectBillView collectBillView, CollectBillState collectBillState) {
        collectBillView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575483469")) {
            iSurgeon.surgeon$dispatch("575483469", new Object[]{collectBillView, collectBillState});
            return;
        }
        if (collectBillState instanceof CollectBillState.Loading) {
            collectBillView.e();
            return;
        }
        boolean z = collectBillState instanceof CollectBillState.Error;
        Context context = collectBillView.a;
        if (z) {
            collectBillView.b();
            String string = context.getString(2131889823);
            i.e(string, "context.getString(R.string.network_error)");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2032538457")) {
                iSurgeon2.surgeon$dispatch("2032538457", new Object[]{collectBillView, string});
            } else {
                Toast.makeText(context, string, 0).show();
            }
            if (((CollectBillState.Error) collectBillState).getShowRetry()) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1700267044")) {
                    iSurgeon3.surgeon$dispatch("-1700267044", new Object[]{collectBillView});
                    return;
                }
                ViewGroup viewGroup = collectBillView.j;
                if (viewGroup == null) {
                    i.o("promotionInfoContainer");
                    throw null;
                }
                viewGroup.setVisibility(8);
                AppCompatButton appCompatButton = collectBillView.f;
                if (appCompatButton != null) {
                    appCompatButton.setVisibility(0);
                    return;
                } else {
                    i.o("btnRetry");
                    throw null;
                }
            }
            return;
        }
        if (collectBillState instanceof CollectBillState.Success) {
            collectBillView.b();
            collectBillView.c();
            ViewGroup viewGroup2 = collectBillView.d;
            if (viewGroup2 == null) {
                i.o("listContainer");
                throw null;
            }
            viewGroup2.setVisibility(0);
            CollectBillState.Success success = (CollectBillState.Success) collectBillState;
            String totalPrice = success.getTotalPrice();
            String discountDesc = success.getDiscountDesc();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1693832029")) {
                iSurgeon4.surgeon$dispatch("1693832029", new Object[]{collectBillView, totalPrice, discountDesc});
            } else {
                TextView textView = collectBillView.h;
                if (textView == null) {
                    i.o("tvTotalPrice");
                    throw null;
                }
                textView.setText(totalPrice);
                if (discountDesc.length() > 0) {
                    TextView textView2 = collectBillView.i;
                    if (textView2 == null) {
                        i.o("tvDiscountDesc");
                        throw null;
                    }
                    textView2.setText(Html.fromHtml(discountDesc));
                }
            }
            if (success.getActivityErrorMsg().length() > 0) {
                String activityErrorMsg = success.getActivityErrorMsg();
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "2032538457")) {
                    iSurgeon5.surgeon$dispatch("2032538457", new Object[]{collectBillView, activityErrorMsg});
                } else {
                    Toast.makeText(context, activityErrorMsg, 0).show();
                }
            }
        }
    }

    public final void addCartItemIds(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951487817")) {
            iSurgeon.surgeon$dispatch("-951487817", new Object[]{this, str});
            return;
        }
        i.f(str, "ids");
        e();
        this.c.b(str);
    }

    public final void attachToParent(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71202630")) {
            iSurgeon.surgeon$dispatch("71202630", new Object[]{this, viewGroup});
            return;
        }
        i.f(viewGroup, "parent");
        View view = this.b;
        if (view.getParent() == null) {
            viewGroup.addView(view);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136844794")) {
            iSurgeon.surgeon$dispatch("136844794", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        } else {
            i.o("loadingView");
            throw null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985683809")) {
            iSurgeon.surgeon$dispatch("1985683809", new Object[]{this});
            return;
        }
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            i.o("promotionInfoContainer");
            throw null;
        }
        viewGroup.setVisibility(0);
        AppCompatButton appCompatButton = this.f;
        if (appCompatButton != null) {
            appCompatButton.setVisibility(4);
        } else {
            i.o("btnRetry");
            throw null;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1009268046")) {
            iSurgeon.surgeon$dispatch("-1009268046", new Object[]{this});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shopcart_mergeorder_selected_ids", getAllCardItemIds());
        EventCenter.b().f(this);
        int i = a.a[this.k.ordinal()];
        Context context = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && this.n) {
                    EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", SecExceptionCode.SEC_ERROR_INIT_SO_NOT_EXIST), getAllCardItemIds()));
                }
            } else if (this.n) {
                EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", 105), getAllCardItemIds()));
            }
        } else if (!this.l) {
            f.a(context, bundle, "https://m.aliexpress.com/shopcart/detail.htm");
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745861237")) {
            iSurgeon.surgeon$dispatch("745861237", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        } else {
            i.o("loadingView");
            throw null;
        }
    }

    public final void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001500990")) {
            iSurgeon.surgeon$dispatch("2001500990", new Object[]{this});
            return;
        }
        this.l = true;
        if (this.m) {
            return;
        }
        d();
    }

    @NotNull
    public final String getAllCardItemIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1677729297") ? (String) iSurgeon.surgeon$dispatch("1677729297", new Object[]{this}) : this.c.h();
    }

    @NotNull
    public final String getMarginPrice() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-566051180") ? (String) iSurgeon.surgeon$dispatch("-566051180", new Object[]{this}) : this.c.i();
    }

    @NotNull
    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422627433")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-422627433", new Object[]{this});
        }
        View view = this.b;
        i.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) view;
    }

    public final void init(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893534785")) {
            iSurgeon.surgeon$dispatch("-1893534785", new Object[]{this, str, str2, str3});
            return;
        }
        i.f(str, "cartIds");
        i.f(str2, "activityId");
        i.f(str3, "shopCartType");
        setActivityId(str2);
        setShopCartEntryType(str3);
        addCartItemIds(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122168994")) {
            iSurgeon.surgeon$dispatch("1122168994", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        int id = view.getId();
        if (id == 2131362511) {
            this.m = true;
            ke.i.D("Page_ProductList", "miniCartGoToCartClick");
            d();
        } else if (id == 2131362506) {
            c();
            e();
            this.c.k();
        }
    }

    public void onEventHandler(@NotNull EventBean eventBean) {
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288429968")) {
            iSurgeon.surgeon$dispatch("-288429968", new Object[]{this, eventBean});
            return;
        }
        i.f(eventBean, "event");
        if (!"ShopCartEvent".equals(eventBean.getEventName()) || eventBean.getEventId() != 102 || (obj = eventBean.object) == null || (string = obj.toString()) == null) {
            return;
        }
        addCartItemIds(string);
        this.n = true;
    }

    public final void removeFromParent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366740505")) {
            iSurgeon.surgeon$dispatch("1366740505", new Object[]{this});
            return;
        }
        View view = this.b;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public final void setActivityId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802879177")) {
            iSurgeon.surgeon$dispatch("-802879177", new Object[]{this, str});
        } else {
            i.f(str, "activityId");
            this.c.l(str);
        }
    }

    public final void setShopCartEntryType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414658105")) {
            iSurgeon.surgeon$dispatch("-1414658105", new Object[]{this, str});
        } else {
            i.f(str, "shopCartEntryType");
            this.k = CollectBillEntryType.INSTANCE.a(str);
        }
    }
}
