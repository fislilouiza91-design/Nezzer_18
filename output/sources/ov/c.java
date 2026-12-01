package ov;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.android.aeflash.utils.e;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f65169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f65170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f65171e;

    static {
        e eVar = e.f17641a;
        Class<?> cls = null;
        try {
            cls = Class.forName("android.app.ActivityThread$ActivityClientRecord");
            Field declaredField = cls.getDeclaredField(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            f65171e = declaredField;
            declaredField.setAccessible(true);
        } catch (ClassNotFoundException | NoSuchFieldException e12) {
            eVar.a("SafeMode", "onActivityClientRecordField", e12.getMessage());
        }
        if (cls != null) {
            try {
                Field declaredField2 = cls.getDeclaredField("referrer");
                f65169c = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e13) {
                eVar.a("SafeMode", "onReferrerField", e13.getMessage());
            }
            try {
                Field declaredField3 = cls.getDeclaredField("activityInfo");
                f65170d = declaredField3;
                declaredField3.setAccessible(true);
            } catch (NoSuchFieldException e14) {
                eVar.a("SafeMode", " onActivityInfoField", e14.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    @Override // ov.a
    public final StartupContext b(Message message) {
        Intent intent;
        String str;
        String str2;
        String str3;
        e eVar = e.f17641a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959046184")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("959046184", new Object[]{this, message});
        }
        if (message.what != 100) {
            return super.b(message);
        }
        String str4 = null;
        Field field = f65171e;
        if (field == null) {
            return null;
        }
        try {
            intent = (Intent) field.get(message.obj);
        } catch (IllegalAccessException e12) {
            eVar.a("SafeMode", " onIntentField", e12.getMessage());
            intent = null;
        }
        Field field2 = f65169c;
        if (field2 != null) {
            try {
                str = (String) field2.get(message.obj);
            } catch (IllegalAccessException e13) {
                eVar.a("SafeMode", " onReferrerString", e13.getMessage());
                str = null;
            }
        } else {
            str = null;
        }
        Field field3 = f65170d;
        if (field3 != null) {
            try {
                ActivityInfo activityInfo = (ActivityInfo) field3.get(message.obj);
                if (activityInfo != null) {
                    str2 = activityInfo.packageName;
                    try {
                        str4 = activityInfo.processName;
                    } catch (IllegalAccessException e14) {
                        e = e14;
                        eVar.a("SafeMode", " onActivityInfoString", e.getMessage());
                    }
                    str3 = str4;
                    str4 = str2;
                } else {
                    str3 = null;
                }
            } catch (IllegalAccessException e15) {
                e = e15;
                str2 = null;
            }
        } else {
            str3 = null;
        }
        return new StartupContext(str4, str3, str, intent);
    }
}
