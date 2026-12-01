package com.taobao.message.opensdk.component.panel.adapter;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.message.opensdk.util.UiUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtendPageAdapter extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int EXTEND_TOOL_PAGE_SIZE = 8;
    public static final String TAG = "ExtendPageAdapter";
    private String mAccountId;
    private ExtendIconAdapter mAdapter;
    private Context mContext;
    private String mConversationCodeId;
    private int mCount;
    private List<ExtendVO> mData;
    private final int mHeight;
    private OnExtendToolselectedListener mListener;
    private Map<Object, Integer> changedMap = new HashMap();
    private final int mWidth = DisplayUtil.getScreenWidth();

    public interface OnExtendToolselectedListener {
        void onExtendToolsSelected(int i, ExtendVO extendVO);
    }

    public ExtendPageAdapter(@NonNull Context context, @NonNull List<ExtendVO> list, @Nullable String str, @Nullable String str2, OnExtendToolselectedListener onExtendToolselectedListener) {
        this.mCount = 0;
        this.mData = new ArrayList();
        this.mContext = context;
        this.mAccountId = str;
        this.mConversationCodeId = str2;
        this.mData = list;
        this.mListener = onExtendToolselectedListener;
        this.mCount = (int) Math.ceil(((double) list.size()) / 8.0d);
        this.mHeight = (int) (UiUtils.getKeyBoardHeight() - this.mContext.getResources().getDimension(2131165648));
    }

    private int calGridBetween(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1432671366")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1432671366", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue();
        }
        int i4 = (i3 - (i * i2)) / (i2 + 1);
        if (i4 < 0) {
            return 0;
        }
        return i4;
    }

    private int calculateItemWidth(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1922562198")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1922562198", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        int i3 = (this.mWidth - ((i2 * 3) + (i * 2))) / 4;
        return i3 <= 0 ? DisplayUtil.dip2px(76.0f) : i3;
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925984563")) {
            iSurgeon.surgeon$dispatch("925984563", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
        } else {
            viewGroup.removeView((View) obj);
        }
    }

    public int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1170067850") ? ((Integer) iSurgeon.surgeon$dispatch("1170067850", new Object[]{this})).intValue() : this.mCount;
    }

    @NonNull
    public List<ExtendVO> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1121327917") ? (List) iSurgeon.surgeon$dispatch("1121327917", new Object[]{this}) : this.mData;
    }

    public int getItemPosition(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774679625")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-774679625", new Object[]{this, obj})).intValue();
        }
        Integer num = this.changedMap.get(obj);
        if (num != null) {
            return num.intValue();
        }
        return -2;
    }

    public Object instantiateItem(ViewGroup viewGroup, final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617182837")) {
            return iSurgeon.surgeon$dispatch("-617182837", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        MessageLog.d(TAG, "instantiateItem " + i);
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int iDip2px = DisplayUtil.dip2px(16.0f);
        final GridView gridView = new GridView(this.mContext);
        gridView.setNumColumns(4);
        gridView.setVerticalScrollBarEnabled(false);
        int iDip2px2 = DisplayUtil.dip2px(8.0f);
        int iDip2px3 = DisplayUtil.dip2px(8.0f);
        gridView.setVerticalSpacing(iDip2px2);
        gridView.setHorizontalSpacing(iDip2px3);
        gridView.setSelector(2131231894);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (DisplayUtil.dip2px(85.0f) * 2) + iDip2px2);
        layoutParams.setMargins(iDip2px, iDip2px, iDip2px, iDip2px);
        int iCalculateItemWidth = calculateItemWidth(iDip2px, iDip2px3);
        gridView.setLayoutParams(layoutParams);
        gridView.setOnTouchListener(new View.OnTouchListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExtendPageAdapter.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2082753636")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("2082753636", new Object[]{this, view, motionEvent})).booleanValue();
                }
                return motionEvent.getAction() == 2;
            }
        });
        if (gridView.getAdapter() == null) {
            int i2 = i * 8;
            int size = (i + 1) * 8;
            if (i == getCount() - 1) {
                size = this.mData.size();
            }
            ExtendIconAdapter extendIconAdapter = this.mAdapter;
            if (extendIconAdapter != null) {
                extendIconAdapter.setData(this.mData.subList(i2, size));
                this.mAdapter.setPerItemWidth(iCalculateItemWidth);
                this.mAdapter.setContext(this.mContext);
            } else {
                InnerExtendIconAdapter innerExtendIconAdapter = new InnerExtendIconAdapter(this.mData.subList(i2, size), this.mContext, this.mAccountId, this.mConversationCodeId);
                this.mAdapter = innerExtendIconAdapter;
                innerExtendIconAdapter.setPerItemWidth(iCalculateItemWidth);
            }
            gridView.setAdapter((ListAdapter) this.mAdapter);
            gridView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExtendPageAdapter.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.widget.AdapterView.OnItemLongClickListener
                public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i3, long j) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1923386141")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-1923386141", new Object[]{this, adapterView, view, Integer.valueOf(i3), Long.valueOf(j)})).booleanValue();
                    }
                    if (Env.isDebug()) {
                        MessageLog.d(ExtendPageAdapter.TAG, "onItemLongClick");
                    }
                    return false;
                }
            });
            gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.taobao.message.opensdk.component.panel.adapter.ExtendPageAdapter.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-845605478")) {
                        iSurgeon2.surgeon$dispatch("-845605478", new Object[]{this, adapterView, view, Integer.valueOf(i3), Long.valueOf(j)});
                        return;
                    }
                    ExtendVO extendVO = (ExtendVO) gridView.getAdapter().getItem(i3);
                    if (ExtendPageAdapter.this.mListener != null) {
                        ExtendPageAdapter.this.mListener.onExtendToolsSelected((i * 8) + i3, extendVO);
                    }
                }
            });
        }
        frameLayout.addView(gridView);
        viewGroup.addView(frameLayout);
        this.changedMap.put(frameLayout, -1);
        return frameLayout;
    }

    public boolean isViewFromObject(View view, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1064508038")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1064508038", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }

    public void notifyChildDatasetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428492043")) {
            iSurgeon.surgeon$dispatch("428492043", new Object[]{this});
            return;
        }
        ExtendIconAdapter extendIconAdapter = this.mAdapter;
        if (extendIconAdapter != null) {
            extendIconAdapter.notifyDataSetChanged();
        }
    }

    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069683701")) {
            iSurgeon.surgeon$dispatch("-2069683701", new Object[]{this});
        } else {
            this.changedMap.clear();
            super.notifyDataSetChanged();
        }
    }

    public void setAdapter(ExtendIconAdapter extendIconAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307023691")) {
            iSurgeon.surgeon$dispatch("307023691", new Object[]{this, extendIconAdapter});
        } else if (extendIconAdapter != null) {
            this.mAdapter = extendIconAdapter;
        }
    }

    public void setData(List<ExtendVO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148325951")) {
            iSurgeon.surgeon$dispatch("148325951", new Object[]{this, list});
        } else {
            this.mData = list;
            this.mCount = (int) Math.ceil(((double) list.size()) / 8.0d);
        }
    }

    public static abstract class ExtendIconAdapter extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        protected final String accountId;
        protected final String conversationId;
        public Context mContext;
        public List<ExtendVO> mIconInfoList;
        protected int mPerItemWidth;

        public ExtendIconAdapter(String str, String str2) {
            this.accountId = str;
            this.conversationId = str2;
        }

        public void setContext(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "190006973")) {
                iSurgeon.surgeon$dispatch("190006973", new Object[]{this, context});
            } else {
                this.mContext = context;
            }
        }

        public void setData(List<ExtendVO> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1514009961")) {
                iSurgeon.surgeon$dispatch("-1514009961", new Object[]{this, list});
            } else {
                this.mIconInfoList = list;
            }
        }

        public void setPerItemWidth(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1935328951")) {
                iSurgeon.surgeon$dispatch("-1935328951", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.mPerItemWidth = i;
            }
        }

        public ExtendIconAdapter(List<ExtendVO> list, Context context, String str, String str2) {
            this.mContext = context;
            this.mIconInfoList = list;
            this.accountId = str;
            this.conversationId = str2;
        }
    }
}
