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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f65165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Field f65166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f65167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f65168f;

    static {
        Class<?> cls;
        e eVar = e.f17641a;
        try {
            Field declaredField = ClientTransaction.class.getDeclaredField("mActivityCallbacks");
            f65165c = declaredField;
            declaredField.setAccessible(true);
            cls = Class.forName("android.app.servertransaction.LaunchActivityItem");
            Field declaredField2 = cls.getDeclaredField("mIntent");
            f65166d = declaredField2;
            declaredField2.setAccessible(true);
        } catch (ClassNotFoundException | NoSuchFieldException e12) {
            eVar.a("SafeMode", " on Startup Manager", e12.getMessage());
            cls = null;
        }
        if (cls != null) {
            try {
                Field declaredField3 = cls.getDeclaredField("mReferrer");
                f65168f = declaredField3;
                declaredField3.setAccessible(true);
            } catch (NoSuchFieldException e13) {
                eVar.a("SafeMode", "onReferrerField", e13.getMessage());
            }
            try {
                Field declaredField4 = cls.getDeclaredField("mInfo");
                f65167e = declaredField4;
                declaredField4.setAccessible(true);
            } catch (NoSuchFieldException e14) {
                eVar.a("SafeMode", "onActivityInfoField", e14.getMessage());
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
        e eVar = e.f17641a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606983960")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("-1606983960", new Object[]{this, message});
        }
        if (message.what != 159) {
            return super.b(message);
        }
        Field field2 = f65165c;
        if (field2 != null && (field = f65166d) != null) {
            try {
                List list = (List) field2.get(message.obj);
                if (list != null && list.size() > 0) {
                    for (Object obj : list) {
                        if ("android.app.servertransaction.LaunchActivityItem".equals(obj.getClass().getName())) {
                            Intent intent = (Intent) field.get(obj);
                            Field field3 = f65167e;
                            if (field3 != null) {
                                try {
                                    ActivityInfo activityInfo = (ActivityInfo) field3.get(obj);
                                    if (activityInfo != null) {
                                        str = activityInfo.packageName;
                                        try {
                                            str2 = activityInfo.processName;
                                        } catch (IllegalAccessException e12) {
                                            e = e12;
                                            eVar.a("SafeMode", " onActivityInfoField", e.getMessage());
                                            str2 = null;
                                        }
                                    } else {
                                        str2 = null;
                                        str = null;
                                    }
                                } catch (IllegalAccessException e13) {
                                    e = e13;
                                    str = null;
                                }
                            } else {
                                str2 = null;
                                str = null;
                            }
                            Field field4 = f65168f;
                            if (field4 != null) {
                                try {
                                    str3 = (String) field4.get(obj);
                                } catch (IllegalAccessException e14) {
                                    eVar.a("SafeMode", " onReferrerField", e14.getMessage());
                                    str3 = null;
                                }
                            } else {
                                str3 = null;
                            }
                            return new StartupContext(str, str2, str3, intent);
                        }
                    }
                }
            } catch (IllegalAccessException e15) {
                eVar.a("SafeMode", "onResolveMessage", e15.getMessage());
            }
        }
        return null;
    }
}
