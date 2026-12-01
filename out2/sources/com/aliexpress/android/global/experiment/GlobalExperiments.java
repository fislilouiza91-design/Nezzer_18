package com.aliexpress.android.global.experiment;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public class GlobalExperiments implements Serializable {
    public List<Experiment> global_exps;

    @Keep
    public static class Experiment implements Serializable {
        public String component;
        public String module;
    }
}
