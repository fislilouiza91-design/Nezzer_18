package com.taobao.android.abilitykit.ability;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.alibaba.ability.a;
import com.taobao.android.abilitykit.AKDialogManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.c;
import r7.b;
import r7.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/taobao/android/abilitykit/ability/LoadingAbility;", "Lcom/alibaba/ability/a;", "<init>", "()V", "", "api", "Lp7/c;", "context", "", "", "Lcom/alibaba/ability/AbilityData;", "params", "Lo7/a;", "callback", "Lr7/b;", "execute", "(Ljava/lang/String;Lp7/c;Ljava/util/Map;Lo7/a;)Lr7/b;", "Lcom/taobao/android/abilitykit/AKDialogManager;", "loadingMgr", "Lcom/taobao/android/abilitykit/AKDialogManager;", "Companion", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class LoadingAbility implements a {

    @NotNull
    public static final String API_HIDE = "hide";

    @NotNull
    public static final String API_SHOW = "show";
    private AKDialogManager loadingMgr;

    @Nullable
    public b execute(@NotNull String api, @NotNull c context, @NotNull Map<String, ? extends Object> params, @NotNull o7.a callback) {
        i.g(api, "api");
        i.g(context, "context");
        i.g(params, "params");
        i.g(callback, "callback");
        Context contextA = ((p7.a) context).a().a();
        if (!(contextA instanceof Activity)) {
            contextA = null;
        }
        Activity activity = (Activity) contextA;
        if (activity == null) {
            return new r7.a("400", "NoActivity", 4);
        }
        int iHashCode = api.hashCode();
        if (iHashCode != 3202370) {
            if (iHashCode == 3529469 && api.equals(API_SHOW)) {
                AKDialogManager aKDialogManager = this.loadingMgr;
                if (aKDialogManager == null) {
                    aKDialogManager = new AKDialogManager();
                }
                this.loadingMgr = aKDialogManager;
                Dialog dialog = aKDialogManager.getDialog();
                if (dialog != null && dialog.isShowing()) {
                    return new d(3, (Map) null);
                }
                aKDialogManager.showLoading(null, activity);
                return new d(3, (Map) null);
            }
        } else if (api.equals(API_HIDE)) {
            AKDialogManager aKDialogManager2 = this.loadingMgr;
            if (aKDialogManager2 != null) {
                aKDialogManager2.hideLoading();
            }
            return new d(3, (Map) null);
        }
        return new r7.a("501", (String) null, 6);
    }
}
