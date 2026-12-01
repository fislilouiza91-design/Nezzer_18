package mp1;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nLoadingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingDialog.kt\ncom/lazada/msg/ui/view/dialog/LoadingDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 LoadingDialog.kt\ncom/lazada/msg/ui/view/dialog/LoadingDialog\n*L\n64#1:93,2\n*E\n"})
public final class b extends AppCompatDialog implements DialogInterface.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @Nullable
    public ArrayList<Closeable> a;

    @Nullable
    public ArrayList<DialogInterface.OnDismissListener> b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final int a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "990439318")) {
                return ((Integer) iSurgeon.surgeon$dispatch("990439318", new Object[]{b.c, context, 0})).intValue();
            }
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(2130969755, typedValue, true)) {
                return typedValue.resourceId;
            }
            return 2131952666;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public b(@NotNull Context context) {
        super(context, a.a(context));
        super/*android.app.Dialog*/.setOnDismissListener(this);
    }

    public final void b(@NotNull Closeable closeable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587877306")) {
            iSurgeon.surgeon$dispatch("1587877306", new Object[]{this, closeable});
            return;
        }
        i.f(closeable, "closeable");
        ArrayList<Closeable> arrayList = this.a;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.a = arrayList;
        }
        arrayList.add(closeable);
    }

    public final void c(@NotNull DialogInterface.OnDismissListener onDismissListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894011839")) {
            iSurgeon.surgeon$dispatch("894011839", new Object[]{this, onDismissListener});
            return;
        }
        if (this.b == null) {
            this.b = new ArrayList<>();
        }
        ArrayList<DialogInterface.OnDismissListener> arrayList = this.b;
        if (arrayList != null) {
            arrayList.add(onDismissListener);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-474884819")) {
            iSurgeon.surgeon$dispatch("-474884819", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setContentView(2131560128);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialogInterface) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284859159")) {
            iSurgeon.surgeon$dispatch("-1284859159", new Object[]{this, dialogInterface});
            return;
        }
        i.f(dialogInterface, QuickReplyInfo.ACTION_TYPE_DIALOG);
        ArrayList<Closeable> arrayList = this.a;
        Iterator<Closeable> it = arrayList != null ? arrayList.iterator() : null;
        if (it != null) {
            while (it.hasNext()) {
                it.next().close();
                it.remove();
            }
        }
        ArrayList<DialogInterface.OnDismissListener> arrayList2 = this.b;
        if (arrayList2 != null) {
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((DialogInterface.OnDismissListener) it2.next()).onDismiss(dialogInterface);
            }
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use registerOnDismissListener instead", replaceWith = @ReplaceWith(expression = "registerOnDismissListener(listener)", imports = {}))
    public final void setOnDismissListener(@Nullable DialogInterface.OnDismissListener onDismissListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1621057754")) {
            throw new UnsupportedOperationException("Use registerOnDismissListener instead");
        }
        iSurgeon.surgeon$dispatch("-1621057754", new Object[]{this, onDismissListener});
    }
}
