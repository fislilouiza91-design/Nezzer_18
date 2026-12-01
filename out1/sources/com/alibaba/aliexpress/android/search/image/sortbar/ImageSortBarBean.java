package com.alibaba.aliexpress.android.search.image.sortbar;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarItemBean;", "content", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "Companion", "a", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSortBarBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "nt_imagesearch_sortbar";

    @Nullable
    private List<ImageSortBarItemBean> content;

    @Nullable
    public final List<ImageSortBarItemBean> getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2111242778") ? (List) iSurgeon.surgeon$dispatch("-2111242778", new Object[]{this}) : this.content;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117165867") ? (String) iSurgeon.surgeon$dispatch("-117165867", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126344289")) {
            return (a) iSurgeon.surgeon$dispatch("-2126344289", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        try {
            ImageSortBarBean imageSortBarBean = (ImageSortBarBean) data.toJavaObject(ImageSortBarBean.class);
            fb.b bVar = new fb.b();
            bVar.P0(imageSortBarBean);
            return bVar;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return new fb.b();
        }
    }

    public final void setContent(@Nullable List<ImageSortBarItemBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922069698")) {
            iSurgeon.surgeon$dispatch("-1922069698", new Object[]{this, list});
        } else {
            this.content = list;
        }
    }
}
