package com.taobao.message.opensdk.helper;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.listener.OnPageBackListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageBackDispatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<Integer, OnPageBackListener> mBackHandlerMap = new HashMap();

    public void add(int i, OnPageBackListener onPageBackListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711145433")) {
            iSurgeon.surgeon$dispatch("711145433", new Object[]{this, Integer.valueOf(i), onPageBackListener});
        } else {
            this.mBackHandlerMap.put(Integer.valueOf(i), onPageBackListener);
        }
    }

    public boolean dispatch(int i, int i2, Intent intent) {
        OnPageBackListener onPageBackListener;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138845062")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2138845062", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent})).booleanValue();
        }
        if (!this.mBackHandlerMap.containsKey(Integer.valueOf(i)) || (onPageBackListener = this.mBackHandlerMap.get(Integer.valueOf(i))) == null) {
            return false;
        }
        onPageBackListener.onBack(i, i2, intent);
        return true;
    }

    public void remove(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585105032")) {
            iSurgeon.surgeon$dispatch("1585105032", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mBackHandlerMap.remove(Integer.valueOf(i));
        }
    }

    public void removeAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677449170")) {
            iSurgeon.surgeon$dispatch("-677449170", new Object[]{this});
        } else {
            this.mBackHandlerMap.clear();
        }
    }
}
