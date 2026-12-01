package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.panel.model.ExpressionBar;
import com.taobao.message.opensdk.expression.ExpressionManager;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import com.taobao.message.opensdk.util.UiUtils;
import com.taobao.message.opensdk.view.ExpressionItemDecoration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionPageAdapter extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int INLINE_PAGE_NUM = 1;
    public static final String TAG = "ExpressionPageAdapter";
    private Context mContext;
    private int mCount;
    private List<ExpressionTab> mData;
    private int mHeight;
    private int mHeightPadding;
    private OnExpressionItemClickListener mOnExpressionItemClick;

    public interface OnExpressionItemClickListener {
        void onExpressionItemClick(ExpressionInfo expressionInfo, int i, boolean z);
    }

    public ExpressionPageAdapter(@NonNull Context context) {
        this(context, null);
    }

    private List<ExpressionInfo> getExpressionInfosByTab(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860238041")) {
            return (List) iSurgeon.surgeon$dispatch("860238041", new Object[]{this, Integer.valueOf(i)});
        }
        List<ExpressionTab> expressionTabs = ExpressionManager.getInstance().getExpressionTabs();
        if (expressionTabs != null) {
            return expressionTabs.get(i).getList();
        }
        return null;
    }

    public int calBarPosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1650334230") ? ((Integer) iSurgeon.surgeon$dispatch("1650334230", new Object[]{this, Integer.valueOf(i)})).intValue() : i;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832594225")) {
            iSurgeon.surgeon$dispatch("1832594225", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
        } else {
            viewGroup.removeView((View) obj);
        }
    }

    public int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-296959480") ? ((Integer) iSurgeon.surgeon$dispatch("-296959480", new Object[]{this})).intValue() : this.mCount;
    }

    public List<ExpressionTab> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-931178709") ? (List) iSurgeon.surgeon$dispatch("-931178709", new Object[]{this}) : this.mData;
    }

    public Object instantiateItem(ViewGroup viewGroup, final int i) {
        int i2;
        final boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436900557")) {
            return iSurgeon.surgeon$dispatch("1436900557", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        MessageLog.d(TAG, "instantiateItem " + i);
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RecyclerView recyclerView = new RecyclerView(this.mContext);
        List<ExpressionBar> expressionBars = ExpressionManager.getInstance().getExpressionBars();
        if (expressionBars == null || expressionBars.get(i).getType() != 0) {
            i2 = 5;
            z = false;
        } else {
            i2 = 7;
            z = true;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, i2, 1, false);
        recyclerView.setVerticalScrollBarEnabled(true);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(new ExpressionItemDecoration(this.mContext.getResources().getDimensionPixelOffset(2131165650), this.mContext.getResources().getDimensionPixelOffset(2131165651), i2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (this.mHeightPadding * 4) + ((int) (((double) (ExpressionSimpleAdapter.calCellSize(2, 5, this.mHeight, this.mHeightPadding) * 2)) * 1.5d)));
        layoutParams.gravity = 16;
        frameLayout.setLayoutParams(layoutParams);
        if (recyclerView.getAdapter() == null) {
            final List<ExpressionInfo> expressionInfosByTab = getExpressionInfosByTab(i);
            ExpressionSimpleAdapter emojiPageAdapter = z ? new EmojiPageAdapter(this.mContext, expressionInfosByTab) : new ExpressionSimpleAdapter(this.mContext, expressionInfosByTab);
            recyclerView.setAdapter(emojiPageAdapter);
            emojiPageAdapter.setClickedListener(new ExpressionSimpleAdapter.ImageItemClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExpressionPageAdapter.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.opensdk.component.panel.adapter.ExpressionSimpleAdapter.ImageItemClickListener
                public void onClicked(int i3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1895397154")) {
                        iSurgeon2.surgeon$dispatch("1895397154", new Object[]{this, Integer.valueOf(i3)});
                    } else {
                        if (ExpressionPageAdapter.this.mOnExpressionItemClick == null) {
                            return;
                        }
                        ExpressionPageAdapter.this.mOnExpressionItemClick.onExpressionItemClick((ExpressionInfo) expressionInfosByTab.get(i3), i, z);
                    }
                }
            });
        }
        frameLayout.addView(recyclerView);
        viewGroup.addView(frameLayout);
        return frameLayout;
    }

    public boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73116092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("73116092", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }

    public void refreshData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "751583479")) {
            iSurgeon.surgeon$dispatch("751583479", new Object[]{this});
        } else {
            this.mCount = this.mData.size();
            notifyDataSetChanged();
        }
    }

    public void setData(List<ExpressionTab> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945129985")) {
            iSurgeon.surgeon$dispatch("945129985", new Object[]{this, list});
        } else {
            this.mData = list;
        }
    }

    public void setEnableToolbar(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614939580")) {
            iSurgeon.surgeon$dispatch("1614939580", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            this.mHeight = (int) ((UiUtils.getKeyBoardHeight() - this.mContext.getResources().getDimension(2131165648)) - this.mContext.getResources().getDimension(2131165649));
        } else {
            this.mHeight = (int) (UiUtils.getKeyBoardHeight() - this.mContext.getResources().getDimension(2131165648));
        }
    }

    public void setItemPadding(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531238705")) {
            iSurgeon.surgeon$dispatch("1531238705", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mHeightPadding = i;
        }
    }

    public void setOnExpressionItemClick(OnExpressionItemClickListener onExpressionItemClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2044858174")) {
            iSurgeon.surgeon$dispatch("-2044858174", new Object[]{this, onExpressionItemClickListener});
        } else {
            this.mOnExpressionItemClick = onExpressionItemClickListener;
        }
    }

    public ExpressionPageAdapter(@NonNull Context context, @NonNull List<ExpressionTab> list) {
        this.mCount = 0;
        new ArrayList();
        this.mHeightPadding = 0;
        this.mContext = context;
        this.mData = list;
        this.mCount = list.size();
        this.mHeight = (int) ((UiUtils.getKeyBoardHeight() - this.mContext.getResources().getDimension(2131165648)) - this.mContext.getResources().getDimension(2131165649));
    }
}
