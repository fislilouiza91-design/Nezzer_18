package com.alibaba.global.verifysdk.base;

import com.aliexpress.module.launcher.biz.util.OPainterGABTaskBroadcastReceiver;
import d61.f;
import uu1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f.a {
    public static void a(String str, m mVar) {
        mVar.tryOnError(new Exception(str));
    }

    public Object run(f.b bVar) {
        return OPainterGABTaskBroadcastReceiver.a((f.e) bVar);
    }
}
