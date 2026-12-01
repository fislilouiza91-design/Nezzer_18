package i4;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends ContextWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Context> f55647a;

    public e(Context context) {
        super(context.getApplicationContext());
        this.f55647a = new WeakReference<>(context);
    }

    public final Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467790604")) {
            return (Context) iSurgeon.surgeon$dispatch("467790604", new Object[]{this});
        }
        WeakReference<Context> weakReference = this.f55647a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18063424")) {
            iSurgeon.surgeon$dispatch("18063424", new Object[]{this, context});
        } else {
            this.f55647a = new WeakReference<>(context);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957413492")) {
            return (Resources) iSurgeon.surgeon$dispatch("-957413492", new Object[]{this});
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        return context != null ? context.getResources() : super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754843453")) {
            return (Resources.Theme) iSurgeon.surgeon$dispatch("-754843453", new Object[]{this});
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        return context != null ? context.getTheme() : super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136441151")) {
            return (Intent) iSurgeon.surgeon$dispatch("1136441151", new Object[]{this, broadcastReceiver, intentFilter});
        }
        try {
            Context contextA = a();
            return contextA != null ? contextA.registerReceiver(broadcastReceiver, intentFilter) : super.registerReceiver(broadcastReceiver, intentFilter);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivities(Intent[] intentArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597238911")) {
            iSurgeon.surgeon$dispatch("-597238911", new Object[]{this, intentArr});
            return;
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivities(intentArr);
        } else {
            super.startActivities(intentArr);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095993972")) {
            iSurgeon.surgeon$dispatch("-2095993972", new Object[]{this, intent});
            return;
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivity(intent);
        } else {
            super.startActivity(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807360328")) {
            iSurgeon.surgeon$dispatch("1807360328", new Object[]{this, broadcastReceiver});
            return;
        }
        try {
            Context contextA = a();
            if (contextA != null) {
                contextA.unregisterReceiver(broadcastReceiver);
                return;
            }
        } catch (Throwable unused) {
        }
        try {
            super.unregisterReceiver(broadcastReceiver);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943899397")) {
            return (Intent) iSurgeon.surgeon$dispatch("1943899397", new Object[]{this, broadcastReceiver, intentFilter, str, handler});
        }
        try {
            Context contextA = a();
            if (contextA != null) {
                return contextA.registerReceiver(broadcastReceiver, intentFilter, str, handler);
            }
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @TargetApi(16)
    public final void startActivities(Intent[] intentArr, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655511629")) {
            iSurgeon.surgeon$dispatch("-655511629", new Object[]{this, intentArr, bundle});
            return;
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivities(intentArr, bundle);
        } else {
            super.startActivities(intentArr, bundle);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @TargetApi(16)
    public final void startActivity(Intent intent, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076172232")) {
            iSurgeon.surgeon$dispatch("1076172232", new Object[]{this, intent, bundle});
            return;
        }
        WeakReference<Context> weakReference = this.f55647a;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context != null) {
            context.startActivity(intent, bundle);
        } else {
            super.startActivity(intent, bundle);
        }
    }
}
