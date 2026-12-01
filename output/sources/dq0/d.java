package dq0;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface d extends c, eq0.a {
    void changeDarkMode(boolean z12);

    @Nullable
    View getBottomNavigationContainer();

    @Nullable
    Fragment getCurChildPage();

    @Nullable
    View getRootView();

    @Nullable
    View getTabLayout();

    @Nullable
    View getTabLayoutContainer();

    @Nullable
    ViewPager getViewPager();

    void notifyViewPagerChange();

    void recreateMainUI();

    void routeTab(@Nullable String str);
}
