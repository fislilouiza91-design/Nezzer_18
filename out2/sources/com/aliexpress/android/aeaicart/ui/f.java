package com.aliexpress.android.aeaicart.ui;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.adc.adapter.inject.RaxPreInjectServiceImpl;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import java.util.HashMap;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                CartPageFragment.G2((IAncItemModel) obj2, (CartPageFragment) obj);
                break;
            case 1:
                aj1.j.e((String) obj2, (HashMap) obj);
                break;
            case 2:
                rp.j.a.a((RaxPreInjectServiceImpl.a) obj2, (rp.j) obj);
                break;
            default:
                Context context = (Context) obj2;
                String str = (String) obj;
                if (!dh1.a.b(ug1.a.class)) {
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                        String strL = kotlin.jvm.internal.i.l("pingForOnDevice", str);
                        if (sharedPreferences.getLong(strL, 0L) == 0) {
                            RemoteServiceWrapper remoteServiceWrapper = RemoteServiceWrapper.a;
                            if (!dh1.a.b(RemoteServiceWrapper.class)) {
                                try {
                                    RemoteServiceWrapper.a.b(RemoteServiceWrapper.EventType.MOBILE_APP_INSTALL, str, EmptyList.INSTANCE);
                                } catch (Throwable th) {
                                    dh1.a.a(RemoteServiceWrapper.class, th);
                                }
                            }
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putLong(strL, System.currentTimeMillis());
                            editorEdit.apply();
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(ug1.a.class, th2);
                    }
                    break;
                }
                break;
        }
    }
}
