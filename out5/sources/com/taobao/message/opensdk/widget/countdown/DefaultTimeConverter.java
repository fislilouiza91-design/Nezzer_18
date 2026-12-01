package com.taobao.message.opensdk.widget.countdown;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultTimeConverter extends CountDownView.TimeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long DAY_SCALE = 86400000;
    private static final long HOUR_SCALE = 3600000;
    private static final long MILLI_SCALE = 1;
    private static final long MINUTE_SCALE = 60000;
    private static final long SECOND_SCALE = 1000;

    public DefaultTimeConverter(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.taobao.message.opensdk.widget.countdown.CountDownView.TimeConverter
    public CharSequence converter(long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720932131")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-720932131", new Object[]{this, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        long j2 = j / 86400000;
        long j3 = j % 86400000;
        long j4 = j3 / 3600000;
        long j5 = j3 % 3600000;
        return String.format(Locale.getDefault(), this.timeFormat, Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j5 / 60000), Long.valueOf((j5 % 60000) / SECOND_SCALE));
    }
}
