package com.iap.ac.android.common.container.event;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IContainerListener {
    void onContainerCreated(@NonNull Bundle bundle);

    void onContainerDestroyed(@NonNull Bundle bundle);
}
