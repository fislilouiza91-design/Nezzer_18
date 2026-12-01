package com.aliexpress.component.astudio.holder;

import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.astudio.BannerItemBean;
import com.aliexpress.component.astudio.Constant;
import com.aliexpress.component.astudio.Product;
import com.aliexpress.component.astudio.UpComingLiveVideo;
import com.aliexpress.service.utils.NetWorkUtil;
import com.aliexpress.service.utils.l;
import com.aliexpress.ugc.components.modules.player.video.VideoPlayerLayout;
import ib0.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import r81.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010$\u001a\u0004\b8\u0010&\"\u0004\b9\u0010(R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010:R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/aliexpress/component/astudio/holder/BaseBannerViewHolder;", InitSecurityBridge.BLANK_STRING, "Landroid/view/View;", "itemView", "Lcom/aliexpress/component/astudio/BannerItemBean;", AHEWrapperView.DATA, "<init>", "(Landroid/view/View;Lcom/aliexpress/component/astudio/BannerItemBean;)V", "Lkotlin/l;", "setCommonData", "()V", "Landroid/widget/TextView;", "productTitle", "Landroid/widget/TextView;", "getProductTitle", "()Landroid/widget/TextView;", "setProductTitle", "(Landroid/widget/TextView;)V", "productDiscount", "getProductDiscount", "setProductDiscount", "productPrice", "getProductPrice", "setProductPrice", "title", "getTitle", "setTitle", "Lcom/aliexpress/ugc/components/modules/player/video/VideoPlayerLayout;", "videoLayout", "Lcom/aliexpress/ugc/components/modules/player/video/VideoPlayerLayout;", "getVideoLayout", "()Lcom/aliexpress/ugc/components/modules/player/video/VideoPlayerLayout;", "setVideoLayout", "(Lcom/aliexpress/ugc/components/modules/player/video/VideoPlayerLayout;)V", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "productMainPic", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getProductMainPic", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "setProductMainPic", "(Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;)V", "Landroid/widget/ImageButton;", "playIcon", "Landroid/widget/ImageButton;", "getPlayIcon", "()Landroid/widget/ImageButton;", "setPlayIcon", "(Landroid/widget/ImageButton;)V", "Landroid/widget/RelativeLayout;", "productLayout", "Landroid/widget/RelativeLayout;", "getProductLayout", "()Landroid/widget/RelativeLayout;", "setProductLayout", "(Landroid/widget/RelativeLayout;)V", "ivTag", "getIvTag", "setIvTag", "Lcom/aliexpress/component/astudio/BannerItemBean;", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "setItemView", "(Landroid/view/View;)V", "component-a_studio_release"}, k = 1, mv = {1, 4, 2})
public class BaseBannerViewHolder {
    private BannerItemBean data;

    @NotNull
    private View itemView;

    @NotNull
    private RemoteImageView ivTag;

    @NotNull
    private ImageButton playIcon;

    @NotNull
    private TextView productDiscount;

    @NotNull
    private RelativeLayout productLayout;

    @NotNull
    private RemoteImageView productMainPic;

    @NotNull
    private TextView productPrice;

    @NotNull
    private TextView productTitle;

    @NotNull
    private TextView title;

    @NotNull
    private VideoPlayerLayout videoLayout;

    public BaseBannerViewHolder(@NotNull View view, @NotNull BannerItemBean bannerItemBean) {
        i.f(view, "itemView");
        i.f(bannerItemBean, AHEWrapperView.DATA);
        this.itemView = view;
        View viewFindViewById = view.findViewById(2131367764);
        i.e(viewFindViewById, "itemView.findViewById<Te…w>(R.id.tv_product_title)");
        this.productTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(2131367758);
        i.e(viewFindViewById2, "itemView.findViewById<Te…R.id.tv_product_discount)");
        this.productDiscount = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(2131367761);
        i.e(viewFindViewById3, "itemView.findViewById<Te…w>(R.id.tv_product_price)");
        this.productPrice = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(2131368062);
        i.e(viewFindViewById4, "itemView.findViewById<TextView>(R.id.tv_title)");
        this.title = (TextView) viewFindViewById4;
        VideoPlayerLayout videoPlayerLayoutFindViewById = this.itemView.findViewById(2131368286);
        i.e(videoPlayerLayoutFindViewById, "itemView.findViewById<Vi…Layout>(R.id.videoLayout)");
        this.videoLayout = videoPlayerLayoutFindViewById;
        RemoteImageView remoteImageViewFindViewById = this.itemView.findViewById(2131364344);
        i.e(remoteImageViewFindViewById, "itemView.findViewById<Re…R.id.iv_product_main_pic)");
        this.productMainPic = remoteImageViewFindViewById;
        View viewFindViewById5 = this.itemView.findViewById(2131364330);
        i.e(viewFindViewById5, "itemView.findViewById<Im…utton>(R.id.iv_play_live)");
        this.playIcon = (ImageButton) viewFindViewById5;
        View viewFindViewById6 = this.itemView.findViewById(2131364503);
        i.e(viewFindViewById6, "itemView.findViewById(R.id.layout_product)");
        this.productLayout = (RelativeLayout) viewFindViewById6;
        RemoteImageView remoteImageViewFindViewById2 = this.itemView.findViewById(2131364429);
        i.e(remoteImageViewFindViewById2, "itemView.findViewById(R.id.iv_tag)");
        this.ivTag = remoteImageViewFindViewById2;
        this.data = bannerItemBean;
        setCommonData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aliexpress.component.astudio.Product] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ee -> B:73:0x00f3). Please report as a decompilation issue!!! */
    private final void setCommonData() {
        String coverName;
        final String pullStreamUrl;
        String discountOff2Digit;
        String product = Constant.TAG;
        TextView textView = this.title;
        String title = this.data.getTitle();
        if (title == null) {
            title = InitSecurityBridge.BLANK_STRING;
        }
        textView.setText(title);
        boolean zM = t.m(this.data.getStatus(), BannerItemBean.LIVE_STATUS_LIVING, false);
        BannerItemBean bannerItemBean = this.data;
        if (zM) {
            coverName = bannerItemBean.getCoverName();
        } else {
            UpComingLiveVideo upComingLiveVideo = bannerItemBean.getUpComingLiveVideo();
            if (upComingLiveVideo == null || (coverName = upComingLiveVideo.getCoverPicture()) == null) {
                coverName = this.data.getCoverName();
            }
        }
        BannerItemBean bannerItemBean2 = this.data;
        if (zM) {
            pullStreamUrl = bannerItemBean2.getPullStreamUrl();
        } else {
            UpComingLiveVideo upComingLiveVideo2 = bannerItemBean2.getUpComingLiveVideo();
            if (upComingLiveVideo2 == null || (pullStreamUrl = upComingLiveVideo2.getOriginPlayUrl()) == null) {
                pullStreamUrl = this.data.getPullStreamUrl();
            }
        }
        this.videoLayout.setBizCode("AE-ASTUDIO-VIDEO");
        this.videoLayout.loadCover(coverName, true);
        this.videoLayout.setLoop(true);
        if (!zM) {
            this.playIcon.setVisibility(8);
        }
        this.playIcon.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.component.astudio.holder.BaseBannerViewHolder.setCommonData.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1836291132")) {
                    iSurgeon.surgeon$dispatch("1836291132", new Object[]{this, view});
                } else {
                    VideoPlayerLayout.start$default(BaseBannerViewHolder.this.getVideoLayout(), pullStreamUrl, 0, 2, (Object) null);
                    BaseBannerViewHolder.this.getPlayIcon().setVisibility(8);
                }
            }
        });
        this.videoLayout.setMute(true);
        this.videoLayout.setPlayerListener(new c() { // from class: com.aliexpress.component.astudio.holder.BaseBannerViewHolder.setCommonData.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onAudioPlayRender() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-521719041")) {
                    iSurgeon.surgeon$dispatch("-521719041", new Object[]{this});
                } else {
                    l.a(Constant.TAG, "start audio render", new Object[0]);
                }
            }

            public void onBuffering(boolean start) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "450436215")) {
                    iSurgeon.surgeon$dispatch("450436215", new Object[]{this, Boolean.valueOf(start)});
                } else {
                    c.a.a(this, start);
                    l.a(Constant.TAG, "on buffering render", new Object[0]);
                }
            }

            public void onPlayRender() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-911182559")) {
                    iSurgeon.surgeon$dispatch("-911182559", new Object[]{this});
                } else {
                    l.a(Constant.TAG, "start play render", new Object[0]);
                }
            }

            public void onPlayStatusChanged(int os, int ns2, int extra) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-154605454")) {
                    iSurgeon.surgeon$dispatch("-154605454", new Object[]{this, Integer.valueOf(os), Integer.valueOf(ns2), Integer.valueOf(extra)});
                    return;
                }
                l.a(Constant.TAG, "on progress changend " + os + ' ' + ns2 + ' ' + extra, new Object[0]);
            }

            public boolean onProgressUpdate(int position, int duration, int bufferingPercent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "403329874")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("403329874", new Object[]{this, Integer.valueOf(position), Integer.valueOf(duration), Integer.valueOf(bufferingPercent)})).booleanValue();
                }
                return true;
            }
        });
        try {
            NetWorkUtil.ConnectType connectTypeC = NetWorkUtil.c(this.playIcon.getContext());
            boolean zA = a.c().a("setting_switch_play_video", true);
            if (connectTypeC == NetWorkUtil.ConnectType.CONNECT_TYPE_WIFI && zA) {
                this.playIcon.setVisibility(8);
                this.videoLayout.setRadio(this.itemView.getWidth(), this.itemView.getHeight(), 2);
                this.videoLayout.setVideoType(true, InitSecurityBridge.BLANK_STRING);
                this.videoLayout.setNeedCache(false);
                this.videoLayout.stop();
                if (this.videoLayout.isPlaying()) {
                    this.videoLayout.resume();
                } else {
                    this.videoLayout.start(pullStreamUrl, 0);
                }
            } else {
                l.a(Constant.TAG, "video view not play because is not on wifi network and only play on wifi", new Object[0]);
            }
        } catch (Exception e) {
            l.d(product, e, new Object[0]);
        }
        try {
            product = this.data.getProduct();
            if (product != 0) {
                this.productLayout.setVisibility(0);
                TextView textView2 = this.productTitle;
                Product product2 = this.data.getProduct();
                textView2.setText(product2 != null ? product2.getTitle() : null);
                TextView textView3 = this.productPrice;
                Product product3 = this.data.getProduct();
                textView3.setText(product3 != null ? product3.getDisplayPrice() : null);
                Product product4 = this.data.getProduct();
                Integer numValueOf = (product4 == null || (discountOff2Digit = product4.getDiscountOff2Digit()) == null) ? null : Integer.valueOf(Integer.parseInt(discountOff2Digit));
                if (numValueOf == null || numValueOf.intValue() <= 0) {
                    this.productDiscount.setVisibility(8);
                } else {
                    TextView textView4 = this.productDiscount;
                    StringBuilder sb = new StringBuilder();
                    sb.append(numValueOf);
                    sb.append('%');
                    textView4.setText(sb.toString());
                }
                this.productMainPic.setPainterImageShapeType(PainterShapeType.ROUND_CORNER);
                this.productMainPic.cornerRadius(c1.c.a(8.0f));
                RemoteImageView remoteImageView = this.productMainPic;
                Product product5 = this.data.getProduct();
                remoteImageView.load(product5 != null ? product5.getMainImgUrl() : null);
            } else {
                this.productLayout.setVisibility(4);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final View getItemView() {
        return this.itemView;
    }

    @NotNull
    public final RemoteImageView getIvTag() {
        return this.ivTag;
    }

    @NotNull
    public final ImageButton getPlayIcon() {
        return this.playIcon;
    }

    @NotNull
    public final TextView getProductDiscount() {
        return this.productDiscount;
    }

    @NotNull
    public final RelativeLayout getProductLayout() {
        return this.productLayout;
    }

    @NotNull
    public final RemoteImageView getProductMainPic() {
        return this.productMainPic;
    }

    @NotNull
    public final TextView getProductPrice() {
        return this.productPrice;
    }

    @NotNull
    public final TextView getProductTitle() {
        return this.productTitle;
    }

    @NotNull
    public final TextView getTitle() {
        return this.title;
    }

    @NotNull
    public final VideoPlayerLayout getVideoLayout() {
        return this.videoLayout;
    }

    public final void setItemView(@NotNull View view) {
        i.f(view, "<set-?>");
        this.itemView = view;
    }

    public final void setIvTag(@NotNull RemoteImageView remoteImageView) {
        i.f(remoteImageView, "<set-?>");
        this.ivTag = remoteImageView;
    }

    public final void setPlayIcon(@NotNull ImageButton imageButton) {
        i.f(imageButton, "<set-?>");
        this.playIcon = imageButton;
    }

    public final void setProductDiscount(@NotNull TextView textView) {
        i.f(textView, "<set-?>");
        this.productDiscount = textView;
    }

    public final void setProductLayout(@NotNull RelativeLayout relativeLayout) {
        i.f(relativeLayout, "<set-?>");
        this.productLayout = relativeLayout;
    }

    public final void setProductMainPic(@NotNull RemoteImageView remoteImageView) {
        i.f(remoteImageView, "<set-?>");
        this.productMainPic = remoteImageView;
    }

    public final void setProductPrice(@NotNull TextView textView) {
        i.f(textView, "<set-?>");
        this.productPrice = textView;
    }

    public final void setProductTitle(@NotNull TextView textView) {
        i.f(textView, "<set-?>");
        this.productTitle = textView;
    }

    public final void setTitle(@NotNull TextView textView) {
        i.f(textView, "<set-?>");
        this.title = textView;
    }

    public final void setVideoLayout(@NotNull VideoPlayerLayout videoPlayerLayout) {
        i.f(videoPlayerLayout, "<set-?>");
        this.videoLayout = videoPlayerLayout;
    }
}
