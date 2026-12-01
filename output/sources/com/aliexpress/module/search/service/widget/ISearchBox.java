package com.aliexpress.module.search.service.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Keep;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.uc.webview.export.media.MessageID;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/module/search/service/widget/ISearchBox;", "", "Landroid/content/Context;", "context", "Lkotlin/l;", MessageID.onDestroy, "(Landroid/content/Context;)V", "onRefresh", "()V", MessageID.onReset, "Landroid/widget/TextView;", "getHintTv", "()Landroid/widget/TextView;", "Landroid/view/ViewGroup;", "getView", "()Landroid/view/ViewGroup;", AKPopConfig.ATTACH_MODE_VIEW, "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ISearchBox {
    @Nullable
    TextView getHintTv();

    @Nullable
    ViewGroup getView();

    void onDestroy(@Nullable Context context);

    void onRefresh();

    void onReset();
}
