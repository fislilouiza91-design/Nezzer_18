package com.taobao.message.opensdk.component.panel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.taobao.message.kit.util.Env;
import com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter;
import com.taobao.message.opensdk.component.panel.adapter.ExpressionIndicatorAdapter;
import com.taobao.message.opensdk.component.panel.adapter.ExpressionPageAdapter;
import com.taobao.message.opensdk.component.panel.model.ExpressionBar;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.view.CirclePageIndicator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionPanel extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "ExpressionPanel";
    private List<ExpressionBar> expressionBarList;
    private ViewPager indicatorPage;
    private ExpressionBarAdapter mBarAdapter;
    private RecyclerView mBarContainer;
    private boolean mEnableBar;
    private boolean mEnableCustom;
    private ExpressionPageAdapter mExpressionAdapter;
    private ExpressionIndicatorAdapter mExpressionIndicatorAdapter;
    private volatile boolean mInitFlag;
    private boolean mLazyInit;
    private ExpressionPageAdapter.OnExpressionItemClickListener mOnExpressionItemClick;
    private OnExpressionPanelActionListener mOnExpressionPanelActionListener;
    private CirclePageIndicator mPageSelect;
    private ViewPager mViewPager;

    public ExpressionPanel(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callExpressionFunction(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-53874970")) {
            iSurgeon.surgeon$dispatch("-53874970", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        OnExpressionPanelActionListener onExpressionPanelActionListener = this.mOnExpressionPanelActionListener;
        if (onExpressionPanelActionListener == null) {
            return;
        }
        onExpressionPanelActionListener.OnExpressionPanelAction(i);
    }

    private void configCustom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1597687464")) {
            iSurgeon.surgeon$dispatch("-1597687464", new Object[]{this});
            return;
        }
        ExpressionPageAdapter expressionPageAdapter = this.mExpressionAdapter;
        if (expressionPageAdapter != null) {
            expressionPageAdapter.notifyDataSetChanged();
        }
    }

    private void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034638971")) {
            iSurgeon.surgeon$dispatch("1034638971", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131559149, (ViewGroup) this, true);
        this.mViewPager = findViewById(2131363310);
        this.indicatorPage = new ViewPager(getContext());
        this.mExpressionIndicatorAdapter = new ExpressionIndicatorAdapter();
        this.mPageSelect = (CirclePageIndicator) findViewById(2131365273);
        float f = Env.getApplication().getResources().getDisplayMetrics().density;
        this.mPageSelect.setBackgroundColor(0);
        this.mPageSelect.setRadius(f * 3.0f);
        this.mPageSelect.setPageColor(-3355444);
        this.mPageSelect.setFillColor(-45056);
        this.mPageSelect.setStrokeWidth(0.0f);
        this.mPageSelect.setFocusable(false);
        this.mPageSelect.setEnabled(false);
        this.mPageSelect.setClickable(true);
        this.mBarContainer = findViewById(2131363308);
        List<ExpressionBar> expressionBars = ExpressionManager.getInstance().getExpressionBars();
        this.expressionBarList = expressionBars;
        if (expressionBars == null || expressionBars.isEmpty()) {
            findViewById(2131363309).setVisibility(8);
        } else {
            findViewById(2131363309).setVisibility(0);
            this.mBarContainer.setHasFixedSize(true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            this.mBarContainer.setLayoutManager(linearLayoutManager);
            ExpressionBarAdapter expressionBarAdapter = new ExpressionBarAdapter(getContext(), this.expressionBarList);
            this.mBarAdapter = expressionBarAdapter;
            this.mBarContainer.setAdapter(expressionBarAdapter);
            this.mBarAdapter.setBarClickListener(new ExpressionBarAdapter.OnExpressionBarClick() { // from class: com.taobao.message.opensdk.component.panel.ExpressionPanel.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.opensdk.component.panel.adapter.ExpressionBarAdapter.OnExpressionBarClick
                public void onClicked(ExpressionBar expressionBar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1595558805")) {
                        iSurgeon2.surgeon$dispatch("1595558805", new Object[]{this, expressionBar});
                        return;
                    }
                    if (expressionBar != null) {
                        int position = expressionBar.getPosition();
                        if (position < ExpressionPanel.this.expressionBarList.size()) {
                            ExpressionPanel.this.mViewPager.setCurrentItem(position, false);
                            ExpressionPanel.this.indicatorPage.setCurrentItem(0);
                            for (int i = 0; i < ExpressionPanel.this.expressionBarList.size(); i++) {
                                if (i == position) {
                                    ((ExpressionBar) ExpressionPanel.this.expressionBarList.get(i)).setSelect(true);
                                } else {
                                    ((ExpressionBar) ExpressionPanel.this.expressionBarList.get(i)).setSelect(false);
                                }
                            }
                        } else {
                            ExpressionPanel.this.callExpressionFunction(1);
                        }
                        ExpressionPanel.this.mBarAdapter.notifyDataSetChanged();
                    }
                }
            });
        }
        findViewById(2131363307).setOnClickListener(new View.OnClickListener() { // from class: com.taobao.message.opensdk.component.panel.ExpressionPanel.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2026475246")) {
                    iSurgeon2.surgeon$dispatch("2026475246", new Object[]{this, view});
                } else if (ExpressionPanel.this.mOnExpressionPanelActionListener != null) {
                    ExpressionPanel.this.mOnExpressionPanelActionListener.OnExpressionPanelDeleteAction();
                }
            }
        });
        configCustom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshCount(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357763532")) {
            iSurgeon.surgeon$dispatch("357763532", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ExpressionIndicatorAdapter expressionIndicatorAdapter = this.mExpressionIndicatorAdapter;
        if (expressionIndicatorAdapter == null || expressionIndicatorAdapter.getCount() == i) {
            return;
        }
        this.mExpressionIndicatorAdapter.setCount(i);
        this.mExpressionIndicatorAdapter.notifyDataSetChanged();
        this.mPageSelect.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBarItemSelected(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535710313")) {
            iSurgeon.surgeon$dispatch("-1535710313", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        for (int i2 = 0; i2 < this.expressionBarList.size(); i2++) {
            if (i2 == i) {
                this.expressionBarList.get(i2).setSelect(true);
            } else {
                this.expressionBarList.get(i2).setSelect(false);
            }
        }
        this.mBarAdapter.notifyDataSetChanged();
    }

    public void enableBar(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972561115")) {
            iSurgeon.surgeon$dispatch("-1972561115", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.mEnableBar = true;
        View viewFindViewById = findViewById(2131363309);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public void enableCustom(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675155075")) {
            iSurgeon.surgeon$dispatch("-1675155075", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.mEnableCustom = z;
            configCustom();
        }
    }

    public void refresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330307868")) {
            iSurgeon.surgeon$dispatch("-1330307868", new Object[]{this});
            return;
        }
        if (this.mInitFlag) {
            ExpressionPageAdapter expressionPageAdapter = this.mExpressionAdapter;
            if (expressionPageAdapter != null) {
                expressionPageAdapter.refreshData();
            }
            ExpressionBarAdapter expressionBarAdapter = this.mBarAdapter;
            if (expressionBarAdapter != null) {
                expressionBarAdapter.notifyDataSetChanged();
            }
        }
    }

    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391562864")) {
            iSurgeon.surgeon$dispatch("1391562864", new Object[]{this});
        } else if (this.mInitFlag) {
            this.mViewPager.setCurrentItem(0);
        }
    }

    public void setAdapter(@NonNull ExpressionPageAdapter expressionPageAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155003228")) {
            iSurgeon.surgeon$dispatch("155003228", new Object[]{this, expressionPageAdapter});
            return;
        }
        this.mExpressionAdapter = expressionPageAdapter;
        expressionPageAdapter.setEnableToolbar(this.mEnableBar);
        this.mExpressionAdapter.setOnExpressionItemClick(this.mOnExpressionItemClick);
        if (this.mViewPager == null) {
            init();
        }
        this.mViewPager.setAdapter(this.mExpressionAdapter);
        this.mViewPager.setOnPageChangeListener(new ViewPager.h() { // from class: com.taobao.message.opensdk.component.panel.ExpressionPanel.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onPageScrollStateChanged(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1770917605")) {
                    iSurgeon2.surgeon$dispatch("1770917605", new Object[]{this, Integer.valueOf(i)});
                }
            }

            public void onPageScrolled(int i, float f, int i2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "742412420")) {
                    iSurgeon2.surgeon$dispatch("742412420", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
                }
            }

            public void onPageSelected(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-786212752")) {
                    iSurgeon2.surgeon$dispatch("-786212752", new Object[]{this, Integer.valueOf(i)});
                    return;
                }
                if (ExpressionPanel.this.mExpressionAdapter != null) {
                    int iCalBarPosition = ExpressionPanel.this.mExpressionAdapter.calBarPosition(i);
                    if (ExpressionPanel.this.mExpressionAdapter.getData() == null || ExpressionPanel.this.mExpressionAdapter.getData().size() <= iCalBarPosition) {
                        return;
                    }
                    ExpressionPanel expressionPanel = ExpressionPanel.this;
                    expressionPanel.refreshCount(expressionPanel.mExpressionAdapter.getData().size());
                    ExpressionPanel.this.mBarContainer.scrollToPosition(iCalBarPosition);
                    ExpressionPanel.this.indicatorPage.setCurrentItem(i);
                    ExpressionPanel.this.setBarItemSelected(i);
                }
            }
        });
        ExpressionPageAdapter expressionPageAdapter2 = this.mExpressionAdapter;
        if (expressionPageAdapter2 != null && expressionPageAdapter2.getData() != null && !this.mExpressionAdapter.getData().isEmpty()) {
            this.mExpressionIndicatorAdapter.setCount(this.mExpressionAdapter.getData().size());
        }
        this.indicatorPage.setAdapter(this.mExpressionIndicatorAdapter);
        this.mPageSelect.setViewPager(this.indicatorPage);
        this.mBarContainer.scrollToPosition(0);
        this.mInitFlag = true;
    }

    public void setOnExpressionItemClick(ExpressionPageAdapter.OnExpressionItemClickListener onExpressionItemClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247077825")) {
            iSurgeon.surgeon$dispatch("-247077825", new Object[]{this, onExpressionItemClickListener});
            return;
        }
        this.mOnExpressionItemClick = onExpressionItemClickListener;
        ExpressionPageAdapter expressionPageAdapter = this.mExpressionAdapter;
        if (expressionPageAdapter != null) {
            expressionPageAdapter.setOnExpressionItemClick(onExpressionItemClickListener);
        }
    }

    public void setOnExpressionPanelActionListener(OnExpressionPanelActionListener onExpressionPanelActionListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609646619")) {
            iSurgeon.surgeon$dispatch("-1609646619", new Object[]{this, onExpressionPanelActionListener});
        } else {
            this.mOnExpressionPanelActionListener = onExpressionPanelActionListener;
        }
    }

    public ExpressionPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEnableBar = true;
        this.mEnableCustom = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.D0);
        if (typedArrayObtainStyledAttributes.length() != 0) {
            this.mLazyInit = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mLazyInit) {
            return;
        }
        init();
    }
}
