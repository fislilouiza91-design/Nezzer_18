package ig;

import android.view.Menu;
import android.view.MenuItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ig.b
        public final void a(Menu menu) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-715920393")) {
                iSurgeon.surgeon$dispatch("-715920393", new Object[]{this, menu});
            } else {
                c.a(menu);
            }
        }
    }

    public static void a(Menu menu) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206126708")) {
            iSurgeon.surgeon$dispatch("1206126708", new Object[]{menu});
            return;
        }
        menu.clear();
        MenuItem menuItemAdd = menu.add(0, 2131365186, 0, R.string.navigation_home);
        MenuItem menuItemAdd2 = menu.add(0, 2131365182, 1, 2131886214);
        menu.add(0, 2131365183, 2, "");
        MenuItem menuItemAdd3 = menu.add(0, 2131365181, 3, R.string.navigation_cart);
        MenuItem menuItemAdd4 = menu.add(0, 2131365188, 4, R.string.navigation_my_ae);
        menuItemAdd.setIcon(2131232356);
        menuItemAdd2.setIcon(2131232351);
        menuItemAdd3.setIcon(2131232346);
        menuItemAdd4.setIcon(2131232342);
    }
}
