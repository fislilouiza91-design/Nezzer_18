package k20;

import com.aliexpress.android.downgrade.rule.AvailableBizRule;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    @Nullable
    DefaultRule a();

    void b(@Nullable AvailableBizRule availableBizRule);

    @Nullable
    BusinessRule c(@Nullable String str);

    boolean d(@Nullable String str);

    boolean e(@Nullable String str);

    boolean f(@Nullable String str);
}
