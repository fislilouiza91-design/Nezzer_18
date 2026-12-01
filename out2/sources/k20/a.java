package k20;

import android.content.SharedPreferences;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.rule.AvailableBizRule;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import com.aliexpress.android.downgrade.util.FilterHelper;
import com.aliexpress.android.downgrade.util.JsonParser;
import com.facebook.m;
import java.util.Collection;
import java.util.Map;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // k20.b
    @Nullable
    public final DefaultRule a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184781556")) {
            return (DefaultRule) iSurgeon.surgeon$dispatch("-1184781556", new Object[]{this, "global"});
        }
        c cVar = c.a;
        SharedPreferences sharedPreferencesD = cVar.d();
        String strG = sharedPreferencesD != null ? cVar.g(sharedPreferencesD, "global") : null;
        m20.d.b.a("DegradeStorage", android.taobao.windvane.embed.a.c("get global rule from sp: ", strG));
        if (strG == null || w.E(strG)) {
            return null;
        }
        return JsonParser.a.c(strG);
    }

    @Override // k20.b
    public final void b(@Nullable AvailableBizRule availableBizRule) {
        Map<String, String> bizMap;
        Map<String, String> bizMap2;
        Collection<String> collectionValues;
        Map<String, String> bizMap3;
        Collection<String> collectionValues2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256745080")) {
            iSurgeon.surgeon$dispatch("256745080", new Object[]{this, availableBizRule});
            return;
        }
        Map<String, String> bizMap4 = availableBizRule != null ? availableBizRule.getBizMap() : null;
        c cVar = c.a;
        if (bizMap4 == null || availableBizRule == null || (bizMap = availableBizRule.getBizMap()) == null || bizMap.isEmpty()) {
            SharedPreferences sharedPreferencesC = cVar.c();
            if (sharedPreferencesC != null) {
                cVar.a(sharedPreferencesC);
                return;
            }
            return;
        }
        SharedPreferences sharedPreferencesB = cVar.b();
        String strG = sharedPreferencesB != null ? cVar.g(sharedPreferencesB, "active") : null;
        m20.d dVar = m20.d.b;
        if (strG == null || strG.length() == 0) {
            dVar.a("DegradeStorage", "old active biz is null or empty");
            return;
        }
        AvailableBizRule availableBizRuleA = JsonParser.a.a(strG);
        if (availableBizRuleA == null || (bizMap2 = availableBizRuleA.getBizMap()) == null || (collectionValues = bizMap2.values()) == null || (bizMap3 = availableBizRule.getBizMap()) == null || (collectionValues2 = bizMap3.values()) == null) {
            return;
        }
        for (String str : collectionValues) {
            if (!collectionValues2.contains(str)) {
                dVar.a("DegradeStorage", j.c('.', "clean biz", str));
                SharedPreferences sharedPreferencesC2 = cVar.c();
                if (sharedPreferencesC2 != null) {
                    cVar.f(sharedPreferencesC2, str);
                }
            }
        }
    }

    @Override // k20.b
    @Nullable
    public final BusinessRule c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440808742")) {
            return (BusinessRule) iSurgeon.surgeon$dispatch("1440808742", new Object[]{this, str});
        }
        if (str != null && str.length() != 0) {
            c cVar = c.a;
            SharedPreferences sharedPreferencesC = cVar.c();
            String strG = sharedPreferencesC != null ? cVar.g(sharedPreferencesC, str) : null;
            m20.d.b.a("DegradeStorage", m.c("get biz ", str, " rule from sp: ", strG));
            if (strG != null && !w.E(strG)) {
                return JsonParser.a.b(strG);
            }
        }
        return null;
    }

    @Override // k20.b
    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060604165")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1060604165", new Object[]{this, str})).booleanValue();
        }
        m20.d dVar = m20.d.b;
        dVar.a("DegradeStorage", "start saveBizConfig");
        if (str == null) {
            dVar.a("DegradeStorage", "biz rule is empty or db is null, bizconfig need not save");
            return false;
        }
        BusinessRule businessRuleB = JsonParser.a.b(str);
        if ((businessRuleB != null ? businessRuleB.getBusinessRuleName() : null) == null) {
            return false;
        }
        String businessRuleName = businessRuleB.getBusinessRuleName();
        dVar.a("DegradeStorage", android.taobao.windvane.embed.a.c("bizKey is ", businessRuleName));
        c cVar = c.a;
        SharedPreferences sharedPreferencesC = cVar.c();
        if (sharedPreferencesC != null) {
            cVar.f(sharedPreferencesC, businessRuleName);
        }
        if (!FilterHelper.a.j(businessRuleB)) {
            dVar.a("DegradeStorage", android.taobao.windvane.jsbridge.api.d.b(businessRuleName, " bizconfig need not save"));
            return false;
        }
        SharedPreferences sharedPreferencesC2 = cVar.c();
        if (sharedPreferencesC2 != null) {
            cVar.e(sharedPreferencesC2, businessRuleName, str);
        }
        dVar.a("DegradeStorage", j.c(' ', "save business ", businessRuleName));
        return true;
    }

    @Override // k20.b
    public final boolean e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421913506")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1421913506", new Object[]{this, str})).booleanValue();
        }
        c cVar = c.a;
        if (str == null) {
            SharedPreferences sharedPreferencesB = cVar.b();
            if (sharedPreferencesB != null) {
                cVar.a(sharedPreferencesB);
            }
            return false;
        }
        SharedPreferences sharedPreferencesB2 = cVar.b();
        if (sharedPreferencesB2 != null) {
            cVar.e(sharedPreferencesB2, "active", str);
        }
        return true;
    }

    @Override // k20.b
    public final boolean f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682843855")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1682843855", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        c cVar = c.a;
        SharedPreferences sharedPreferencesD = cVar.d();
        if (sharedPreferencesD != null) {
            cVar.e(sharedPreferencesD, "global", str);
        }
        return true;
    }
}
