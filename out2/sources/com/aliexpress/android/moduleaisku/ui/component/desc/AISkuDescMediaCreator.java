package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import com.aliexpress.module.productdesc.service.pojo.MediaBlock;
import com.taobao.orange.OrangeConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuDescMediaCreator extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w a;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuDescMediaCreator$AISkuAncDescMediaV2ViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Ljt/b;", "Lad0/a;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncDescMediaV2ViewHolder extends AISkuNativeViewHolder<jt.b> implements ad0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AEVideoPlayerView b;

        @Nullable
        public final RemoteImageViewExt c;

        @NotNull
        public final w d;
        public boolean e;
        public long f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncDescMediaV2ViewHolder(@NotNull AEVideoPlayerView aEVideoPlayerView, @NotNull w wVar) {
            super(aEVideoPlayerView, wVar);
            i.f(wVar, "skuTracker");
            this.b = aEVideoPlayerView;
            this.d = new w(null, 3);
            aEVideoPlayerView.setMPositionStore(this);
            aEVideoPlayerView.setTrackInfoListener(new a(aEVideoPlayerView, this));
            AEBaseVideoControllerView mController = aEVideoPlayerView.getMController();
            this.c = mController != null ? (RemoteImageViewExt) mController.findViewById(2131363002) : null;
        }

        public final void T(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "511787141")) {
                iSurgeon.surgeon$dispatch("511787141", new Object[]{this, Long.valueOf(j)});
                return;
            }
            if (j <= 0) {
                j = 0;
            }
            this.f = j;
        }

        @Override // ad0.a
        public final void l(@NotNull Context context, long j, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-895945419")) {
                iSurgeon.surgeon$dispatch("-895945419", new Object[]{this, context, str, Long.valueOf(j)});
            } else {
                i.f(str, DialogData.ActionBtn.ACTION_URL);
                T(j);
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-674956907")) {
                iSurgeon.surgeon$dispatch("-674956907", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            AEVideoPlayerView aEVideoPlayerView = this.b;
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "478412532")) {
                    iSurgeon2.surgeon$dispatch("478412532", new Object[]{this});
                    return;
                }
                if (this.e) {
                    aEVideoPlayerView.resume();
                }
                this.e = false;
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-37721741")) {
                iSurgeon3.surgeon$dispatch("-37721741", new Object[]{this});
            } else if (!aEVideoPlayerView.isPlaying() && !aEVideoPlayerView.isBufferingPlaying()) {
                this.e = false;
            } else {
                this.e = true;
                aEVideoPlayerView.pause();
            }
        }

        @Override // ad0.a
        public final long t(@NotNull Context context, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1482902361") ? ((Long) iSurgeon.surgeon$dispatch("-1482902361", new Object[]{this, context, str})).longValue() : this.f;
        }

        @Override // ad0.a
        public final void x(@NotNull Context context, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-204230359")) {
                iSurgeon.surgeon$dispatch("-204230359", new Object[]{this, context, str});
            } else {
                i.f(str, DialogData.ActionBtn.ACTION_URL);
                T(0L);
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(@Nullable jt.b bVar) {
            IGalaxyComponent data;
            String str;
            int i;
            int i2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1608254675")) {
                iSurgeon.surgeon$dispatch("-1608254675", new Object[]{this, bVar});
                return;
            }
            if (bVar == null || (data = bVar.getData()) == null) {
                return;
            }
            JSONObject fields = data.getFields();
            Object obj = fields != null ? fields.get("mediaInfo") : null;
            MediaBlock mediaBlock = obj instanceof MediaBlock ? (MediaBlock) obj : null;
            JSONObject fields2 = data.getFields();
            if (fields2 != null) {
                fields2.getString("productId");
            }
            AEVideoPlayerView aEVideoPlayerView = this.b;
            if (mediaBlock != null && (str = mediaBlock.previewImage) != null && str.length() > 0) {
                RemoteImageViewExt remoteImageViewExt = this.c;
                if (remoteImageViewExt != null) {
                    remoteImageViewExt.setTag(mediaBlock);
                }
                if (remoteImageViewExt != null) {
                    remoteImageViewExt.setFadeIn(false);
                }
                int i3 = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).widthPixels;
                MediaBlock.Style style = mediaBlock.style;
                int i4 = (style == null || (i = style.height) <= 0 || (i2 = style.width) <= 0) ? i3 : (int) ((i / i2) * i3);
                ViewGroup.LayoutParams layoutParams = aEVideoPlayerView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i3;
                }
                ViewGroup.LayoutParams layoutParams2 = aEVideoPlayerView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i4;
                }
                aEVideoPlayerView.requestLayout();
                JSONObject fields3 = data.getFields();
                Boolean bool = fields3 != null ? fields3.getBoolean("rgb565") : null;
                if ((bool == null ? false : bool.booleanValue()) && remoteImageViewExt != null) {
                    remoteImageViewExt.setBitmapConfig(Bitmap.Config.RGB_565);
                }
                if (remoteImageViewExt != null) {
                    remoteImageViewExt.load(mediaBlock.previewImage);
                }
            }
            if (mediaBlock != null) {
                String str2 = mediaBlock.mediaUrl;
                if (str2 == null || kotlin.text.w.E(str2)) {
                    return;
                }
                Uri.Builder builderBuildUpon = Uri.parse(mediaBlock.mediaUrl).buildUpon();
                String config = OrangeConfig.getInstance().getConfig("detail_player_config", "enableH265", "true");
                if (config != null ? Boolean.parseBoolean(config) : true) {
                    builderBuildUpon.appendQueryParameter("definition", "h265");
                    builderBuildUpon.appendQueryParameter("from", "android");
                }
                String string = builderBuildUpon.build().toString();
                i.e(string, "uriBuilder.build().toString()");
                aEVideoPlayerView.setUp(string, null);
            }
        }
    }

    public AISkuDescMediaCreator(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66771844")) {
            return (AISkuAncDescMediaV2ViewHolder) iSurgeon.surgeon$dispatch("66771844", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558733, viewGroup, viewGroup, "parent", false);
        i.d(viewB, "null cannot be cast to non-null type com.aliexpress.component.media.video.AEVideoPlayerView");
        AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) viewB;
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        aEVideoPlayerView.setMController(new AEDetailVideoControllerView(context));
        return new AISkuAncDescMediaV2ViewHolder(aEVideoPlayerView, this.a);
    }
}
