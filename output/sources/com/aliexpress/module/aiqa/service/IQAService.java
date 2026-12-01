package com.aliexpress.module.aiqa.service;

import android.content.Context;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.aliexpress.module.aiqa.service.interfaces.IQAWattingAdapter;
import com.aliexpress.service.task.task.async.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IQAService extends c {
    public abstract IQAWattingAdapter getNewQAWattingAdapter(Context context);

    public abstract void getQAProductQuestion(a aVar, String str, String str2, String str3, b bVar);
}
