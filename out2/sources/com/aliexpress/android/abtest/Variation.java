package com.aliexpress.android.abtest;

import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public interface Variation extends Parcelable {
    String getName();

    Object getValue(Object obj);

    boolean getValueAsBoolean(boolean z);

    double getValueAsDouble(double d);

    float getValueAsFloat(float f);

    int getValueAsInt(int i);

    long getValueAsLong(long j);

    short getValueAsShort(short s);

    String getValueAsString(String str);
}
