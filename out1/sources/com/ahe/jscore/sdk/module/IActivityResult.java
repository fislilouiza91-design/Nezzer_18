package com.ahe.jscore.sdk.module;

import android.content.Intent;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/ahe/jscore/sdk/module/IActivityResult;", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "requestCode", "resultCode", "Landroid/content/Intent;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "onActivityResult", "(IILandroid/content/Intent;)V", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IActivityResult {
    void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);
}
