package com.aliexpress.android.aehome.modules.searchBar.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/android/aehome/modules/searchBar/ui/SearchBarHostView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "applyDefaultPadding", "()V", "applyChoicePadding", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "a", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getBgLayer", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "bgLayer", "b", "Landroid/widget/FrameLayout;", "getContentLayer", "()Landroid/widget/FrameLayout;", "contentLayer", "c", "getPlaceholderLayer", "placeholderLayer", "Companion", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchBarHostView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int HEIGHT_DP_DEFAULT = 54;

    @NotNull
    public static final String ID_NAME_BG_LAYER = "sb_bg_layer";

    @NotNull
    public static final String ID_NAME_CONTENT_LAYER = "sb_content_layer";

    @NotNull
    public static final String ID_NAME_PLACEHOLDER_LAYER = "sb_placeholder_layer";

    @NotNull
    public static final String LAYOUT_RES_ID_KEY = "home_search_bar_host";
    public static final int PADDING_BOTTOM_CHOICE_DP = 4;
    public static final int PADDING_BOTTOM_DEFAULT_DP = 4;
    public static final int PADDING_TOP_CHOICE_DP = 0;
    public static final int PADDING_TOP_DEFAULT_DP = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RemoteImageView bgLayer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout contentLayer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout placeholderLayer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchBarHostView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public final int a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565103622") ? ((Integer) iSurgeon.surgeon$dispatch("565103622", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public final void applyChoicePadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1202012989")) {
            iSurgeon.surgeon$dispatch("1202012989", new Object[]{this});
        } else {
            setPadding(getPaddingLeft(), a(0), getPaddingRight(), a(4));
        }
    }

    public final void applyDefaultPadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106399981")) {
            iSurgeon.surgeon$dispatch("106399981", new Object[]{this});
        } else {
            setPadding(getPaddingLeft(), a(8), getPaddingRight(), a(4));
        }
    }

    @NotNull
    public final RemoteImageView getBgLayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-561071509") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-561071509", new Object[]{this}) : this.bgLayer;
    }

    @NotNull
    public final FrameLayout getContentLayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1650831868") ? (FrameLayout) iSurgeon.surgeon$dispatch("1650831868", new Object[]{this}) : this.contentLayer;
    }

    @NotNull
    public final FrameLayout getPlaceholderLayer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "651345602") ? (FrameLayout) iSurgeon.surgeon$dispatch("651345602", new Object[]{this}) : this.placeholderLayer;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchBarHostView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ SearchBarHostView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchBarHostView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        LayoutInflater.from(context).inflate(2131559544, (ViewGroup) this, true);
        RemoteImageView remoteImageViewFindViewById = findViewById(2131366189);
        if (remoteImageViewFindViewById != null) {
            this.bgLayer = remoteImageViewFindViewById;
            FrameLayout frameLayout = (FrameLayout) findViewById(2131366190);
            if (frameLayout != null) {
                this.contentLayer = frameLayout;
                FrameLayout frameLayout2 = (FrameLayout) findViewById(2131366191);
                if (frameLayout2 != null) {
                    this.placeholderLayer = frameLayout2;
                    setBackgroundColor(0);
                    applyDefaultPadding();
                    return;
                }
                throw new IllegalStateException("home_search_bar_host.xml missing @+id/sb_placeholder_layer");
            }
            throw new IllegalStateException("home_search_bar_host.xml missing @+id/sb_content_layer");
        }
        throw new IllegalStateException("home_search_bar_host.xml missing @+id/sb_bg_layer");
    }
}
