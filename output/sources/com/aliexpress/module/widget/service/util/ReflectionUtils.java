package com.aliexpress.module.widget.service.util;

import aj1.j;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import e51.d;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ReflectionUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void initializeAEWidgetManager(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215778093")) {
            iSurgeon.surgeon$dispatch("215778093", new Object[]{context});
            return;
        }
        try {
            Class<?> cls = Class.forName("com.aliexpress.module.widget.b");
            cls.getMethod("initialize", Context.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), context);
            d.a("ReflectionUtils", "initializeAEWidgetManager");
        } catch (Exception e12) {
            HashMap map = new HashMap();
            map.put("errorMsg", e12.getMessage());
            j.f(WidgetTrackConstant.PAGE_NAME, "InitializeAEWidgetManager_Error", map);
        }
    }
}
