package com.taobao.android.abilitykit;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AKAbilityGlobalInitConfig {
    final AKIAbilityRemoteDebugLog IAbilityRemoteDebugLog;
    final HashMap<String, AKIBuilderAbility> abilityKits;
    final AKAbilityOpenUrl abilityOpenUrl;
    final AKIUTAbility iUTTracker;
    final AKAbilityToolInterface toolInterface;

    public static final class Builder {
        private AKIAbilityRemoteDebugLog IAbilityRemoteDebugLog;
        private HashMap<String, AKIBuilderAbility> abilityKits;
        private AKAbilityOpenUrl abilityOpenUrl;
        private AKIUTAbility iUTTracker;
        private AKAbilityToolInterface toolInterface;

        public AKAbilityGlobalInitConfig build() {
            return new AKAbilityGlobalInitConfig(this);
        }

        public Builder withAbilityOpenUrl(AKAbilityOpenUrl aKAbilityOpenUrl) {
            this.abilityOpenUrl = aKAbilityOpenUrl;
            return this;
        }

        public Builder withAbilityRemoteDebugLog(AKIAbilityRemoteDebugLog aKIAbilityRemoteDebugLog) {
            this.IAbilityRemoteDebugLog = aKIAbilityRemoteDebugLog;
            return this;
        }

        public Builder withAbilityUTTracker(AKIUTAbility aKIUTAbility) {
            this.iUTTracker = aKIUTAbility;
            return this;
        }

        public Builder withGlobalAbilityKitMap(HashMap<String, AKIBuilderAbility> map) {
            this.abilityKits = map;
            return this;
        }

        public Builder withToolInterface(AKAbilityToolInterface aKAbilityToolInterface) {
            this.toolInterface = aKAbilityToolInterface;
            return this;
        }
    }

    private AKAbilityGlobalInitConfig(Builder builder) {
        this.abilityKits = builder.abilityKits;
        this.IAbilityRemoteDebugLog = builder.IAbilityRemoteDebugLog;
        this.iUTTracker = builder.iUTTracker;
        this.abilityOpenUrl = builder.abilityOpenUrl;
        this.toolInterface = builder.toolInterface;
    }
}
