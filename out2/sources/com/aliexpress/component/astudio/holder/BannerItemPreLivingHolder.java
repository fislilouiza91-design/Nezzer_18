package com.aliexpress.component.astudio.holder;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.alibaba.aliexpress.live.liveroom.data.pojo.LiveProductSubscribeRequest;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.astudio.BannerItemBean;
import com.aliexpress.component.astudio.ConfigUtils;
import com.aliexpress.component.astudio.Constant;
import com.aliexpress.component.astudio.Product;
import gd.o;
import j61.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qk.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/aliexpress/component/astudio/holder/BannerItemPreLivingHolder;", "Lcom/aliexpress/component/astudio/holder/BaseBannerViewHolder;", "Lcom/aliexpress/component/astudio/BannerItemBean;", AHEWrapperView.DATA, "Landroid/view/View;", "itemView", "<init>", "(Lcom/aliexpress/component/astudio/BannerItemBean;Landroid/view/View;)V", "Lkotlin/l;", "setPreLiveData", "(Landroid/view/View;Lcom/aliexpress/component/astudio/BannerItemBean;)V", InitSecurityBridge.BLANK_STRING, "subscribedSuccessStr", "subscribeNowStr", "Landroid/widget/TextView;", "subscribedTV", "realSubscribe", "(Lcom/aliexpress/component/astudio/BannerItemBean;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;)V", "openTime", "Landroid/widget/TextView;", "getOpenTime", "()Landroid/widget/TextView;", "setOpenTime", "(Landroid/widget/TextView;)V", "Landroid/widget/Button;", "subscribed", "Landroid/widget/Button;", "getSubscribed", "()Landroid/widget/Button;", "setSubscribed", "(Landroid/widget/Button;)V", "Lcom/aliexpress/component/astudio/BannerItemBean;", "getData", "()Lcom/aliexpress/component/astudio/BannerItemBean;", "setData", "(Lcom/aliexpress/component/astudio/BannerItemBean;)V", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final class BannerItemPreLivingHolder extends BaseBannerViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private BannerItemBean data;

    @NotNull
    private TextView openTime;

    @NotNull
    private Button subscribed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerItemPreLivingHolder(@NotNull BannerItemBean bannerItemBean, @NotNull View view) {
        super(view, bannerItemBean);
        i.f(bannerItemBean, AHEWrapperView.DATA);
        i.f(view, "itemView");
        this.data = bannerItemBean;
        View viewFindViewById = view.findViewById(2131367651);
        i.e(viewFindViewById, "itemView.findViewById<TextView>(R.id.tv_open_time)");
        this.openTime = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362557);
        i.e(viewFindViewById2, "itemView.findViewById<Button>(R.id.btn_subscribed)");
        this.subscribed = (Button) viewFindViewById2;
        setPreLiveData(view, this.data);
    }

    private final void setPreLiveData(View itemView, final BannerItemBean data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-999070106")) {
            iSurgeon.surgeon$dispatch("-999070106", new Object[]{this, itemView, data});
            return;
        }
        View viewFindViewById = itemView.findViewById(2131367651);
        i.e(viewFindViewById, "itemView.findViewById<TextView>(R.id.tv_open_time)");
        TextView textView = (TextView) viewFindViewById;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View viewFindViewById2 = itemView.findViewById(2131362557);
        i.e(viewFindViewById2, "itemView.findViewById<Button>(R.id.btn_subscribed)");
        objectRef.element = (Button) viewFindViewById2;
        RemoteImageView remoteImageViewFindViewById = itemView.findViewById(2131364429);
        i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_tag)");
        RemoteImageView remoteImageView = remoteImageViewFindViewById;
        Context context = ((Button) objectRef.element).getContext();
        i.e(context, "subscribed.context");
        final String strA = c.a(2131886091, context);
        Context context2 = ((Button) objectRef.element).getContext();
        i.e(context2, "subscribed.context");
        final String strA2 = c.a(2131886090, context2);
        try {
            ((Button) objectRef.element).setText(Boolean.parseBoolean(data.getSubscribed()) ? strA : strA2);
            Context context3 = textView.getContext();
            i.e(context3, "openTime.context");
            String strA3 = c.a(2131886092, context3);
            String startTime = data.getStartTime();
            Date date = startTime != null ? new Date(Long.parseLong(startTime)) : null;
            textView.setText(date != null ? new SimpleDateFormat(strA3, Locale.US).format(date) : null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        remoteImageView.load(ConfigUtils.INSTANCE.preLiveTag());
        ((Button) objectRef.element).setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.component.astudio.holder.BannerItemPreLivingHolder.setPreLiveData.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1905284262")) {
                    iSurgeon2.surgeon$dispatch("-1905284262", new Object[]{this, view});
                    return;
                }
                a aVarB = a.b();
                i.e(aVarB, "Sky.getInstance()");
                if (aVarB.k()) {
                    BannerItemPreLivingHolder.this.realSubscribe(data, strA, strA2, (Button) objectRef.element);
                    return;
                }
                a aVarB2 = a.b();
                Context context4 = ((Button) objectRef.element).getContext();
                if (context4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                }
                aVarB2.s((Activity) context4, new l61.a() { // from class: com.aliexpress.component.astudio.holder.BannerItemPreLivingHolder.setPreLiveData.2.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void onLoginCancel(@Nullable Object userData) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1719676794")) {
                            iSurgeon3.surgeon$dispatch("-1719676794", new Object[]{this, userData});
                        } else {
                            com.aliexpress.service.utils.l.e(Constant.TAG, "cancel subscribed,because use cancel login", new Object[0]);
                        }
                    }

                    public void onLoginSuccess(@Nullable LoginInfo loginInfo, @Nullable Object userData) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1340774122")) {
                            iSurgeon3.surgeon$dispatch("-1340774122", new Object[]{this, loginInfo, userData});
                        } else {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            BannerItemPreLivingHolder.this.realSubscribe(data, strA, strA2, (Button) objectRef.element);
                        }
                    }
                });
            }
        });
    }

    @NotNull
    public final BannerItemBean getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-679354819") ? (BannerItemBean) iSurgeon.surgeon$dispatch("-679354819", new Object[]{this}) : this.data;
    }

    @NotNull
    public final TextView getOpenTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "141310171") ? (TextView) iSurgeon.surgeon$dispatch("141310171", new Object[]{this}) : this.openTime;
    }

    @NotNull
    public final Button getSubscribed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2069849752") ? (Button) iSurgeon.surgeon$dispatch("2069849752", new Object[]{this}) : this.subscribed;
    }

    public final void realSubscribe(@NotNull BannerItemBean data, @NotNull String subscribedSuccessStr, @NotNull String subscribeNowStr, @NotNull TextView subscribedTV) {
        String productId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531373503")) {
            iSurgeon.surgeon$dispatch("531373503", new Object[]{this, data, subscribedSuccessStr, subscribeNowStr, subscribedTV});
            return;
        }
        i.f(data, AHEWrapperView.DATA);
        i.f(subscribedSuccessStr, "subscribedSuccessStr");
        i.f(subscribeNowStr, "subscribeNowStr");
        i.f(subscribedTV, "subscribedTV");
        boolean z = Boolean.parseBoolean(data.getSubscribed());
        data.setSubscribed(String.valueOf(!z));
        if (!z) {
            subscribedSuccessStr = subscribeNowStr;
        }
        subscribedTV.setText(subscribedSuccessStr);
        LiveProductSubscribeRequest liveProductSubscribeRequest = new LiveProductSubscribeRequest();
        String liveId = data.getLiveId();
        liveProductSubscribeRequest.liveId = liveId != null ? Long.valueOf(Long.parseLong(liveId)) : null;
        Product product = data.getProduct();
        liveProductSubscribeRequest.productId = (product == null || (productId = product.getProductId()) == null) ? null : Long.valueOf(Long.parseLong(productId));
        Product product2 = data.getProduct();
        liveProductSubscribeRequest.subPostId = product2 != null ? product2.getSubPostId() : null;
        liveProductSubscribeRequest.subscribeOrCancel = !z;
        new o(liveProductSubscribeRequest).asyncRequest();
    }

    public final void setData(@NotNull BannerItemBean bannerItemBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863133135")) {
            iSurgeon.surgeon$dispatch("-863133135", new Object[]{this, bannerItemBean});
        } else {
            i.f(bannerItemBean, "<set-?>");
            this.data = bannerItemBean;
        }
    }

    public final void setOpenTime(@NotNull TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383285705")) {
            iSurgeon.surgeon$dispatch("383285705", new Object[]{this, textView});
        } else {
            i.f(textView, "<set-?>");
            this.openTime = textView;
        }
    }

    public final void setSubscribed(@NotNull Button button) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967764076")) {
            iSurgeon.surgeon$dispatch("1967764076", new Object[]{this, button});
        } else {
            i.f(button, "<set-?>");
            this.subscribed = button;
        }
    }
}
