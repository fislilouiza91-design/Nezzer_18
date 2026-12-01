package ba0;

import android.content.ComponentName;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final ba0.a a(@Nullable StartupContext startupContext) {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1823380879")) {
                return (ba0.a) iSurgeon.surgeon$dispatch("-1823380879", new Object[]{this, startupContext});
            }
            if (startupContext == null) {
                return null;
            }
            if (c(startupContext)) {
                return x40.d.a.g() ? new f() : new k();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1115130360")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1115130360", new Object[]{this, startupContext})).booleanValue();
            } else {
                Intent intent = startupContext.intent;
                if ((intent != null ? intent.getComponent() : null) != null && startupContext.isLaunchFromActivity()) {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                return new l();
            }
            return null;
        }

        @JvmStatic
        public final boolean b(@Nullable StartupContext startupContext) {
            Intent intent;
            ComponentName component;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876147535")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-876147535", new Object[]{this, startupContext})).booleanValue();
            }
            return (startupContext == null || (intent = startupContext.intent) == null || (component = intent.getComponent()) == null || (!kotlin.jvm.internal.i.a(component.getClassName(), "com.aliexpress.app.FirstActivity") && !kotlin.jvm.internal.i.a(component.getClassName(), "com.alibaba.aliexpresshd.home.ui.MainActivity"))) ? false : true;
        }

        @JvmStatic
        public final boolean c(@Nullable StartupContext startupContext) {
            Intent intent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86855673")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-86855673", new Object[]{this, startupContext})).booleanValue();
            }
            return (startupContext == null || (intent = startupContext.intent) == null || ((intent.getCategories() == null || !intent.getCategories().contains("android.intent.category.LAUNCHER")) && !m.a.b(startupContext))) ? false : true;
        }
    }
}
