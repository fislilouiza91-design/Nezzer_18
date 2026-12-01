package ov;

import android.app.servertransaction.ClientTransaction;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.android.aeflash.utils.e;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Field c;
    public static final Field d;
    public static final Field e;
    public static final Field f;

    static {
        Class<?> cls;
        e eVar = e.a;
        try {
            Field declaredField = ClientTransaction.class.getDeclaredField("mActivityCallbacks");
            c = declaredField;
            declaredField.setAccessible(true);
            cls = Class.forName("android.app.servertransaction.LaunchActivityItem");
            Field declaredField2 = cls.getDeclaredField("mIntent");
            d = declaredField2;
            declaredField2.setAccessible(true);
        } catch (ClassNotFoundException | NoSuchFieldException e2) {
            eVar.a("SafeMode", " on Startup Manager", e2.getMessage());
            cls = null;
        }
        if (cls != null) {
            try {
                Field declaredField3 = cls.getDeclaredField("mReferrer");
                f = declaredField3;
                declaredField3.setAccessible(true);
            } catch (NoSuchFieldException e3) {
                eVar.a("SafeMode", "onReferrerField", e3.getMessage());
            }
            try {
                Field declaredField4 = cls.getDeclaredField("mInfo");
                e = declaredField4;
                declaredField4.setAccessible(true);
            } catch (NoSuchFieldException e4) {
                eVar.a("SafeMode", "onActivityInfoField", e4.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    @Override // ov.a
    public final StartupContext b(Message message) {
        Field field;
        String str;
        String str2;
        String str3;
        e eVar = e.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606983960")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("-1606983960", new Object[]{this, message});
        }
        if (message.what != 159) {
            return super.b(message);
        }
        Field field2 = c;
        if (field2 != null && (field = d) != null) {
            try {
                List list = (List) field2.get(message.obj);
                if (list != null && list.size() > 0) {
                    for (Object obj : list) {
                        if ("android.app.servertransaction.LaunchActivityItem".equals(obj.getClass().getName())) {
                            Intent intent = (Intent) field.get(obj);
                            Field field3 = e;
                            if (field3 != null) {
                                try {
                                    ActivityInfo activityInfo = (ActivityInfo) field3.get(obj);
                                    if (activityInfo != null) {
                                        str = activityInfo.packageName;
                                        try {
                                            str2 = activityInfo.processName;
                                        } catch (IllegalAccessException e2) {
                                            e = e2;
                                            eVar.a("SafeMode", " onActivityInfoField", e.getMessage());
                                            str2 = null;
                                        }
                                    } else {
                                        str2 = null;
                                        str = null;
                                    }
                                } catch (IllegalAccessException e3) {
                                    e = e3;
                                    str = null;
                                }
                            } else {
                                str2 = null;
                                str = null;
                            }
                            Field field4 = f;
                            if (field4 != null) {
                                try {
                                    str3 = (String) field4.get(obj);
                                } catch (IllegalAccessException e4) {
                                    eVar.a("SafeMode", " onReferrerField", e4.getMessage());
                                    str3 = null;
                                }
                            } else {
                                str3 = null;
                            }
                            return new StartupContext(str, str2, str3, intent);
                        }
                    }
                }
            } catch (IllegalAccessException e5) {
                eVar.a("SafeMode", "onResolveMessage", e5.getMessage());
            }
        }
        return null;
    }
}
