package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TBDefaultLoadMoreFooter extends TBLoadMoreFooter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f5963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CustomProgressBar f5964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TBLoadMoreFooter.LoadMoreState f5965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f5966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f5967e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5968a;

        static {
            int[] iArr = new int[TBLoadMoreFooter.LoadMoreState.values().length];
            f5968a = iArr;
            try {
                iArr[TBLoadMoreFooter.LoadMoreState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5968a[TBLoadMoreFooter.LoadMoreState.PUSH_TO_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5968a[TBLoadMoreFooter.LoadMoreState.RELEASE_TO_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5968a[TBLoadMoreFooter.LoadMoreState.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TBDefaultLoadMoreFooter(Context context) {
        super(context);
        TBLoadMoreFooter.LoadMoreState loadMoreState = TBLoadMoreFooter.LoadMoreState.NONE;
        this.f5965c = loadMoreState;
        this.f5966d = new String[]{getContext().getString(2131891519), getContext().getString(2131891526), getContext().getString(2131891521), getContext().getString(2131891520)};
        this.f5967e = new String[]{getContext().getString(2131891519), getContext().getString(2131891526), getContext().getString(2131891521), getContext().getString(2131891520)};
        float f10 = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        linearLayout.setGravity(1);
        int i10 = (int) (12.0f * f10);
        linearLayout.setPadding(0, i10, 0, 0);
        addView(linearLayout, layoutParams);
        CustomProgressBar customProgressBar = new CustomProgressBar(context);
        this.f5964b = customProgressBar;
        customProgressBar.setId(2131368163);
        int i11 = (int) (f10 * 28.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i11, i11);
        layoutParams2.rightMargin = i10;
        customProgressBar.setVisibility(8);
        linearLayout.addView(customProgressBar, layoutParams2);
        TextView textView = new TextView(context);
        this.f5963a = textView;
        textView.setId(2131368164);
        textView.setText(2131891519);
        textView.setTextSize(1, 10.0f);
        textView.setGravity(16);
        textView.setTextColor(Color.parseColor("#444444"));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, i11));
        setBackgroundResource(2131101109);
        changeToState(loadMoreState);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void changeToState(TBLoadMoreFooter.LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559566045")) {
            iSurgeon.surgeon$dispatch("-1559566045", new Object[]{this, loadMoreState});
            return;
        }
        TextView textView = this.f5963a;
        if (textView == null || this.f5965c == loadMoreState) {
            return;
        }
        this.f5965c = loadMoreState;
        int i10 = a.f5968a[loadMoreState.ordinal()];
        String[] strArr = this.f5966d;
        CustomProgressBar customProgressBar = this.f5964b;
        if (i10 == 1) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr2 = this.f5967e;
            textView.setText(strArr2 == null ? strArr[3] : strArr2[3]);
            return;
        }
        if (i10 == 2) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr3 = this.f5967e;
            textView.setText(strArr3 == null ? strArr[0] : strArr3[0]);
            setVisibility(0);
            return;
        }
        if (i10 == 3) {
            customProgressBar.stopLoadingAnimation();
            customProgressBar.setVisibility(8);
            String[] strArr4 = this.f5967e;
            textView.setText(strArr4 == null ? strArr[1] : strArr4[1]);
            setVisibility(0);
            return;
        }
        if (i10 != 4) {
            return;
        }
        customProgressBar.setVisibility(0);
        customProgressBar.startLoadingAnimaton();
        String[] strArr5 = this.f5967e;
        textView.setText(strArr5 == null ? strArr[2] : strArr5[2]);
        setVisibility(0);
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public TBLoadMoreFooter.LoadMoreState getCurrentState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1078719323") ? (TBLoadMoreFooter.LoadMoreState) iSurgeon.surgeon$dispatch("-1078719323", new Object[]{this}) : this.f5965c;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public TextView getLoadMoreTipView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-761358676") ? (TextView) iSurgeon.surgeon$dispatch("-761358676", new Object[]{this}) : this.f5963a;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTipColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557280421")) {
            iSurgeon.surgeon$dispatch("557280421", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TextView textView = this.f5963a;
        if (textView != null) {
            textView.setTextColor(i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setLoadMoreTips(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450335089")) {
            iSurgeon.surgeon$dispatch("450335089", new Object[]{this, strArr});
            return;
        }
        if (strArr == null || strArr.length != 4) {
            this.f5967e = null;
        }
        this.f5967e = strArr;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBLoadMoreFooter
    public void setProgress(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1700143244")) {
            iSurgeon.surgeon$dispatch("1700143244", new Object[]{this, Float.valueOf(f10)});
        }
    }
}
