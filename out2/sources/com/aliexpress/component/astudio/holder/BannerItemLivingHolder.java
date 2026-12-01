package com.aliexpress.component.astudio.holder;

import android.taobao.windvane.jsbridge.api.d;
import android.view.View;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.astudio.BannerItemBean;
import com.aliexpress.component.astudio.ConfigUtils;
import gg0.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/component/astudio/holder/BannerItemLivingHolder;", "Lcom/aliexpress/component/astudio/holder/BaseBannerViewHolder;", "Lcom/aliexpress/component/astudio/BannerItemBean;", AHEWrapperView.DATA, "Landroid/view/View;", "itemView", "<init>", "(Lcom/aliexpress/component/astudio/BannerItemBean;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "count", "formatLivingCount", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/l;", "setLiveData", "(Landroid/view/View;Lcom/aliexpress/component/astudio/BannerItemBean;)V", "Lcom/aliexpress/component/astudio/BannerItemBean;", "getData", "()Lcom/aliexpress/component/astudio/BannerItemBean;", "setData", "(Lcom/aliexpress/component/astudio/BannerItemBean;)V", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public final class BannerItemLivingHolder extends BaseBannerViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private BannerItemBean data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerItemLivingHolder(@NotNull BannerItemBean bannerItemBean, @NotNull View view) {
        super(view, bannerItemBean);
        i.f(bannerItemBean, AHEWrapperView.DATA);
        i.f(view, "itemView");
        this.data = bannerItemBean;
        setLiveData(view, bannerItemBean);
    }

    private final String formatLivingCount(String count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985897440")) {
            return (String) iSurgeon.surgeon$dispatch("-985897440", new Object[]{this, count});
        }
        if (l.a(count)) {
            return "0";
        }
        float f = Float.parseFloat(count);
        if (t.m(LanguageUtil.getAppLanguage(), "ko_KR", true)) {
            if (f < 10000.0f) {
                return String.valueOf((int) f);
            }
            String string = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f / 10000.0f)}, 1));
            if (t.l(string, ".0", false)) {
                string = string.subSequence(0, string.length() - 2).toString();
            }
            return d.b(string, "만");
        }
        if (f < 1000.0f) {
            return String.valueOf((int) f);
        }
        String string2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f / 1000.0f)}, 1));
        if (t.l(string2, ".0", false)) {
            string2 = string2.subSequence(0, string2.length() - 2).toString();
        }
        return d.b(string2, "K");
    }

    @NotNull
    public final BannerItemBean getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033309838") ? (BannerItemBean) iSurgeon.surgeon$dispatch("1033309838", new Object[]{this}) : this.data;
    }

    public final void setData(@NotNull BannerItemBean bannerItemBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689863680")) {
            iSurgeon.surgeon$dispatch("689863680", new Object[]{this, bannerItemBean});
        } else {
            i.f(bannerItemBean, "<set-?>");
            this.data = bannerItemBean;
        }
    }

    public final void setLiveData(@NotNull View itemView, @NotNull BannerItemBean data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897933556")) {
            iSurgeon.surgeon$dispatch("1897933556", new Object[]{this, itemView, data});
            return;
        }
        i.f(itemView, "itemView");
        i.f(data, AHEWrapperView.DATA);
        itemView.findViewById(2131368286);
        RemoteImageView remoteImageViewFindViewById = itemView.findViewById(2131364429);
        i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.iv_tag)");
        RemoteImageView remoteImageView = remoteImageViewFindViewById;
        View viewFindViewById = itemView.findViewById(2131364537);
        i.e(viewFindViewById, "itemView.findViewById<TextView>(R.id.like_count)");
        TextView textView = (TextView) viewFindViewById;
        RemoteImageView remoteImageViewFindViewById2 = itemView.findViewById(2131364282);
        i.e(remoteImageViewFindViewById2, "itemView.findViewById<Re…(R.id.iv_like_atmosphere)");
        RemoteImageView remoteImageView2 = remoteImageViewFindViewById2;
        try {
            String viewCount = data.getViewCount();
            if (viewCount == null) {
                viewCount = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(formatLivingCount(viewCount));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        ConfigUtils.Companion companion = ConfigUtils.INSTANCE;
        remoteImageView.load(companion.livingTag());
        remoteImageView2.load(companion.atmosphereUrl());
    }
}
