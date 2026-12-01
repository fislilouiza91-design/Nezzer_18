package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/facebook/internal/BoltsMeasurementEventListener;", "Landroid/content/BroadcastReceiver;", "Lkotlin/l;", "finalize", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Companion", "a", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BoltsMeasurementEventListener extends BroadcastReceiver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    public static BoltsMeasurementEventListener b;

    @NotNull
    public final Context a;

    /* JADX INFO: renamed from: com.facebook.internal.BoltsMeasurementEventListener$a, reason: from kotlin metadata */
    public static final class Companion {
        @JvmStatic
        @Nullable
        public static BoltsMeasurementEventListener a(@NotNull Context context) {
            kotlin.jvm.internal.i.f(context, "context");
            if (BoltsMeasurementEventListener.access$getSingleton$cp() != null) {
                return BoltsMeasurementEventListener.access$getSingleton$cp();
            }
            BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context, null);
            BoltsMeasurementEventListener.access$open(boltsMeasurementEventListener);
            BoltsMeasurementEventListener.access$setSingleton$cp(boltsMeasurementEventListener);
            return BoltsMeasurementEventListener.access$getSingleton$cp();
        }
    }

    public BoltsMeasurementEventListener(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "context.applicationContext");
        this.a = applicationContext;
    }

    public static final /* synthetic */ String access$getMEASUREMENT_EVENT_NOTIFICATION_NAME$cp() {
        if (dh1.a.b(BoltsMeasurementEventListener.class)) {
            return null;
        }
        return "com.parse.bolts.measurement_event";
    }

    public static final /* synthetic */ BoltsMeasurementEventListener access$getSingleton$cp() {
        if (dh1.a.b(BoltsMeasurementEventListener.class)) {
            return null;
        }
        try {
            return b;
        } catch (Throwable th) {
            dh1.a.a(BoltsMeasurementEventListener.class, th);
            return null;
        }
    }

    public static final void access$open(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (dh1.a.b(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            boltsMeasurementEventListener.getClass();
            if (dh1.a.b(boltsMeasurementEventListener)) {
                return;
            }
            try {
                l2.a aVarB = l2.a.b(boltsMeasurementEventListener.a);
                kotlin.jvm.internal.i.e(aVarB, "getInstance(applicationContext)");
                aVarB.c(boltsMeasurementEventListener, new IntentFilter("com.parse.bolts.measurement_event"));
            } catch (Throwable th) {
                dh1.a.a(boltsMeasurementEventListener, th);
            }
        } catch (Throwable th2) {
            dh1.a.a(BoltsMeasurementEventListener.class, th2);
        }
    }

    public static final /* synthetic */ void access$setSingleton$cp(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (dh1.a.b(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            b = boltsMeasurementEventListener;
        } catch (Throwable th) {
            dh1.a.a(BoltsMeasurementEventListener.class, th);
        }
    }

    @JvmStatic
    @Nullable
    public static final BoltsMeasurementEventListener getInstance(@NotNull Context context) {
        if (dh1.a.b(BoltsMeasurementEventListener.class)) {
            return null;
        }
        try {
            INSTANCE.getClass();
            return Companion.a(context);
        } catch (Throwable th) {
            dh1.a.a(BoltsMeasurementEventListener.class, th);
            return null;
        }
    }

    public final void finalize() throws Throwable {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (!dh1.a.b(this)) {
                try {
                    l2.a aVarB = l2.a.b(this.a);
                    kotlin.jvm.internal.i.e(aVarB, "getInstance(applicationContext)");
                    aVarB.e(this);
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Set<String> setKeySet = null;
            ng1.l lVar = new ng1.l(context, (String) null);
            String strL = kotlin.jvm.internal.i.l(intent == null ? null : intent.getStringExtra("event_name"), "bf_");
            Bundle bundleExtra = intent == null ? null : intent.getBundleExtra("event_args");
            Bundle bundle = new Bundle();
            if (bundleExtra != null) {
                setKeySet = bundleExtra.keySet();
            }
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    kotlin.jvm.internal.i.e(str, "key");
                    bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(str, "-"), ""), ""), (String) bundleExtra.get(str));
                }
            }
            com.facebook.p pVar = com.facebook.p.a;
            if (com.facebook.d0.c()) {
                lVar.d(strL, bundle);
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
