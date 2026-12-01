package ho0;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements ActionMode.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f55142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f55143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ do0.e f55144c;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f55145a;

        public a(String str) {
            this.f55145a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1080337969")) {
                iSurgeon.surgeon$dispatch("1080337969", new Object[]{this});
                return;
            }
            c cVar = c.this;
            Context context = (Context) cVar.f55142a.get();
            if (context != null) {
                Bundle bundle = new Bundle();
                bundle.putString("translate_text", this.f55145a);
                Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/webview/webview_translate.html");
                if (context instanceof Activity) {
                    ((Activity) cVar.f55142a.get()).overridePendingTransition(2130771984, 2130771985);
                }
            }
        }
    }

    public c(WeakReference weakReference, TextView textView, do0.e eVar) {
        this.f55142a = weakReference;
        this.f55143b = textView;
        this.f55144c = eVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        TextView textView = this.f55143b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536820443")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1536820443", new Object[]{this, actionMode, menuItem})).booleanValue();
        }
        if (actionMode != null && menuItem != null && menuItem.getItemId() == 601) {
            if (this.f55142a.get() != null) {
                try {
                    new Handler().postDelayed(new a(textView.getText().subSequence(textView.getSelectionStart(), textView.getSelectionEnd()).toString()), 200L);
                } catch (Exception unused) {
                    l.c("FeedbackUiUtil", "User selectedAliRadioGroups text is error", new Object[0]);
                }
            }
            actionMode.finish();
            this.f55144c.a();
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534747483")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-534747483", new Object[]{this, actionMode, menu})).booleanValue();
        }
        MenuItem menuItemAdd = menu.add(0, SecExceptionCode.SEC_ERROR_SIGNATRUE_INVALID_INPUT, 0, "translate");
        menuItemAdd.setIcon(2131231919);
        menuItemAdd.setShowAsActionFlags(2);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534981949")) {
            iSurgeon.surgeon$dispatch("-1534981949", new Object[]{this, actionMode});
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299762636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1299762636", new Object[]{this, actionMode, menu})).booleanValue();
        }
        return false;
    }
}
