package com.aliexpress.module.feedback.service.pojo;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductEvaluationItemFromTaobao implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String buyerCountry;
    public String buyerDisplayName;
    public long evaluationId;
    public String feedback;
    public long itemId;

    @Nullable
    public String skuDisplayInfo;
    public String translatedFeedback;

    @Nullable
    public String translatedSkuDisplayInfo;
    public long validDateTime;
    public ArrayList<String> thumbnails = new ArrayList<>();
    public ArrayList<String> images = new ArrayList<>();
    public boolean isTranslated = true;

    public String getFormatValidDateTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1864617377") ? (String) iSurgeon.surgeon$dispatch("1864617377", new Object[]{this}) : new SimpleDateFormat("dd MMM yyyy", Locale.US).format(Long.valueOf(this.validDateTime));
    }
}
