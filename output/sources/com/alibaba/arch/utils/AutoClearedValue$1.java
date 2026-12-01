package com.alibaba.arch.utils;

import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.w;
import com.uc.webview.export.media.MessageID;
import ki.a;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/alibaba/arch/utils/AutoClearedValue$1", "Landroidx/lifecycle/w;", "Lkotlin/l;", MessageID.onDestroy, "()V", "arch-utils-library_release"}, k = 1, mv = {1, 4, 0})
public final class AutoClearedValue$1 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f11474a;

    public AutoClearedValue$1(a aVar) {
        this.f11474a = aVar;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.f11474a.f57755a = null;
    }
}
