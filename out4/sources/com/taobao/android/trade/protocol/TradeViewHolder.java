package com.taobao.android.trade.protocol;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TradeViewHolder<T, E> {
    boolean bindData(T t);

    View makeView(E e);
}
