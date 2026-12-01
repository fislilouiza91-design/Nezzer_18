package com.google.android.play.core.splitinstall;

import android.content.IntentSender;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface b {
    @NonNull
    xi1.g<Void> a(int i);

    boolean b(@NonNull d dVar, @NonNull FeatureLoadingActivity featureLoadingActivity, int i) throws IntentSender.SendIntentException;

    @NonNull
    xi1.g<List<d>> c();

    xi1.g<Integer> d(@NonNull c cVar);

    @NonNull
    Set<String> e();

    void f(@NonNull e eVar);

    @NonNull
    Set<String> g();
}
