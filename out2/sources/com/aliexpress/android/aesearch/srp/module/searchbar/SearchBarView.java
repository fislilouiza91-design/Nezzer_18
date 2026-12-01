package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataHandle;
import com.aliexpress.module.coinsdk.service.account.CoinAccountDataListener;
import com.aliexpress.module.coinsdk.service.account.CoinModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0015R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/searchbar/SearchBarView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "entryView", "Lkotlin/l;", "mountCoinEntry", "(Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "query", "updateQuery", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "isLightMode", "isSystemDark", "changeMode", "(ZZ)V", "isMainSearch", "osf", "setMainSearch", "(ZLjava/lang/String;)V", "show", "updateNewBadge", "(Z)V", "Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;", "style", "updateAtmosphere", "(Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;Z)V", "isWhite", "updateBackArrowColor", "Lcom/aliexpress/android/aesearch/srp/module/searchbar/b;", "d", "Lcom/aliexpress/android/aesearch/srp/module/searchbar/b;", "getListener", "()Lcom/aliexpress/android/aesearch/srp/module/searchbar/b;", "setListener", "(Lcom/aliexpress/android/aesearch/srp/module/searchbar/b;)V", "listener", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchBarView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final iy.a a;

    @NotNull
    public String b;

    @NotNull
    public String c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public b listener;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchBoxStyle.values().length];
            iArr[SearchBoxStyle.BRANDZONE.ordinal()] = 1;
            iArr[SearchBoxStyle.TRANSPARENT_BORDER.ordinal()] = 2;
            iArr[SearchBoxStyle.DEFAULT.ordinal()] = 3;
            iArr[SearchBoxStyle.LIGHT.ordinal()] = 4;
            iArr[SearchBoxStyle.DARK.ordinal()] = 5;
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public SearchBarView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(ViewGroup viewGroup, SearchBarView searchBarView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880532824")) {
            iSurgeon.surgeon$dispatch("1880532824", new Object[]{viewGroup, searchBarView, str});
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.width = (str == null || str.equals("0")) ? -2 : searchBarView.getResources().getDimensionPixelSize(2131165642);
        viewGroup.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void setMainSearch$default(SearchBarView searchBarView, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        searchBarView.setMainSearch(z, str);
    }

    public final void changeMode(boolean isLightMode, boolean isSystemDark) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660442613")) {
            iSurgeon.surgeon$dispatch("1660442613", new Object[]{this, Boolean.valueOf(isLightMode), Boolean.valueOf(isSystemDark)});
            return;
        }
        int color = Color.parseColor((!isLightMode || isSystemDark) ? CommonSearchBar.FOREGROUND_LIGHT : "#191919");
        iy.a aVar = this.a;
        aVar.i(color);
        aVar.l(2131362480);
    }

    @Nullable
    public final b getListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1597506685") ? (b) iSurgeon.surgeon$dispatch("-1597506685", new Object[]{this}) : this.listener;
    }

    public final void mountCoinEntry(@Nullable View entryView) {
        ICoinAccountService serviceInstance;
        CoinModel coinModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897643886")) {
            iSurgeon.surgeon$dispatch("-897643886", new Object[]{this, entryView});
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) this.a.b(2131363486);
        if (viewGroup == null || (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class)) == null) {
            return;
        }
        CoinAccountDataHandle coinAccountDataHandleCreateCoinAccountDataHandle = serviceInstance.createCoinAccountDataHandle("SRP", new CoinAccountDataListener() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.d
            public final void onCoinAmountChanged(String str) {
                SearchBarView.a(viewGroup, this, str);
            }
        });
        Long l = (coinAccountDataHandleCreateCoinAccountDataHandle == null || (coinModel = coinAccountDataHandleCreateCoinAccountDataHandle.getCoinModel()) == null) ? null : coinModel.coinNum;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.width = (l == null || l.longValue() <= 0) ? -2 : getResources().getDimensionPixelSize(2131165642);
        viewGroup.setLayoutParams(layoutParams);
        viewGroup.removeAllViews();
        if (entryView == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewParent parent = entryView.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(entryView);
        }
        ViewGroup.LayoutParams layoutParams2 = entryView.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
        layoutParams3.gravity = 8388627;
        layoutParams3.setMarginEnd(getResources().getDimensionPixelSize(2131165643));
        viewGroup.addView(entryView, layoutParams3);
        viewGroup.setVisibility(0);
    }

    public final void setListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140041297")) {
            iSurgeon.surgeon$dispatch("140041297", new Object[]{this, bVar});
        } else {
            this.listener = bVar;
        }
    }

    public final void setMainSearch(boolean isMainSearch, @NotNull String osf) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220154401")) {
            iSurgeon.surgeon$dispatch("-220154401", new Object[]{this, Boolean.valueOf(isMainSearch), osf});
            return;
        }
        i.f(osf, "osf");
        this.c = osf;
        this.a.t(2131362903, isMainSearch);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateAtmosphere(@NotNull SearchBoxStyle style, boolean isLightMode) throws NoWhenBranchMatchedException {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215429864")) {
            iSurgeon.surgeon$dispatch("1215429864", new Object[]{this, style, Boolean.valueOf(isLightMode)});
            return;
        }
        i.f(style, "style");
        int i2 = a.a[style.ordinal()];
        if (i2 != 1) {
            i = 2131231353;
            if (i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    i = 2131231357;
                } else {
                    if (i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 2131231355;
                }
            }
        } else {
            i = 2131231354;
        }
        this.a.f(ContextCompat.c.b(getContext(), i));
        changeMode(isLightMode, (getResources().getConfiguration().uiMode & 48) == 32);
    }

    public final void updateBackArrowColor(boolean isWhite, boolean isLightMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-600244802")) {
            iSurgeon.surgeon$dispatch("-600244802", new Object[]{this, Boolean.valueOf(isWhite), Boolean.valueOf(isLightMode)});
            return;
        }
        if (!isWhite) {
            changeMode(isLightMode, (getResources().getConfiguration().uiMode & 48) == 32);
            return;
        }
        int color = Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT);
        iy.a aVar = this.a;
        aVar.i(color);
        aVar.l(2131362480);
    }

    public final void updateNewBadge(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066870248")) {
            iSurgeon.surgeon$dispatch("-2066870248", new Object[]{this, Boolean.valueOf(show)});
        } else {
            this.a.t(2131363157, show);
        }
    }

    public final void updateQuery(@NotNull String query) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140284781")) {
            iSurgeon.surgeon$dispatch("1140284781", new Object[]{this, query});
            return;
        }
        i.f(query, "query");
        if (query.length() == 0) {
            return;
        }
        this.b = query;
        iy.a aVar = this.a;
        aVar.q(2131363289, query);
        aVar.k(2131362918, query);
    }

    public /* synthetic */ SearchBarView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        iy.a aVar = new iy.a(this);
        this.a = aVar;
        this.b = InitSecurityBridge.BLANK_STRING;
        this.c = InitSecurityBridge.BLANK_STRING;
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131560952, (ViewGroup) this, true);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797422770")) {
            iSurgeon.surgeon$dispatch("-1797422770", new Object[]{this});
        } else {
            aVar.p(2131362480, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView$setupClickListeners$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m548invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m548invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1140473709")) {
                        iSurgeon2.surgeon$dispatch("-1140473709", new Object[]{this});
                        return;
                    }
                    b listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.a();
                    }
                }
            });
            aVar.p(2131362801, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView$setupClickListeners$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m549invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m549invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1011390990")) {
                        iSurgeon2.surgeon$dispatch("-1011390990", new Object[]{this});
                        return;
                    }
                    b listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.d(this.this$0.b);
                    }
                }
            });
            aVar.p(2131363289, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView$setupClickListeners$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m550invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m550invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-882308271")) {
                        iSurgeon2.surgeon$dispatch("-882308271", new Object[]{this});
                        return;
                    }
                    b listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.d(this.this$0.b);
                    }
                }
            });
            aVar.p(2131362918, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView$setupClickListeners$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m551invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m551invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-753225552")) {
                        iSurgeon2.surgeon$dispatch("-753225552", new Object[]{this});
                        return;
                    }
                    b listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.d(this.this$0.b);
                    }
                }
            });
            aVar.p(2131362903, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView$setupClickListeners$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m552invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m552invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-624142833")) {
                        iSurgeon2.surgeon$dispatch("-624142833", new Object[]{this});
                        return;
                    }
                    b listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.b(this.this$0.c);
                    }
                }
            });
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1194348183")) {
            iSurgeon2.surgeon$dispatch("1194348183", new Object[]{this});
            return;
        }
        aVar.k(2131362903, getContext().getString(2131886427));
        View viewB = aVar.b(2131362903);
        if (viewB != null) {
            ViewCompat.p(viewB, new e());
        }
    }
}
