package com.aliexpress.android.abtest;

import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public interface Variation extends Parcelable {
    String getName();

    Object getValue(Object obj);

    boolean getValueAsBoolean(boolean z12);

    double getValueAsDouble(double d12);

    float getValueAsFloat(float f12);

    int getValueAsInt(int i12);

    long getValueAsLong(long j12);

    short getValueAsShort(short s12);

    String getValueAsString(String str);
}
