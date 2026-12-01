package com.aliexpress.common.api.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CurrencyListResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VERSION = 3;
    public ArrayList<CurrencyDataDTO> payCurrencyList;
    public ArrayList<CurrencyDataDTO> previewCurrencyList;
    public String recommendCurrency;

    public ArrayList<CurrencyDataDTO> getPayCurrencyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "609545999") ? (ArrayList) iSurgeon.surgeon$dispatch("609545999", new Object[]{this}) : this.payCurrencyList;
    }

    public ArrayList<CurrencyDataDTO> getPreviewCurrencyList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415220113") ? (ArrayList) iSurgeon.surgeon$dispatch("-1415220113", new Object[]{this}) : this.previewCurrencyList;
    }
}
