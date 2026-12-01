package xc0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull Context context) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842264397")) {
            iSurgeon.surgeon$dispatch("-1842264397", new Object[]{context});
            return;
        }
        Activity activityG = g(context);
        if (activityG == null || (window = activityG.getWindow()) == null) {
            return;
        }
        window.setFlags(1024, 1024);
    }

    public static final void b(@NotNull Context context) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216150017")) {
            iSurgeon.surgeon$dispatch("-1216150017", new Object[]{context});
            return;
        }
        Activity activityG = g(context);
        if (activityG == null || (window = activityG.getWindow()) == null) {
            return;
        }
        window.clearFlags(1024);
    }

    @Nullable
    public static final AppCompatActivity c(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594284704")) {
            return (AppCompatActivity) iSurgeon.surgeon$dispatch("-1594284704", new Object[]{context});
        }
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (!(context instanceof ContextThemeWrapper)) {
            return null;
        }
        Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
        i.b(baseContext, "context.baseContext");
        return c(baseContext);
    }

    public static final int d(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614762869")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-614762869", new Object[]{context})).intValue();
        }
        Resources resources = context.getResources();
        i.b(resources, "context.resources");
        return resources.getDisplayMetrics().heightPixels;
    }

    public static final int e(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697347310")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1697347310", new Object[]{context})).intValue();
        }
        Resources resources = context.getResources();
        i.b(resources, "context.resources");
        return resources.getDisplayMetrics().widthPixels;
    }

    public static final void f(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480498326")) {
            iSurgeon.surgeon$dispatch("1480498326", new Object[]{context});
            return;
        }
        AppCompatActivity appCompatActivityC = c(context);
        ActionBar supportActionBar = appCompatActivityC != null ? appCompatActivityC.getSupportActionBar() : null;
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
    }

    @Nullable
    public static final Activity g(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490672578")) {
            return (Activity) iSurgeon.surgeon$dispatch("-1490672578", new Object[]{context});
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        i.b(baseContext, "context.baseContext");
        return g(baseContext);
    }

    public static final void h(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725428421")) {
            iSurgeon.surgeon$dispatch("-1725428421", new Object[]{context});
            return;
        }
        AppCompatActivity appCompatActivityC = c(context);
        ActionBar supportActionBar = appCompatActivityC != null ? appCompatActivityC.getSupportActionBar() : null;
        if (supportActionBar != null) {
            supportActionBar.show();
        }
    }

    public static final void i(@NotNull Context context, @NotNull TxVideoPlayerControllerView.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885546646")) {
            iSurgeon.surgeon$dispatch("-1885546646", new Object[]{context, bVar});
            return;
        }
        MaterialDialog.b bVar2 = new MaterialDialog.b(context);
        bVar2.b = context.getString(2131887110);
        bVar2.m = context.getString(2131887146);
        bVar2.l = context.getString(2131890257);
        bVar2.s = bVar;
        MaterialDialog materialDialog = new MaterialDialog(bVar2);
        materialDialog.setCanceledOnTouchOutside(true);
        materialDialog.show();
    }
}
