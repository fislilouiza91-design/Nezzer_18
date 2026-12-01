package pl1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.aliexpress.module.message.service.IMessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f65868a;

    public u(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null!");
        }
        if (Build.VERSION.SDK_INT < 24) {
            this.f65868a = context.getSharedPreferences(IMessageService.FROM_push, 0);
            return;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("move_to_de_records", 0);
        if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, IMessageService.FROM_push) & (!sharedPreferences.getBoolean(IMessageService.FROM_push, false))) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(IMessageService.FROM_push, true);
            editorEdit.apply();
        }
        this.f65868a = contextCreateDeviceProtectedStorageContext.getSharedPreferences(IMessageService.FROM_push, 0);
    }

    public final void a(String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f65868a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.remove(str).commit();
    }

    public final boolean b(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.f65868a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return false;
        }
        return editorEdit.putString(str, str2).commit();
    }
}
