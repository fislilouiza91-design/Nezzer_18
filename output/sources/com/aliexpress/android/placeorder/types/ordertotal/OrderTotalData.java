package com.aliexpress.android.placeorder.types.ordertotal;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class OrderTotalData implements Serializable {
    public static final String DEFAULT_PAY_BUTTON_COLOR = "#F00633";

    @Nullable
    public DialogData dialog;

    @Nullable
    public String payAvailable;

    @Nullable
    public String payButtonColor;

    @Nullable
    public String payText;

    @Nullable
    public String placeOrderText;

    @Nullable
    public List<PriceItem> priceList;

    @Nullable
    public PriceReminder priceReminder;

    @Nullable
    public String refreshSource;

    @Nullable
    public UtParams utParams;

    public static class PriceReminder implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final long DEFAULT_DURATION_MS = 3000;

        @Nullable
        public Long keepDuration;

        @Nullable
        public String reminder;

        public boolean isDisplayable() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "395358585")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("395358585", new Object[]{this})).booleanValue();
            }
            String str = this.reminder;
            return (str == null || str.isEmpty()) ? false : true;
        }

        public long resolveDurationMs() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1706682389")) {
                return ((Long) iSurgeon.surgeon$dispatch("1706682389", new Object[]{this})).longValue();
            }
            Long l12 = this.keepDuration;
            return (l12 == null || l12.longValue() <= 0) ? DEFAULT_DURATION_MS : this.keepDuration.longValue();
        }
    }
}
