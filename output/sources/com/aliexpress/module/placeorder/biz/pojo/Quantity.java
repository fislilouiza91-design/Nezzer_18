package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Quantity implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String limitTip;

    @Nullable
    private Integer max;

    @Nullable
    private String maxLimitTip;

    @Nullable
    private String maxLimitToastTip;

    @Nullable
    private Integer min;
    private boolean editable = true;
    private boolean disableDelete = true;
    private int step = 1;
    private int origin = 1;
    private int current = 1;

    public int getCurrent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "68627790") ? ((Integer) iSurgeon.surgeon$dispatch("68627790", new Object[]{this})).intValue() : this.current;
    }

    @Nullable
    public String getLimitTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "900500714") ? (String) iSurgeon.surgeon$dispatch("900500714", new Object[]{this}) : this.limitTip;
    }

    @Nullable
    public Integer getMax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1476326345") ? (Integer) iSurgeon.surgeon$dispatch("-1476326345", new Object[]{this}) : this.max;
    }

    @Nullable
    public String getMaxLimitTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-19065968") ? (String) iSurgeon.surgeon$dispatch("-19065968", new Object[]{this}) : this.maxLimitTip;
    }

    @Nullable
    public String getMaxLimitToastTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2099346005") ? (String) iSurgeon.surgeon$dispatch("2099346005", new Object[]{this}) : this.maxLimitToastTip;
    }

    @Nullable
    public Integer getMin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1202418679") ? (Integer) iSurgeon.surgeon$dispatch("-1202418679", new Object[]{this}) : this.min;
    }

    public int getOrigin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946350243") ? ((Integer) iSurgeon.surgeon$dispatch("946350243", new Object[]{this})).intValue() : this.origin;
    }

    public int getStep() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151138685") ? ((Integer) iSurgeon.surgeon$dispatch("1151138685", new Object[]{this})).intValue() : this.step;
    }

    public boolean isDisableDelete() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1481844537") ? ((Boolean) iSurgeon.surgeon$dispatch("-1481844537", new Object[]{this})).booleanValue() : this.disableDelete;
    }

    public boolean isEditable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-934234860") ? ((Boolean) iSurgeon.surgeon$dispatch("-934234860", new Object[]{this})).booleanValue() : this.editable;
    }

    public void setCurrent(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355755132")) {
            iSurgeon.surgeon$dispatch("355755132", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.current = i12;
        }
    }

    public void setDisableDelete(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963289799")) {
            iSurgeon.surgeon$dispatch("1963289799", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.disableDelete = z12;
        }
    }

    public void setEditable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718702510")) {
            iSurgeon.surgeon$dispatch("718702510", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.editable = z12;
        }
    }

    public void setLimitTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031576780")) {
            iSurgeon.surgeon$dispatch("-2031576780", new Object[]{this, str});
        } else {
            this.limitTip = str;
        }
    }

    public void setMax(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482041307")) {
            iSurgeon.surgeon$dispatch("1482041307", new Object[]{this, num});
        } else {
            this.max = num;
        }
    }

    public void setMaxLimitTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403971046")) {
            iSurgeon.surgeon$dispatch("1403971046", new Object[]{this, str});
        } else {
            this.maxLimitTip = str;
        }
    }

    public void setMaxLimitToastTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516578007")) {
            iSurgeon.surgeon$dispatch("-516578007", new Object[]{this, str});
        } else {
            this.maxLimitToastTip = str;
        }
    }

    public void setMin(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383244361")) {
            iSurgeon.surgeon$dispatch("1383244361", new Object[]{this, num});
        } else {
            this.min = num;
        }
    }

    public void setOrigin(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46247519")) {
            iSurgeon.surgeon$dispatch("46247519", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.origin = i12;
        }
    }

    public void setStep(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237010885")) {
            iSurgeon.surgeon$dispatch("1237010885", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.step = i12;
        }
    }
}
