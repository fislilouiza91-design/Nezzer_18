package com.aliexpress.android.aesearch.common.ahe.widget.imageview;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/widget/imageview/SearchImageWidgetNode;", "Lcom/aliexpress/component/ahe/view/AHEAEImageViewWidgetNodeV2;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "Landroid/content/Context;", "context", "Landroid/view/View;", "weakView", "Lkotlin/l;", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "MAIN_IMAGE_USERID", "Ljava/lang/String;", "Builder", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchImageWidgetNode extends AHEAEImageViewWidgetNodeV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String MAIN_IMAGE_USERID = "mainImage";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aesearch/common/ahe/widget/imageview/SearchImageWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1031100047") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1031100047", new Object[]{this, object}) : new SearchImageWidgetNode();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    @NotNull
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94605018") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("94605018", new Object[]{this, object}) : new SearchImageWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2, com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public void onRenderView(@Nullable Context context, @Nullable View weakView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889618284")) {
            iSurgeon.surgeon$dispatch("-889618284", new Object[]{this, context, weakView});
            return;
        }
        if (i.a(this.MAIN_IMAGE_USERID, getUserId())) {
            RemoteImageView remoteImageView = weakView instanceof RemoteImageView ? (RemoteImageView) weakView : null;
            if (remoteImageView != null) {
                remoteImageView.uisizePixel(480);
            }
        }
        super.onRenderView(context, weakView);
    }
}
