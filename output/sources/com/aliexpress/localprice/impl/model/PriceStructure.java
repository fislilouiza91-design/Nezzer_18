package com.aliexpress.localprice.impl.model;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PriceStructure {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String currencyCode = "";
    public String currencySymbol = "";
    public String currencySymbolPosition = "";
    public String decimalPointChar = "";
    public String shipToCountry = "";
    public boolean showDecimal = true;
    public String thousandsChar = "";
    public boolean currencySymbolAndPriceAddBlank = false;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282720028")) {
            return (String) iSurgeon.surgeon$dispatch("-1282720028", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PriceStructure{currencyCode='");
        sb2.append(this.currencyCode);
        sb2.append("', currencySymbol='");
        sb2.append(this.currencySymbol);
        sb2.append("', currencySymbolPosition='");
        sb2.append(this.currencySymbolPosition);
        sb2.append("', decimalPointChar='");
        sb2.append(this.decimalPointChar);
        sb2.append("', shipToCountry='");
        sb2.append(this.shipToCountry);
        sb2.append("', showDecimal=");
        sb2.append(this.showDecimal);
        sb2.append(", thousandsChar='");
        sb2.append(this.thousandsChar);
        sb2.append("', currencySymbolAndPriceAddBlank=");
        return c.c(sb2, this.currencySymbolAndPriceAddBlank, '}');
    }
}
