package com.etao.feimagesearch.ui.preview;

import android.app.Activity;
import android.view.View;
import androidx.annotation.Keep;
import com.etao.imagesearch.component.preview.PreviewManager;
import fg1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class PreviewManager2 {
    public static void showPreview(Activity activity, View view, int i12, int i13, PreviewManager.Direction direction, PreviewManager.a aVar) {
        new c(activity, view, i12, i13, direction).execute(new Object[0]);
    }
}
