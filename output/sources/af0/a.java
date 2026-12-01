package af0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f521a = new a();

    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    @Nullable
    public final Activity a(@Nullable Context context) {
        Activity activity;
        Activity activity2;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180092474")) {
            return (Activity) iSurgeon.surgeon$dispatch("-1180092474", new Object[]{this, context});
        }
        if (context == null) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-1732939634")) {
            ArrayList arrayList = new ArrayList();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-139466728")) {
                        activity2 = (Activity) iSurgeon3.surgeon$dispatch("-139466728", new Object[]{this, context});
                    } else if (context.getClass().getName().equals("com.android.internal.policy.DecorContext")) {
                        try {
                            Field declaredField = context.getClass().getDeclaredField("mActivityContext");
                            declaredField.setAccessible(true);
                            Object obj = declaredField.get(context);
                            WeakReference weakReference = obj instanceof WeakReference ? (WeakReference) obj : null;
                            Object obj2 = weakReference == null ? null : weakReference.get();
                            if (obj2 instanceof Activity) {
                                activity2 = (Activity) obj2;
                            } else {
                                activity2 = null;
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        activity2 = null;
                    }
                    if (activity2 != null) {
                        activity = activity2;
                        break;
                    }
                    arrayList.add(context);
                    context = ((ContextWrapper) context).getBaseContext();
                    i.e(context, "context.baseContext");
                    if (arrayList.contains(context)) {
                    }
                }
                activity = null;
                break;
            }
        }
        activity = (Activity) iSurgeon2.surgeon$dispatch("-1732939634", new Object[]{this, context});
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1015187443")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1015187443", new Object[]{this, activity})).booleanValue();
        } else if (activity == null || activity.isFinishing()) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return activity;
        }
        return null;
    }
}
