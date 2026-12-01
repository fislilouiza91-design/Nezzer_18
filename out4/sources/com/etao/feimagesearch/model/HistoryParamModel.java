package com.etao.feimagesearch.model;

import am1.d;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HistoryParamModel extends UniversalParamModel {
    public static Class sActivityClass;
    public static String sActivityUrl;

    private HistoryParamModel() {
    }

    @NonNull
    public static HistoryParamModel parseFromIntent(Intent intent) {
        Uri data;
        HistoryParamModel historyParamModel = new HistoryParamModel();
        if (intent == null || (data = intent.getData()) == null) {
            return historyParamModel;
        }
        historyParamModel.parseUniversalPrams(data);
        return historyParamModel;
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public Intent onCreateBaseIntent() {
        return new Intent(d.b.a(), (Class<?>) sActivityClass);
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public Uri onCreateBaseUri() {
        return Uri.parse(sActivityUrl);
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public void onInsertParams(Uri.Builder builder) {
    }

    public HistoryParamModel(UniversalParamModel universalParamModel) {
        super(universalParamModel);
    }
}
