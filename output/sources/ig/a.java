package ig;

import android.view.Menu;
import android.view.MenuItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: ig.a$a, reason: collision with other inner class name */
    public static class C0633a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ig.b
        public final void a(Menu menu) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1859499693")) {
                iSurgeon.surgeon$dispatch("1859499693", new Object[]{this, menu});
            } else {
                a.a(menu);
            }
        }
    }

    public static void a(Menu menu) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250132990")) {
            iSurgeon.surgeon$dispatch("250132990", new Object[]{menu});
            return;
        }
        menu.clear();
        MenuItem menuItemAdd = menu.add(0, 2131365186, 0, R.string.navigation_home);
        MenuItem menuItemAdd2 = menu.add(0, 2131365182, 1, 2131886214);
        menu.add(0, 2131365183, 2, "");
        MenuItem menuItemAdd3 = menu.add(0, 2131365181, 3, R.string.navigation_cart);
        MenuItem menuItemAdd4 = menu.add(0, 2131365188, 4, R.string.navigation_my_ae);
        menuItemAdd.setIcon(2131230891);
        menuItemAdd2.setIcon(2131230887);
        menuItemAdd3.setIcon(2131230885);
        menuItemAdd4.setIcon(2131230893);
    }
}
