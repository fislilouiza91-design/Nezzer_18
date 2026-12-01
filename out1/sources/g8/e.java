package g8;

import android.app.SearchableInfo;
import android.os.Bundle;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface e {
    void changeMode(@Nullable String str);

    void dismissRecentPhoto();

    int getSearchBarHeight();

    void onActionViewExpanded();

    void onBecomeVisible();

    void onDestroy();

    void setAppSearchData(@Nullable Bundle bundle);

    void setPriceBreak(@Nullable String str);

    void setQueryHint(@NotNull AeSearchBarActionPointDTO aeSearchBarActionPointDTO);

    void setSearchViewGobackListener(@Nullable ActivateSearchBarLayoutV2.d dVar);

    void setSearchableInfo(@Nullable SearchableInfo searchableInfo);

    void setSessionQuery(@NotNull CharSequence charSequence);

    void setShopSearchContext(@Nullable String str, @Nullable String str2);

    void setSubmitButtonEnabled(boolean z10);

    void showSuggest(@NotNull CharSequence charSequence);
}
