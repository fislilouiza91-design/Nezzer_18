package pv;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kv.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final String a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137188531")) {
            return (String) iSurgeon.surgeon$dispatch("-137188531", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    public final void b(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834520979")) {
            iSurgeon.surgeon$dispatch("834520979", new Object[]{this, application});
            return;
        }
        i.f(application, "context");
        try {
            a aVar = a;
            if (aVar.e(application)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1477153184")) {
                    iSurgeon2.surgeon$dispatch("-1477153184", new Object[]{aVar, application});
                } else {
                    SharedPreferences.Editor editorEdit = application.getSharedPreferences("safemode", 0).edit();
                    editorEdit.putString("abnormal_kill_date", aVar.a());
                    editorEdit.commit();
                }
                Process.killProcess(Process.myPid());
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812664009")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("812664009", new Object[]{this, application})).booleanValue();
        }
        String string = application.getSharedPreferences("safemode", 0).getString("abnormal_kill_date", InitSecurityBridge.BLANK_STRING);
        return string != null && string.length() > 0 && TextUtils.equals(string, a());
    }

    public final boolean d(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1641561335") ? ((Boolean) iSurgeon.surgeon$dispatch("1641561335", new Object[]{this, application})).booleanValue() : application.getSharedPreferences("safemode", 0).getBoolean("enable_abnormal_launch", true);
    }

    public final boolean e(Application application) throws Throwable {
        EmptyList emptyList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2147061170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2147061170", new Object[]{this, application})).booleanValue();
        }
        if (!d(application) || !b.a()) {
            d(application);
            b.a();
            return false;
        }
        if (b.b(application)) {
            f fVar = f.a;
            if (fVar.o() && !c(application)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-764399658")) {
                    emptyList = (List) iSurgeon2.surgeon$dispatch("-764399658", new Object[]{this, application});
                } else {
                    String string = application.getSharedPreferences("safemode", 0).getString("abnormal_blacklist", "com.taobao.orange.service.OrangeApiService|com.evernote.android.job.v21.PlatformJobService");
                    if (string == null) {
                        emptyList = null;
                    } else {
                        List listM = w.M(string, new String[]{"|"}, 0, 6);
                        EmptyList arrayList = new ArrayList();
                        for (Object obj : listM) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        emptyList = arrayList;
                    }
                    if (emptyList == null) {
                        emptyList = EmptyList.INSTANCE;
                    }
                }
                StartupContext startupContextJ = fVar.j();
                for (String str : (Iterable) emptyList) {
                    i.c(startupContextJ);
                    String str2 = startupContextJ.launchSource;
                    i.e(str2, "startupContext!!.launchSource");
                    if (w.u(str2, str, false)) {
                        i.l(startupContextJ.launchSource, "meet launch abort condition ");
                        return true;
                    }
                }
                return false;
            }
        }
        b.b(application);
        c(application);
        return false;
    }
}
