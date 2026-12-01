package com.etao.feimagesearch.config;

import androidx.annotation.Keep;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class FaceConfig {
    public String url;
    public boolean open = false;
    public float confidence = BitmapDescriptorFactory.HUE_RED;
    public float eyedistance = BitmapDescriptorFactory.HUE_RED;
}
