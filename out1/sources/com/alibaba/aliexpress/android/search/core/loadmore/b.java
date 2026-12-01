package com.alibaba.aliexpress.android.search.core.loadmore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.felin.core.viewgroup.FelinFooterView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ut.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f7051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f7052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View.OnClickListener f7053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Lambda f7054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public LoadMoreState f7055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public FrameLayout f7056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public FelinFooterView f7057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public TextView f7058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public TextView f7059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public TextView f7060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public ViewGroup f7061k;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7062a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            try {
                iArr[LoadMoreState.STATE_NO_MORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadMoreState.STATE_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadMoreState.STATE_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoadMoreState.STATE_DISABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7062a = iArr;
        }
    }

    public b(@NotNull Context context, @Nullable String str, @Nullable View.OnClickListener onClickListener, @NotNull kv1.a<l> aVar) {
        i.f(context, "context");
        i.f(aVar, "failListener");
        this.f7051a = context;
        this.f7052b = str;
        this.f7053c = onClickListener;
        this.f7054d = (Lambda) aVar;
        this.f7055e = LoadMoreState.STATE_COMPLETE;
    }

    public static void e(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966000387")) {
            iSurgeon.surgeon$dispatch("966000387", new Object[]{bVar, view});
            return;
        }
        i.f(bVar, "this$0");
        bVar.b(LoadMoreState.STATE_LOADING, null);
        bVar.f7053c.onClick(view);
    }

    @NotNull
    public final View a(@NotNull ViewGroup viewGroup) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "409687746")) {
            return (View) iSurgeon.surgeon$dispatch("409687746", new Object[]{this, viewGroup});
        }
        Context context = this.f7051a;
        this.f7056f = new FrameLayout(context);
        LayoutInflater.from(context).inflate(2131560620, (ViewGroup) this.f7056f, true);
        FrameLayout frameLayout = this.f7056f;
        View viewFindViewById = frameLayout != null ? frameLayout.findViewById(2131364921) : null;
        this.f7057g = viewFindViewById instanceof FelinFooterView ? (FelinFooterView) viewFindViewById : null;
        FrameLayout frameLayout2 = this.f7056f;
        View viewFindViewById2 = frameLayout2 != null ? frameLayout2.findViewById(2131365713) : null;
        this.f7061k = viewFindViewById2 instanceof ViewGroup ? (ViewGroup) viewFindViewById2 : null;
        FrameLayout frameLayout3 = this.f7056f;
        View viewFindViewById3 = frameLayout3 != null ? frameLayout3.findViewById(2131365720) : null;
        this.f7058h = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        FrameLayout frameLayout4 = this.f7056f;
        View viewFindViewById4 = frameLayout4 != null ? frameLayout4.findViewById(2131365711) : null;
        this.f7059i = viewFindViewById4 instanceof TextView ? (TextView) viewFindViewById4 : null;
        FrameLayout frameLayout5 = this.f7056f;
        View viewFindViewById5 = frameLayout5 != null ? frameLayout5.findViewById(2131367633) : null;
        this.f7060j = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
        TextView textView = this.f7059i;
        if (textView != null) {
            textView.setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, i10));
        }
        ka.c cVar = ka.c.f14400a;
        String str = this.f7052b;
        if (!cVar.i(str) && i.a(str, "appJustForYouNew")) {
            ViewGroup viewGroup2 = this.f7061k;
            if ((viewGroup2 != null ? viewGroup2.getLayoutParams() : null) != null) {
                ViewGroup viewGroup3 = this.f7061k;
                ViewGroup.LayoutParams layoutParams = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = com.aliexpress.service.utils.a.a(context, 80.0f);
                }
            }
        }
        b(this.f7055e, null);
        FrameLayout frameLayout6 = this.f7056f;
        i.c(frameLayout6);
        return frameLayout6;
    }

    public final void b(@NotNull LoadMoreState loadMoreState, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740768173")) {
            iSurgeon.surgeon$dispatch("-740768173", new Object[]{this, loadMoreState, str});
            return;
        }
        i.f(loadMoreState, "state");
        this.f7055e = loadMoreState;
        int i10 = a.f7062a[loadMoreState.ordinal()];
        if (i10 == 1) {
            ViewGroup viewGroup = this.f7061k;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            FelinFooterView felinFooterView = this.f7057g;
            if (felinFooterView != null) {
                felinFooterView.setStatus(0);
            }
            TextView textView = this.f7058h;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f7059i;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            FelinFooterView felinFooterView2 = this.f7057g;
            if (felinFooterView2 != null) {
                felinFooterView2.setVisibility(8);
            }
            TextView textView3 = this.f7060j;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(0);
            return;
        }
        ka.c cVar = ka.c.f14400a;
        String str2 = this.f7052b;
        if (i10 == 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "157863140") ? ((Boolean) iSurgeon2.surgeon$dispatch("157863140", new Object[]{this})).booleanValue() : cVar.i(str2)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "341822124")) {
                    iSurgeon3.surgeon$dispatch("341822124", new Object[]{this});
                    return;
                }
                FelinFooterView felinFooterView3 = this.f7057g;
                if (felinFooterView3 != null) {
                    felinFooterView3.setStatus(0);
                }
                TextView textView4 = this.f7058h;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                TextView textView5 = this.f7059i;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
                FelinFooterView felinFooterView4 = this.f7057g;
                if (felinFooterView4 == null) {
                    return;
                }
                felinFooterView4.setVisibility(8);
                return;
            }
            ViewGroup viewGroup2 = this.f7061k;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            FelinFooterView felinFooterView5 = this.f7057g;
            if (felinFooterView5 != null) {
                felinFooterView5.setStatus(3);
            }
            FelinFooterView felinFooterView6 = this.f7057g;
            if (felinFooterView6 != null) {
                felinFooterView6.setVisibility(0);
            }
            FrameLayout frameLayout = this.f7056f;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView6 = this.f7058h;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.f7059i;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.f7060j;
            if (textView8 == null) {
                return;
            }
            textView8.setVisibility(8);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            FelinFooterView felinFooterView7 = this.f7057g;
            if (felinFooterView7 != null) {
                felinFooterView7.setStatus(0);
            }
            TextView textView9 = this.f7058h;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            TextView textView10 = this.f7059i;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            FelinFooterView felinFooterView8 = this.f7057g;
            if (felinFooterView8 != null) {
                felinFooterView8.setVisibility(8);
            }
            TextView textView11 = this.f7060j;
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.f7061k;
            if (viewGroup3 == null) {
                return;
            }
            viewGroup3.setVisibility(8);
            return;
        }
        if (cVar.i(str2)) {
            this.f7054d.invoke();
            return;
        }
        ViewGroup viewGroup4 = this.f7061k;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        TextView textView12 = this.f7058h;
        ViewGroup.LayoutParams layoutParams = textView12 != null ? textView12.getLayoutParams() : null;
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            TextView textView13 = this.f7058h;
            i.c(textView13);
            ((LinearLayout.LayoutParams) layoutParams).topMargin = com.aliexpress.service.utils.a.a(textView13.getContext(), 0.0f);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1438096188")) {
                iSurgeon4.surgeon$dispatch("-1438096188", new Object[]{this, Boolean.FALSE});
            } else {
                TextView textView14 = this.f7059i;
                ViewGroup.LayoutParams layoutParams2 = textView14 != null ? textView14.getLayoutParams() : null;
                if (layoutParams2 != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    TextView textView15 = this.f7058h;
                    layoutParams3.topMargin = com.aliexpress.service.utils.a.a(textView15 != null ? textView15.getContext() : null, 0.0f);
                }
            }
        }
        FelinFooterView felinFooterView9 = this.f7057g;
        if (felinFooterView9 != null) {
            felinFooterView9.setStatus(4);
        }
        TextView textView16 = this.f7058h;
        if (textView16 != null) {
            textView16.setVisibility(0);
        }
        TextView textView17 = this.f7059i;
        if (textView17 != null) {
            textView17.setVisibility(0);
        }
        FelinFooterView felinFooterView10 = this.f7057g;
        if (felinFooterView10 != null) {
            felinFooterView10.setVisibility(8);
        }
        TextView textView18 = this.f7060j;
        if (textView18 == null) {
            return;
        }
        textView18.setVisibility(8);
    }

    @NotNull
    public final LoadMoreState c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1519889997") ? (LoadMoreState) iSurgeon.surgeon$dispatch("1519889997", new Object[]{this}) : this.f7055e;
    }

    public final void d(@NotNull com.aliexpress.anc.recyclerview.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266993920")) {
            iSurgeon.surgeon$dispatch("266993920", new Object[]{this, aVar});
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868030659")) {
            iSurgeon.surgeon$dispatch("-868030659", new Object[]{this});
        } else {
            g(false);
        }
    }

    public final void g(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922535985")) {
            iSurgeon.surgeon$dispatch("1922535985", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        FrameLayout frameLayout = this.f7056f;
        if (frameLayout != null) {
            frameLayout.setVisibility(z10 ? 0 : 8);
        }
        TextView textView = this.f7058h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f7059i;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593718584")) {
            iSurgeon.surgeon$dispatch("1593718584", new Object[]{this});
        } else {
            g(true);
            b(LoadMoreState.STATE_LOADING, null);
        }
    }
}
